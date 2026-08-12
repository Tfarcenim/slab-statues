package tfar.slabstatues;

import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

public class SlabStatues implements ModInitializer, UseEntityCallback, PlayerBlockBreakEvents.After {
    public static final String MOD_ID = "slab_statues";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.
        UseEntityCallback.EVENT.register(this);
        PlayerBlockBreakEvents.AFTER.register(this);
        /*try {
            WScratchpad.main();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/
        DataAttachments.init();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public InteractionResult interact(Player player, Level level, InteractionHand hand, Entity entity, EntityHitResult hitResult) {
        if (entity instanceof ArmorStand armorStand) {
            BlockState blockState = armorStand.getBlockStateOn();
            if (blockState.is(BlockTags.SLABS)) {
                ItemStack stack = player.getItemInHand(hand);
              /*  if (stack.getItem() == Items.WITHER_SKELETON_SKULL) {
                    StatueMap.spawnStatueMob(player,level,stack,armorStand,EntityTypes.WITHER_SKELETON);
                    return InteractionResult.SUCCESS;
                } else*/ if (stack.getItem() == Items.CREEPER_HEAD) {
                    StatueMap.spawnStatueMob(player,level,stack,armorStand,EntityTypes.CREEPER);
                    return InteractionResult.SUCCESS;
                } else if (stack.getItem() == Items.PIGLIN_HEAD) {
                    StatueMap.spawnStatueMob(player,level,stack,armorStand,EntityTypes.PIGLIN);
                }
                else if (stack.getItem() == Items.ZOMBIE_HEAD) {
                    StatueMap.spawnStatueMob(player,level,stack,armorStand,EntityTypes.ZOMBIE);
                    return InteractionResult.SUCCESS;
                } else if (stack.getItem() == Items.PLAYER_HEAD) {
                    ResolvableProfile resolvableProfile = stack.get(DataComponents.PROFILE);

                    if (resolvableProfile instanceof ResolvableProfile.Static aStatic) {
                        return aStatic.contents.right().map(partial -> {
                            PropertyMap properties = partial.properties();
                            Collection <Property> propertiesCollection = properties.get("textures");
                            InteractionResult interactionResult = StatueMap.spawnCustom(player, level, stack, armorStand, propertiesCollection);
                            return interactionResult;
                        }).orElse(InteractionResult.PASS);
                    }
                    //minecraft:player_head[minecraft:profile={properties:[{name:"textures",value:"eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTUwMjk0YTE3NDczMTBmMTA0MTI0YzYzNzNjYzYzOWI3MTJiYWE1N2I3ZDkyNjI5N2I2NDUxODhiN2JiOWFiOSJ9fX0="}]}] run function statue:spawn/allay
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public void afterBlockBreak(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
        if (level instanceof ServerLevel serverLevel && state.is(BlockTags.SLABS)) {
            //drop the skull and armor stand
            Mob mob = getMobAbove(serverLevel, pos);
            if (mob != null) {
                ItemStack skull = DataAttachments.getSkullItem(mob);
                Block.popResource(level,pos,skull);
                Block.popResource(level,pos,new ItemStack(Items.ARMOR_STAND));
                mob.discard();
            }
        }
    }

    public static Mob getMobAbove(ServerLevel level,BlockPos pos) {
        List<Mob> entityList = level.getEntities(EntityTypeTest.forClass(Mob.class),
                new AABB(pos), entity -> entity instanceof  Mob && entity.entityTags().contains("Statue"));
        if (entityList.isEmpty()) return null;
        return entityList.getFirst();
    }

}
