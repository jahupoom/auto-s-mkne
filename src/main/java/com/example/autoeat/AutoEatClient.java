package com.example.autoeat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public final class AutoEatClient implements ClientModInitializer {
    // Start eating when hunger is at or below this value.
    private static final int HUNGER_THRESHOLD = 17;
    private static final int RESPAWN_DELAY_TICKS = 20;

    private boolean eatingSession = false;
    private int previousSlot = -1;
    private int foodSlot = -1;
    private int ticksWithoutUsingItem = 0;
    private int deathScreenTicks = 0;
    private boolean respawnRequested = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(Minecraft client) {
        if (client.gui.screen() instanceof DeathScreen) {
            stop(client);
            if (!respawnRequested && ++deathScreenTicks >= RESPAWN_DELAY_TICKS
                    && client.player != null) {
                client.player.respawn();
                client.gui.setScreen(null);
                respawnRequested = true;
            }
            return;
        }

        deathScreenTicks = 0;
        respawnRequested = false;

        if (client.player == null || client.level == null || client.gameMode == null) {
            stop(client);
            return;
        }

        if (client.gui.screen() != null) {
            stop(client);
            return;
        }

        Inventory inventory = client.player.getInventory();

        if (eatingSession) {
            // If the player manually changes slots, stop without overriding that choice.
            if (inventory.getSelectedSlot() != foodSlot) {
                stop(client);
                return;
            }

            if (client.player.isUsingItem()) {
                ticksWithoutUsingItem = 0;
                client.options.keyUse.setDown(true);
                return;
            }

            // Give the game a couple of ticks to begin or finish the eating action.
            if (client.player.getFoodData().getFoodLevel() > HUNGER_THRESHOLD
                    || ++ticksWithoutUsingItem > 2) {
                stop(client);
                return;
            }

            client.options.keyUse.setDown(true);
            return;
        }

        if (client.player.isUsingItem()
                || client.player.getFoodData().getFoodLevel() > HUNGER_THRESHOLD) {
            return;
        }

        int foundFoodSlot = findFoodSlot(inventory);
        if (foundFoodSlot == -1) {
            return;
        }

        previousSlot = inventory.getSelectedSlot();
        foodSlot = foundFoodSlot;
        inventory.setSelectedSlot(foodSlot);

        eatingSession = true;
        ticksWithoutUsingItem = 0;
        client.options.keyUse.setDown(true);
        client.gameMode.useItem(client.player, InteractionHand.MAIN_HAND);
    }

    private int findFoodSlot(Inventory inventory) {
        // Only searches the hotbar (slots 0-8).
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty() && stack.has(DataComponents.FOOD)) {
                return slot;
            }
        }
        return -1;
    }

    private void stop(Minecraft client) {
        client.options.keyUse.setDown(false);

        if (client.player != null && eatingSession) {
            Inventory inventory = client.player.getInventory();

            // Restore the old slot only if the player has not selected another slot.
            if (inventory.getSelectedSlot() == foodSlot && previousSlot >= 0) {
                inventory.setSelectedSlot(previousSlot);
            }
        }

        eatingSession = false;
        previousSlot = -1;
        foodSlot = -1;
        ticksWithoutUsingItem = 0;
    }
}
