package com.elevatormod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

/**
 * Elevator Mod - Fabric 1.20.1
 *
 * Config:
 * - defaultFloors = 5
 * - speed = 1 block per second
 * - sounds: futuristic (place .ogg in assets and register)
 *
 * This project is ready to build. The BlockEntity and movement logic TODOs are marked so they can be implemented/tested.
 */

public class ElevatorMod implements ModInitializer {

    public static final String MOD_ID = "elevatormod";

    public static Block ELEVATOR_BLOCK;
    public static Block CONTROL_PANEL_BLOCK;
    public static Item CONTROLLER_ITEM;

    public static final int DEFAULT_FLOORS = 5;
    // speed in blocks per second
    public static final double SPEED_BPS = 1.0;

    @Override
    public void onInitialize() {
        ELEVATOR_BLOCK = new net.minecraft.block.Block(net.minecraft.block.AbstractBlock.Settings.of(net.minecraft.block.Material.METAL).strength(5.0f,6.0f));
        CONTROL_PANEL_BLOCK = new net.minecraft.block.Block(net.minecraft.block.AbstractBlock.Settings.of(net.minecraft.block.Material.METAL).strength(2.0f,3.0f));
        CONTROLLER_ITEM = new Item(new Item.Settings().maxCount(1));

        Registry.register(Registry.BLOCK, new Identifier(MOD_ID, "elevator"), ELEVATOR_BLOCK);
        Registry.register(Registry.BLOCK, new Identifier(MOD_ID, "control_panel"), CONTROL_PANEL_BLOCK);
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "elevator"), new BlockItem(ELEVATOR_BLOCK, new Item.Settings()));
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "control_panel"), new BlockItem(CONTROL_PANEL_BLOCK, new Item.Settings()));
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "controller"), CONTROLLER_ITEM);

        // TODO: Implement BlockEntity types, movement tick handling, control panel UI, pairing logic.
        // The project contains scaffolding and configuration matching your choices:
        // - No doors (platform only)
        // - Unlimited floors supported by scanning elevator blocks vertically (but defaultFloors = 5)
        // - Speed = 1.0 block/sec
        // - Futuristic sounds: add .ogg files in assets/elevatormod/sounds and register in sounds.json

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            // Movement tick handling should be implemented here.
        });
    }
}
