package ru.pochita;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.wolf.Wolf;

public final class PochitaMod implements ModInitializer {
    public static final String MOD_ID = "pochita_npc";
    private static final String POCHITA_NAME = "Почита";
    private static final String SPAWNED_TAG = "pochita_npc.spawned";

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.player;
            if (!(player.level() instanceof ServerLevel world)) return;

            // Почита выдаётся один раз и не дублируется при перезаходе.
            if (player.entityTags().contains(SPAWNED_TAG)) return;

            Wolf pochita = EntityTypes.WOLF.create(world, EntitySpawnReason.TRIGGERED);
            if (pochita == null) return;

            BlockPos spawnPos = player.blockPosition();
            pochita.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
            pochita.setCustomName(Component.literal(POCHITA_NAME));
            pochita.setCustomNameVisible(true);
            pochita.setPersistenceRequired();
            pochita.tame(player);
            if (!world.addFreshEntity(pochita)) return;
            player.addTag(SPAWNED_TAG);
            player.sendSystemMessage(Component.literal("Почита появилась рядом! Это тестовая модель-заглушка."));
        });
    }
              }
