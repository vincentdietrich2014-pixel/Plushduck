
package de.plushduck;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import static net.minecraft.commands.Commands.literal;

public class PlushDuck implements ModInitializer {

    public static final String MOD_ID = "plushduck";
    public static EntityType<PlushDuckEntity> DUCK;

    @Override
    public void onInitialize() {

        Identifier id = Identifier.fromNamespaceAndPath(
            MOD_ID, "plush_duck"
        );

        ResourceKey<EntityType<?>> key =
            ResourceKey.create(Registries.ENTITY_TYPE, id);

        DUCK = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            key,
            EntityType.Builder.<PlushDuckEntity>of(
                PlushDuckEntity::new,
                MobCategory.MISC
            )
            .sized(0.55f, 0.42f)
            .clientTrackingRange(10)
            .build(key)
        );

        CommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess, environment) ->
                dispatcher.register(
                    literal("duck").executes(context -> {

                        ServerPlayer player =
                            context.getSource().getPlayerOrException();

                        PlushDuckEntity existing =
                            player.level().getEntitiesOfClass(
                                PlushDuckEntity.class,
                                player.getBoundingBox().inflate(3),
                                duck -> duck.getVehicle() == player
                            ).stream().findFirst().orElse(null);

                        if (existing != null) {
                            existing.stopRiding();
                            existing.discard();

                            context.getSource().sendSuccess(
                                () -> Component.literal(
                                    "Deine Ente ist abgestiegen!"
                                ), false
                            );
                        } else {
                            PlushDuckEntity duck =
                                new PlushDuckEntity(DUCK, player.level());

                            duck.setPos(
                                player.getX(),
                                player.getY(),
                                player.getZ()
                            );

                            duck.setYRot(player.getYRot());

                            player.level().addFreshEntity(duck);
                            duck.startRiding(player);

                            context.getSource().sendSuccess(
                                () -> Component.literal(
                                    "Quak! Deine Ente ist da!"
                                ), false
                            );
                        }

                        return 1;
                    })
                )
        );
    }
}
