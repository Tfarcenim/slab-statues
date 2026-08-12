package tfar.slabstatues;

import com.mojang.authlib.properties.Property;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.TraderLlama;
import net.minecraft.world.entity.animal.equine.Variant;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.feline.CatVariant;
import net.minecraft.world.entity.animal.feline.CatVariants;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.frog.FrogVariant;
import net.minecraft.world.entity.animal.frog.FrogVariants;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.animal.panda.Panda;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.animal.wolf.WolfVariants;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.entity.npc.villager.VillagerType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

import java.util.*;

public class StatueMap {
    public static final Property allay = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTUwMjk0YTE3NDczMTBmMTA0MTI0YzYzNzNjYzYzOWI3MTJiYWE1N2I3ZDkyNjI5N2I2NDUxODhiN2JiOWFiOSJ9fX0=");
    public static final Property armadilloNormal = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTg1MmIzM2JhMjk0ZjU2MDA5MDc1MmQxMTNmZTcyOGNiYzdkZDA0MjAyOWEzOGQ1MzgyZDY1YTIxNDYwNjhiNyJ9fX0=");
    public static final Property armadilloScared = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTc4ODMzODQ0MzE5OTA5ZjEyMzg0MDUwMTVkODc0MGFlOTZjNmZiM2ZhNGM3MzllMWNkZmMzNzljZDdlOWE2In19fQ==");
    public static final Property axolotlLucy = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWMxMzhmNDAxYzY3ZmMyZTFlMzg3ZDljOTBhOTY5MTc3MmVlNDg2ZThkZGJmMmVkMzc1ZmM4MzQ4NzQ2ZjkzNiJ9fX0=");// statue:spawn/axolotl/lucy
    public static final Property axolotlWild = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGQ3ZWZlMDIwMTJjZjMxYWUyNzA4ZTdkN2RmMDc5NzI2NTc1YzdlZTg1MDQzMjgxNzVmZTU0NDcwODE4N2RjZSJ9fX0=");// statue:spawn/axolotl/wild
    public static final Property axolotlGold = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2Y4MGNjMTQ5MmU0NDY2OGNjY2RiNDAxNzhjM2E2Njg5ZThkZmMwZDIzNGU5ODU1M2ZiN2RlYmMyNmZjYWVhYyJ9fX0=");// statue:spawn/axolotl/gold
    public static final Property axolotlCyan = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTFjMmQwYzNiOTZhZDQ1YjQ2NjM4OGUwMjhiMjQ3YWFmZTM2YjI2YjEyYzQxMWVjYjcyZTliNTBlYTIxZTUyYyJ9fX0=");// statue:spawn/axolotl/cyan
    public static final Property axolotlBlue = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTljOTJlNWJmMzk0ZTY0NWVkN2Y4NDEyMmFlZmIyYjc2NzJlMmFjMDU2NzIyY2QxYmFkMjFmMWYxOTk2OWQzOSJ9fX0=");// statue:spawn/axolotl/blue
    public static final Property bat = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmRlNzVhMmNjMWM5NTBlODJmNjJhYmUyMGQ0Mjc1NDM3OWRmYWQ2ZjVmZjU0NmU1OGYxYzA5MDYxODYyYmI5MiJ9fX0=");// statue:spawn/bat
    public static final Property beeNoAngerNoNectar = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTlhYzE2ZjI5NmI0NjFkMDVlYTA3ODVkNDc3MDMzZTUyNzM1OGI0ZjMwYzI2NmFhMDJmMDIwMTU3ZmZjYTczNiJ9fX0=");// statue:spawn/bee/noanger_nonectar
    public static final Property beeNoAngerNectar = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjcyN2QwYWIwM2Y1Y2QwMjJmODcwNWQzZjdmMTMzY2E0OTIwZWFlOGUxZTQ3YjUwNzQ0MzNhMTM3ZTY5MWU0ZSJ9fX0=");// statue:spawn/bee/noanger_nectar
    public static final Property beeAngerNoNectar = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQwMDIyM2YxZmE1NDc0MWQ0MjFkN2U4MDQ2NDA5ZDVmM2UxNWM3ZjQzNjRiMWI3Mzk5NDAyMDhmM2I2ODZkNCJ9fX0=");// statue:spawn/bee/anger_nonectar
    public static final Property beeAngerNectar = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTZiNzRlMDUyYjc0Mjg4Nzk5YmE2ZDlmMzVjNWQwMjIxY2Y4YjA0MzMxNTQ3ZWMyZjY4ZDczNTk3YWUyYzliIn19fQ==");// statue:spawn/bee/anger_nectar
    public static final Property blaze = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzEyYWQ2MTQ0M2M4NWM4N2ViOWU4ZDg3NGQ4Zjg3MWU5OWE3MzA5OWJiOTlhMjcxNjI1ODhkNGM1Mjg3MzEwZSJ9fX0=");// statue:spawn/blaze
    public static final Property camel = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmE0Yzk1YmZhMGI2MTcyMjI1NTM4OTE0MWI1MDVjZjFhMzhiYWQ5YjBlZjU0M2RlNjE5ZjBjYzkyMjFlZDk3NCJ9fX0=");// statue:spawn/camel

    public static final Map<ResourceKey<CatVariant>,Property> CAT_MAP  = new HashMap<>();

    static {
        CAT_MAP.put(CatVariants.TABBY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGUyOGQzMGRiM2Y4YzNmZTUwY2E0ZjI2ZjMwNzVlMzZmMDAzYWU4MDI4MTM1YThjZDY5MmYyNGM5YTk4YWUxYiJ9fX0="));// statue:spawn/cat/tabby
        CAT_MAP.put(CatVariants.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGZkMTBjOGU3NWY2NzM5OGM0NzU4N2QyNWZjMTQ2ZjMxMWMwNTNjYzVkMGFlYWI4NzkwYmNlMzZlZTg4ZjVmOCJ9fX0="));// statue:spawn/cat/tuxedo
        CAT_MAP.put(CatVariants.RED, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjExM2RiZDNjNmEwNzhhMTdiNGVkYjc4Y2UwN2Q4MzZjMzhkYWNlNTAyN2Q0YjBhODNmZDYwZTdjYTdhMGZjYiJ9fX0="));// statue:spawn/cat/ginger
        CAT_MAP.put(CatVariants.SIAMESE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDViM2Y4Y2E0YjNhNTU1Y2NiM2QxOTQ0NDk4MDhiNGM5ZDc4MzMyNzE5NzgwMGQ0ZDY1OTc0Y2M2ODVhZjJlYSJ9fX0="));// statue:spawn/cat/siamese
        CAT_MAP.put(CatVariants.BRITISH_SHORTHAIR,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTM4OWUwZDVkM2U4MWY4NGI1NzBlMjk3ODI0NGIzYTczZTVhMjJiY2RiNjg3NGI0NGVmNWQwZjY2Y2EyNGVlYyJ9fX0="));// statue:spawn/cat/british
        CAT_MAP.put(CatVariants.CALICO,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzQwMDk3MjcxYmI2ODBmZTk4MWU4NTllOGJhOTNmZWEyOGI4MTNiMTA0MmJkMjc3ZWEzMzI5YmVjNDkzZWVmMyJ9fX0="));// statue:spawn/cat/calico
        CAT_MAP.put(CatVariants.PERSIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmY0MGM3NDYyNjBlZjkxYzk2YjI3MTU5Nzk1ZTg3MTkxYWU3Y2UzZDVmNzY3YmY4Yzc0ZmFhZDk2ODlhZjI1ZCJ9fX0="));// statue:spawn/cat/persian
        CAT_MAP.put(CatVariants.RAGDOLL, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM3YTQ1ZDI1ODg5ZTNmZGY3Nzk3Y2IyNThlMjZkNGU5NGY1YmMxM2VlZjAwNzk1ZGFmZWYyZTgzZTBhYjUxMSJ9fX0="));// statue:spawn/cat/ragdoll
        CAT_MAP.put(CatVariants.WHITE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjFkMTVhYzk1NThlOThiODlhY2E4OWQzODE5NTAzZjFjNTI1NmMyMTk3ZGQzYzM0ZGY1YWFjNGQ3MmU3ZmJlZCJ9fX0="));// statue:spawn/cat/white
        CAT_MAP.put(CatVariants.JELLIE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTBkYjQxMzc2Y2E1N2RmMTBmY2IxNTM5ZTg2NjU0ZWVjZmQzNmQzZmU3NWU4MTc2ODg1ZTkzMTg1ZGYyODBhNSJ9fX0="));// statue:spawn/cat/jellie
        CAT_MAP.put(CatVariants.ALL_BLACK, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjJjMWU4MWZmMDNlODJhM2U3MWUwY2Q1ZmJlYzYwN2UxMTM2MTA4OWFhNDdmMjkwZDQ2YzhhMmMwNzQ2MGQ5MiJ9fX0="));// statue:spawn/cat/black
    }

    public static final Property CAVE_SPIDER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2U4NTUzODBiNTQyZGQyMjI2NTk5NzhhOTY3Nzc2NGY5NTM3ZTc5YTZjNTA1MDU4MTEyMDFiODU3MDRlYjcwNSJ9fX0=");// statue:spawn/cave_spider
    public static final Property CHICKEN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2FkM2RkMDA4M2ZhYTY5YTA2MmY5YWQ4MTQxOGY1YTU5NjE4MGJmMTU5MmU0YjhkMTMwM2IyMzBiNjRiYzc5ZSJ9fX0=");// statue:spawn/chicken
    public static final Property COD = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzg5MmQ3ZGQ2YWFkZjM1Zjg2ZGEyN2ZiNjNkYTRlZGRhMjExZGY5NmQyODI5ZjY5MTQ2MmE0ZmIxY2FiMCJ9fX0=");// statue:spawn/cod
    public static final Property COW = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzhlNTQ4YzgxYjEwNzQ5NWE4OTM3NTc5NWRkNjEzNzc1NzdjYWEzMzE4MjBlMDJhYTU1ZmVkOTdmOGYxNDRmYSJ9fX0=");// statue:spawn/cow

    public static final Property CHARGED_CREEPER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDcxZjU5ZTNmOTVmZDBiOTlmOTY2MDYxYmQzN2VjNDFhYmRlNzQzMjE5MzBmZDQ0ZDUyODU0Y2I0MGQzZDEyMyJ9fX0=");// statue:spawn/charged_creeper
    public static final Property DOLPHIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGU5Njg4Yjk1MGQ4ODBiNTViN2FhMmNmY2Q3NmU1YTBmYTk0YWFjNmQxNmY3OGU4MzNmNzQ0M2VhMjlmZWQzIn19fQ==");// statue:spawn/dolphin
    public static final Property DONKEY = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2FjNzkwNzQwZGE2NTE2MmNkM2EwNmNmMWZhODY5NzkwZTcyNDE2MzA2NmQzNDlkYmQyNDM0OWFmYWNmYmNhYiJ9fX0=");// statue:spawn/donkey
    public static final Property DROWNED = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzNmN2NjZjYxZGJjM2Y5ZmU5YTYzMzNjZGUwYzBlMTQzOTllYjJlZWE3MWQzNGNmMjIzYjNhY2UyMjA1MSJ9fX0=");// statue:spawn/drowned
    public static final Property ELDER_GUARDIAN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzBmODY4Y2FmMTljZjIxMjRmMGZlZjk4ZTZiODc3M2QyN2ZiZjQyZDkzYWFiMDZiMjJlZTAzM2IyYWVlNjQ0NyJ9fX0=");// statue:spawn/elder_guardian
    public static final Property ENDERMAN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2E1OWJiMGE3YTMyOTY1YjNkOTBkOGVhZmE4OTlkMTgzNWY0MjQ1MDllYWRkNGU2YjcwOWFkYTUwYjljZiJ9fX0=");// statue:spawn/enderman
    public static final Property ENDERMITE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODRhYWZmYTRjMDllMmVhZmI4NWQzNTIyMTIyZGIwYWE0NTg3NGJlYTRlM2Y1ZTc1NjZiNGQxNjZjN2RmOCJ9fX0=");// statue:spawn/endermite
    public static final Property EVOKER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzhhZWNkYTRkNjgyZjJiNjQxNjM1YjU3NmRiN2ViYjZjOGU1YjFhMzMxNzJkMjhmNmE4MWUzMjg3MjkzYzQ3NyJ9fX0=");// statue:spawn/evoker
    public static final Property FOX = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDg5NTRhNDJlNjllMDg4MWFlNmQyNGQ0MjgxNDU5YzE0NGEwZDVhOTY4YWVkMzVkNmQzZDczYTNjNjVkMjZhIn19fQ==");// statue:spawn/fox
    public static final Property SNOW_FOX = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDE0MzYzNzdlYjRjNGI0ZTM5ZmIwZTFlZDg4OTlmYjYxZWUxODE0YTkxNjliOGQwODcyOWVmMDFkYzg1ZDFiYSJ9fX0=");// statue:spawn/snow_fox

    public static final Map<ResourceKey<FrogVariant>,Property> FROG_MAP  = new HashMap<>();

    static {
        FROG_MAP.put(FrogVariants.TEMPERATE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWYzZTI5ZGQ5NDdhMTc3ODk1ZjYxMjFkMjMzMWI2NWFjM2Y4OTZmZGE0YmRkMTE1MTQ5MWU0MGI4MDQ5NTJhNyJ9fX0="));// statue:spawn/frog/temperate
        FROG_MAP.put(FrogVariants.WARM,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWU5MzEyYjViMmJhYjlhZDUxZWE0YjZhNDA3ZDZkMzkwYmI1MDQzNDA4NzU3Yjk3NmE3NTU2ODk4YWM0M2RlMCJ9fX0="));// statue:spawn/frog/warm
        FROG_MAP.put(FrogVariants.COLD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjdiY2NjYzEyNWE0MTEwNDM0YTg1YzQwYWRhMDM5ZDA1MGYxNGVmN2RiMzRhMzQ0NDA2NzMxMGY4Y2U2OTYwNiJ9fX0="));// statue:spawn/frog/cold
    }

    public static final Property GHAST = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjRhYjhhMjJlNzY4N2NjNGM3OGYzYjZmZjViMWViMDQ5MTdiNTFjZDNjZDdkYmNlMzYxNzExNjBiM2M3N2NlZCJ9fX0=");// statue:spawn/ghast
    public static final Property GLOW_SQUID = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTczMjdlZTExODEyYjc2NGM3YWRlNzBiMjgyY2NlNGM1OGU2MzViMjAxNTI0NDA4MWQxNDkwNTQzZGE3MjgwZSJ9fX0=");// statue:spawn/glow_squid

    public static final Property GOAT_BOTH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTY2MjMzNmQ4YWUwOTI0MDdlNThmN2NjODBkMjBmMjBlNzY1MDM1N2E0NTRjZTE2ZTMzMDc2MTlhMDExMDY0OCJ9fX0=");// statue:spawn/goat/goat
    public static final Property GOAT_LEFT = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTYxYjhhYjhkMmRhODFiMzBhMGEwNmRjNDA1M2EwMWM5Y2ZjMTk5MTJhZGQ2MTgzZDkwYWE1ZmMzOGRlZDMyYiJ9fX0=");// statue:spawn/goat/goatleft
    public static final Property GOAT_RIGHT = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWU3NDFiYzMwMzFiODNjMDc0YTRjN2I1NDQ5ZGI0M2U5YTIyMTkwMjQxYTlhNTc1NjRmODM3M2M2NTMyNjRlMCJ9fX0=");// statue:spawn/goat/goatnone
    public static final Property GOAT_NONE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWY2MzQ4Mjk5YTU2MDM1MzIxMDIzMGIzMTNlODUzNGU5NWYyOTFkNDZhMjFjNTg1NjJiMTFhMTU4N2EzZjFhZSJ9fX0=");// statue:spawn/goat/goatright

    public static final Property GUARDIAN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjhlNzI1Nzc5YzIzNGM1OTBjY2U4NTRkYjVjMTA0ODVlZDhkOGEzM2ZhOWIyYmRjMzQyNGI2OGJiMTM4MGJlZCJ9fX0=");// statue:spawn/guardian
    public static final Property HOGLIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWJiOWJjMGYwMWRiZDc2MmEwOGQ5ZTc3YzA4MDY5ZWQ3Yzk1MzY0YWEzMGNhMTA3MjIwODU2MWI3MzBlOGQ3NSJ9fX0=");// statue:spawn/hoglin

    public static final Map<Variant,Property> HORSE_MAP = new HashMap<>();

    static {
        HORSE_MAP.put(Variant.WHITE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWNkOGMyNGEzZmQ5MGJjYWU2OWZhMWZhZTA4YmExNmMzN2Y0MmNhZGE3MWQ0NGVkZTJjNjRlMDBjOTE1NzZkOSJ9fX0="));// statue:spawn/horse/white
        HORSE_MAP.put(Variant.CREAMY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTZiMWQyZjdiMjEzMDk2MzEwNjdlMmVjMjNjMDJlNGYyZDY3Nzc2YzNiNjg3NmZiZDI4YzVhYWM5YmVhNzIyZSJ9fX0="));// statue:spawn/horse/creamy
        HORSE_MAP.put(Variant.CHESTNUT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGM0OGZkYTYyZWMwZDA4MzVlMTIzZDA4MmI1Yzk2MDRkZGIyZjE4MjI0ZjExNTQ5NDllYzdhYWNhMzQ1Mjc2OCJ9fX0="));// statue:spawn/horse/chestnut
        HORSE_MAP.put(Variant.BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGJlNWM3ZGE3MTc3ZDExYmUxNDJiZGEzNmZhYTk2MzkyNmQzMDIxNWMwZjBkMjI5NjgwOTNjNGFlMjIxZjE2ZCJ9fX0="));// statue:spawn/horse/brown
        HORSE_MAP.put(Variant.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWZhM2M5ZWViYjhkNjE3ODlkYTU5ZGM2ZjUzZDZlNTM0YjNlNDQzZTc5ZWZmYzYyYWVmNzViMDA3YjMzNTg4OSJ9fX0="));// statue:spawn/horse/black
        HORSE_MAP.put(Variant.GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTBlMjE5MTNhZWU4NGFlY2FkZjU0OTcxYzQyY2ZkMzIzNTQzNDI4MzhjOTYyMGUxZTljYTJmZjU5OWFkYTZlYyJ9fX0="));// statue:spawn/horse/gray
        HORSE_MAP.put(Variant.DARK_BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODljYjJmOGVlMzc5NjRhYjdlZGIzYWQxNjE0MzY1YzU1M2I5NGI2MGRjODMzYWM0NGZmODkxMzE2ODUxMWRkMyJ9fX0="));// statue:spawn/horse/dark_brown
    }

    public static final Property HUSK = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzMzODMxOGJjOTFhMzZjZDVhYjZhYTg4NWM5YTRlZTJiZGFjZGFhNWM2NmIyYTk5ZGZiMGE1NjA5ODNmMjQ4MCJ9fX0=");// statue:spawn/husk
    public static final Property ILLUSIONER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDYzOWQzMjVmNDQ5NDI1OGE0NzNhOTNhM2I0N2YzNGEwYzUxYjNmY2VhZjU5ZmVlODcyMDVhNWU3ZmYzMWY2OCJ9fX0=");// statue:spawn/illusioner
    public static final Property IRON_GOLEM = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDI3MTkxM2EzZmM4ZjU2YmRmNmI5MGE0YjRlZDZhMDVjNTYyY2UwMDc2YjUzNDRkNDQ0ZmIyYjA0MGFlNTdkIn19fQ==");// statue:spawn/iron_golem

    public static final Property JEB_SHEEP = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQ5YTIwZjE2NDk2NGFhZTU3MWM1OWM5MmM4OGQyNTQ2YjI2OTIzZGM1MWQ0Y2JlNzBhMjg0ODAwM2ZhOGQ4YiJ9fX0=");// statue:spawn/sheep/jebsheep

    public static final Map<Llama.Variant,Property> LLAMA_MAP = new HashMap<>();

    static {
        LLAMA_MAP.put(Llama.Variant.CREAMY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmFlMjVkZGMyZDI1MzljNTY1ZGZmMmFhNTAwNjAzM2YxNGNjMDYzNzlmZTI4YjA3MzFjN2JkYzY1YmEwZTAxNiJ9fX0="));// statue:spawn/llama/creamy
        LLAMA_MAP.put(Llama.Variant.WHITE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGU3MDNhYjAzMWVkNjY2MjJmMTI5NTdlZjU5YThiNWM4YTI2OWNlYmQxOGY5MzI2MjQ4YjY4YzNiYmUyMDE2MyJ9fX0="));// statue:spawn/llama/white
        LLAMA_MAP.put(Llama.Variant.BROWN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2Y4MzI0NjZkY2M3ZDVlNzcwMmNkZWU0Y2Q1NTVkYmQzOTYzN2QyMGFkZjkzNjdmYjAzY2ZkNjg4OGJhYWFlNyJ9fX0="));// statue:spawn/llama/brown
        LLAMA_MAP.put(Llama.Variant.GRAY, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmQyZmZjZTlhMTc0ZmUxYzA4NGUyZDgyMDUyMTgyZDk0Zjk1ZWQ0MzZiNzVmZjdlYTdhNGU5NGQ5NGM3MmQ4YSJ9fX0="));// statue:spawn/llama/gray
    }

    public static final Property MAGMA_CUBE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGY3ODBiMmZiZmMyNjZiNmQ5N2E4MDIwYjI4MzczNTFkNGM5ZWVkYmJhYmFkMmE4MDQ1MjcyYzMzYzY5MDE1OSJ9fX0=");// statue:spawn/magma_cube
    public static final Property MOOSHROOM = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmQ0YjNkZTY5OWVlOWU0ODJkN2U1MDZkYmM0YjQ2NDY0YjlhM2U5ZDA3M2NhNzk5NGJjYmNkM2VhYzI1MWE1OSJ9fX0=");// statue:spawn/mooshroom
    public static final Property BROWN_MOOSHROOM = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGE1OTcwOTJjYjI1ZmU1YTkzMDZiOWFiOGU5OTVmYjJkZjQwYTZhNzZmMzE0NThkZmIyNzAxYzcxYWI5YWFlMyJ9fX0=");// statue:spawn/brown_mushroom
    public static final Property MULE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWFlMDQ1OTA2Y2ZjY2JjNjQ4N2JlZDRjOGQ1ZDg1ZTZkYWIyOWFhZDE0OWFjOTllYjY2ZjcyNDNjZTRmZmU3NiJ9fX0=");// statue:spawn/mule
    public static final Property OCELOT = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTY1N2NkNWMyOTg5ZmY5NzU3MGZlYzRkZGNkYzY5MjZhNjhhMzM5MzI1MGMxYmUxZjBiMTE0YTFkYjEifX19");// statue:spawn/ocelot

    public static final Map<Panda.Gene,Property> PANDA_MAP = new HashMap<>();

    static {
        PANDA_MAP.put(Panda.Gene.AGGRESSIVE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjUwMjkyMDMxY2JmZWFiYjI1ODRiYjU4YzU0ZmYyY2NhNmVhYjRlZWNhZmI2NmNjZTk3NTA1MzBlZDI4ODIxYiJ9fX0="));// statue:spawn/panda/aggressive
        PANDA_MAP.put(Panda.Gene.LAZY, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTNlNWQzN2E4NDBkNWJhMWRhZDgzMGFiOGE5OWRiYTFhZjFjZjgwMjNiZjRhMTBjZGEzNzg3NDRiOGUyMzA4OCJ9fX0="));// statue:spawn/panda/lazy
        PANDA_MAP.put(Panda.Gene.PLAYFUL, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTFmZWU1NjEwYTkxZjQxMDYyMTdjMGZmMTQ0YWRjMmI5OTA3ZWMzOWI1NmRkOWM2NmE4YzlmNjY1YTc5YWE5In19fQ=="));// statue:spawn/panda/playful
        PANDA_MAP.put(Panda.Gene.WORRIED, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmQ2MmNjYWViNTY0M2UyYmZmOTdiNTNkOTlhMWYzYzQ1MDIwZTc2YjgxMmJlOWUzZmY5MmJhYThkZWY4ZGJmMSJ9fX0="));// statue:spawn/panda/worried
        PANDA_MAP.put(Panda.Gene.BROWN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzAyOTM4Y2JjZmNhMjY2ZWE2YTRlMzhhNzQ5NmU5NzAzYTNmMTUwNDI2NjAwNmYzNWFiMzY1MWQxYzFhNTc5MSJ9fX0="));// statue:spawn/panda/brown_panda
        PANDA_MAP.put(Panda.Gene.WEAK, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODMwZDdiOTcxOTJjZDkxOWU0MGJkMjNhMjQxN2E1OWU3OGJhYWUzMWUzMzM2OTdjYzYxZDNmOTU4OTE0OGU1ZCJ9fX0="));// statue:spawn/panda/weak
        PANDA_MAP.put(Panda.Gene.NORMAL, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmE3OGU4ODBhY2UxYTYzMjJjNDkzMWU1MjY5MzYxM2EyZGViZjI1ZDI4ZDgxOTU4ODY1ZjQ3NDlmYTk0ZmI0MiJ9fX0="));// statue:spawn/panda/panda
    }

    public static final Map<Parrot.Variant,Property> PARROT_MAP = new HashMap<>();

    static {
        PARROT_MAP.put(Parrot.Variant.RED_BLUE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWQxYTE2OGJjNzJjYjMxNGY3Yzg2ZmVlZjlkOWJjNzYxMjM2NTI0NGNlNjdmMGExMDRmY2UwNDIwMzQzMGMxZCJ9fX0="));// statue:spawn/parrot/red
        PARROT_MAP.put(Parrot.Variant.BLUE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjBlMDNiMTBjMTVlZTU2MDE0MjM4NjdkZmI4YmNiY2JjOTE5Y2E5NmMwZWVhNjMwNzNlYzhlNzk1ZWFiZDA1ZiJ9fX0="));// statue:spawn/parrot/blue
        PARROT_MAP.put(Parrot.Variant.GREEN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWZjOWEzYjlkNTg3OWMyMTUwOTg0ZGJmZTU4OGNjMmU2MWZiMWRlMWU2MGZkMmE0NjlmNjlkZDRiNmY2YTk5MyJ9fX0="));// statue:spawn/parrot/green
        PARROT_MAP.put(Parrot.Variant.YELLOW_BLUE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmM2NDcxZjIzNTQ3YjJkYmRmNjAzNDdlYTEyOGY4ZWIyYmFhNmE3OWIwNDAxNzI0ZjIzYmQ0ZTI1NjRhMmI2MSJ9fX0="));// statue:spawn/parrot/cyan
        PARROT_MAP.put(Parrot.Variant.GRAY, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTNjMzQ3MjJhYzY0NDk2YzliODRkMGM1NDAxOWRhYWU2MTg1ZDYwOTQ5OTAxMzNhZDY4MTBlZWEzZDI0MDY3YSJ9fX0="));// statue:spawn/parrot/gray
    }


    public static final Property PHANTOM = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2U5NTE1M2VjMjMyODRiMjgzZjAwZDE5ZDI5NzU2ZjI0NDMxM2EwNjFiNzBhYzAzYjk3ZDIzNmVlNTdiZDk4MiJ9fX0=");// statue:spawn/phantom
    public static final Property PIG = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmVlODUxNDg5MmYzZDc4YTMyZTg0NTZmY2JiOGM2MDgxZTIxYjI0NmQ4MmYzOThiZDk2OWZlYzE5ZDNjMjdiMyJ9fX0=");// statue:spawn/pig
    public static final Property PIGLIN_BRUTE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQzNWQzNzM2MjRmNDU1YjlmOWRmODljMTAxODc3Yzc2YzA2Mjg1YjRhZDFlZTQ4NTNiMTE5YzVhNWY4YzUzNSJ9fX0=");// statue:spawn/piglin_brute
    public static final Property PILLAGER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmUzOWI0NmY4MWZkNmUxMjYxZTE0ODU4OGNkOWEzOWYxZjA5OWQzMDA1YTExODljN2JmN2IzZjc4MGNkMGU3NyJ9fX0=");// statue:spawn/pillager
    public static final Property POLAR_BEAR = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2QzY2Q4NTQ4ZTdkY2ViNWMyMzk0ZDFiMDBkYTJjNjFmZmMwZGRlNDYyMjliMTA1MDllYjI3YTBkY2IyM2JmYiJ9fX0=");// statue:spawn/polar_bear
    public static final Property PUFFERFISH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTcxNTI4NzZiYzNhOTZkZDJhMjI5OTI0NWVkYjNiZWVmNjQ3YzhhNTZhYzg4NTNhNjg3YzNlN2I1ZDhiYiJ9fX0=");// statue:spawn/pufferfish


    public static final Map<Rabbit.Variant,Property> RABBIT_MAP = new HashMap<>();

    static {
        //RABBIT_MAP.put(Variant.T, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDUxMzJmMjg4NjVjZTRkYzA2MDYzNjkzOTQ0NzQ0MGZmMDQzMzk3N2YzYjZjNzNhZGM2NzRkYjJmYjRkYjY5NiJ9fX0=");// statue:spawn/rabbit/toast
        RABBIT_MAP.put(Rabbit.Variant.BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzFkYjM4ZWYzYzFhMWQ1OWY3NzlhMGNkOWY5ZTYxNmRlMGNjOWFjYzc3MzRiOGZhY2MzNmZjNGVhNDBkMDIzNSJ9fX0="));// statue:spawn/rabbit/brown
        RABBIT_MAP.put(Rabbit.Variant.WHITE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTBkY2RkYzIzNjk3MmVkY2Q0OGU4MjViNmIwMDU0YjdiNmUxYTc4MWU2ZjEyYWUwNGMxNGEwNzgyN2NhOGRjYyJ9fX0="));// statue:spawn/rabbit/white
        RABBIT_MAP.put(Rabbit.Variant.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTlhNjc1ZWRiM2NiYTBmMzQzNmFlOTQ3M2NmMDM1OTJiN2E0OWQzODgxMzU3OTA4NGQ2MzdlNzY1OTk5OWI4ZSJ9fX0="));// statue:spawn/rabbit/black
        RABBIT_MAP.put(Rabbit.Variant.WHITE_SPLOTCHED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzJmMzllMGE2MDMzODZjYTFlZTM2MjM2ZTBiNDkwYTE1NDdlNmUyYTg5OTExNjc0NTA5MDM3ZmI2ZjcxMTgxMCJ9fX0="));// statue:spawn/rabbit/blackandwhite
        RABBIT_MAP.put(Rabbit.Variant.GOLD,  new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmE2MzYxZmVhMjRiMTExZWQ3OGMxZmVmYzI5NTIxMmU4YTU5YjBjODhiNjU2MDYyNTI3YjE3YTJkNzQ4OWM4MSJ9fX0="));// statue:spawn/rabbit/gold
        RABBIT_MAP.put(Rabbit.Variant.SALT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2M0MzQ5ZmU5OTAyZGQ3NmMxMzYxZjhkNmExZjc5YmZmNmY0MzNmM2I3YjE4YTQ3MDU4ZjBhYTE2YjkwNTNmIn19fQ=="));// statue:spawn/rabbit/saltandpepper
        RABBIT_MAP.put(Rabbit.Variant.EVIL, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWY5ODMzN2I4MjQyMjI5ZDk1ZGEyMzA5MDc1NTc4OTc3OGIxOGJmNWQwN2Q2MWY2MjBjZGJkYmJkMjlmYTYxNSJ9fX0="));// statue:spawn/rabbit/killer
    }



    public static final Property RAVAGER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2QyMGJmNTJlYzM5MGEwNzk5Mjk5MTg0ZmM2NzhiZjg0Y2Y3MzJiYjFiZDc4ZmQxYzRiNDQxODU4ZjAyMzVhOCJ9fX0=");// statue:spawn/ravager
    public static final Property SALMON = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGFlYjIxYTI1ZTQ2ODA2Y2U4NTM3ZmJkNjY2ODI4MWNmMTc2Y2VhZmU5NWFmOTBlOTRhNWZkODQ5MjQ4NzgifX19");// statue:spawn/salmon

    public static final Property SCREAMING_GOAT_BOTH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmZlMDAyOGQzOWM5Y2ViYTNjZTU0NTA0ZWU1MzJhNzg3YTExNTI3NjI1MTk0ZDgxZjgyNDE0NDYxOTc1Zjc0MCJ9fX0=");// statue:spawn/goat/screaming
    public static final Property SCREAMING_GOAT_LEFT = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNiYTgwOTNkMjI2ODhmM2I5ODE4NjVlMGZkMjk2OTIyYWQ1OTdiOWJmNWE1NWVmMjBhYzk0OTVkZDBmNjJlOCJ9fX0=");// statue:spawn/goat/screamingleft
    public static final Property SCREAMING_GOAT_NONE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTQ2MTI1NjYwZmYwNzUwYTU0ODdiNDc0NmE1ZmEyNWQ5MWFhMzhhZjYxNDdjYjYyNWQ4ZDZiNGZmZmUzZmM5NSJ9fX0=");// statue:spawn/goat/screamingnone
    public static final Property SCREAMING_GOAT_RIGHT = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjhkNWUyZjdkNzJjODg2ZWM1Mjg0MjU1ODk4YjlmOWZiNWE5N2Y2YzVlNzQwZWVhNWZiZWQ5ZGUzY2NlN2I2NiJ9fX0=");// statue:spawn/goat/screamingright

    public static final Map<DyeColor,Property> SHEEP_MAP = new HashMap<>();

    static {
        SHEEP_MAP.put(DyeColor.CYAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjA1NTgzODdiNjY1OGY1ZTlkY2ZmYzcxOTIxNGI2MDNmNjAzYzRiMDRlNzA4YjdhYWJlNzViY2FlOTFlODA0YyJ9fX0="));// statue:spawn/sheep/cyan
        SHEEP_MAP.put(DyeColor.BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTM5ZWZjNGI0ZWFkZWM0ODU3NmE1NzAwZWM4MTIzOTU1MTAzMjdlNWQxZTdjMTA4ZmQ4YWJjNzc5NjY4NWFhMyJ9fX0="));// statue:spawn/sheep/blue
        SHEEP_MAP.put(DyeColor.BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTU4MTM3MTVjMmYzNGYwNTY0OWY4ZmEzZWFhYTY3ZjFlZGE1ZTZmOWNmOTMwZmE5YzJlMDQxMmQxZjk3MjhlMSJ9fX0="));// statue:spawn/sheep/brown
        SHEEP_MAP.put(DyeColor.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjM0YWM1YjM5OGNmN2M4NmUzZjZmMTg4YTUxMjdkOGIyODNkNzcyYmY1ODg1YzcwZTBjMTMwODA1ZjA2OTk1MCJ9fX0="));// statue:spawn/sheep/black
        SHEEP_MAP.put(DyeColor.GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTZjMmEyNzU1YjIwZGRmZjU1MWE2OTAzZjJkYzdlNjFmMTNlYmUzOWIxZDVjYTkyOWM4N2JkODU4M2VjODAxZiJ9fX0="));// statue:spawn/sheep/gray
        SHEEP_MAP.put(DyeColor.GREEN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTc1M2E4ZWMzMmJlOWM1NTBkMWM1NjBhY2I5NDFlZGQ5ZTNiNzNkZGJmMTU4NjkyM2ZiMzdiMjIwYjQ1NTNkZCJ9fX0="));// statue:spawn/sheep/green
        SHEEP_MAP.put(DyeColor.LIGHT_BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzhlYjBkMTc0Nzk4NzBiMzk3M2U4ZTAwMWI4MmRjZGUyMmVmYzlkMTBjOTA0MTJjNjczM2EwYjEzNjU2NGQxZiJ9fX0="));// statue:spawn/sheep/light_blue
        SHEEP_MAP.put(DyeColor.LIGHT_GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzRhNTliZTYyMGFlOGIzZWUwZGQwZmEyMmM4MGFmZmVkNGEwZjcyOTI5NWNiOGM0MWU3OGVlNzgzZjQ2MzNhZCJ9fX0="));// statue:spawn/sheep/light_gray
        SHEEP_MAP.put(DyeColor.LIME,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWNlNDA5MGUxYmNjZjk5MmIzNmRlZjc0YTZkN2QzOTcyYzE3ZGIxYjc1NTU0ZTJjNTA5MjcxNjgwYjhlNzk3NCJ9fX0="));// statue:spawn/sheep/lime
        SHEEP_MAP.put(DyeColor.MAGENTA,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmUyMjhiMDRlOWI5NzlhMTBiNzBiOGRiNmYzZmIxOTlkZWViNTgxNTk0YTVhYTRhN2ZlYmU5NDhkYjE3MjI4YiJ9fX0="));// statue:spawn/sheep/magenta
        SHEEP_MAP.put(DyeColor.ORANGE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDI3MTQ0MmQ4YTM3ZGI0OWYwMmE5NGMyOTM1MjY5NDk2MmI1ZDBiZDZiZWEwNWYxZDkzZmUxOWViNGU3MDYwZSJ9fX0="));// statue:spawn/sheep/orange
        SHEEP_MAP.put(DyeColor.PINK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmU3Y2YxYzU4ZGJiN2MzMjU1Yjk0YzYwNDNmYThmMGQ3NzZjMTM0ZjRkOThiODFjYTMxNDEwOTY1ZjQ3YTI1YSJ9fX0="));// statue:spawn/sheep/pink
        SHEEP_MAP.put(DyeColor.RED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTBjZTViNWNhOTE2NWFjNzdhOWMzZTNmNjRkZjBkMzE3MGQ1YWZjZjlkNWE1NTc1ZTNmMGMwZjIxZTQzYjgzIn19fQ=="));// statue:spawn/sheep/red
        SHEEP_MAP.put(DyeColor.WHITE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjkyZGYyMTZlY2QyNzYyNGFjNzcxYmFjZmJmZTAwNmUxZWQ4NGE3OWU5MjcwYmUwZjg4ZTljODc5MWQxZWNlNCJ9fX0="));// statue:spawn/sheep/white
        SHEEP_MAP.put(DyeColor.YELLOW,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTJhNTM1NGMyMzBlODYxYWFjNzI3MzRhNDU4MmQxMzE3MDI2NDU0YjgwN2FjMzUzZmMzYTBiZDBkOGM0MjJiYSJ9fX0="));// statue:spawn/sheep/yellow
        SHEEP_MAP.put(DyeColor.PURPLE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzQzY2JkYWUxZjIwYTc5MjgxZDNhNzFhZGYyNDJhMzVjOGNjNTg1NjJiNDE1ZjExMjBiY2E5ZDk0Yjc2ZjI1NCJ9fX0="));// statue:spawn/sheep/purple
    }

    public static final Property COLORLESS_SHULKER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGI4MDg5YWE3ZGM5MzQ4MWJmNDg2ODNmYzJiYTVhNjZiYzk2Zjk3ZTY2ZGY0OTdkYjgzMTFhOTg0NDAxNDg4In19fQ==");// statue:spawn/shulker/nocolor

    public static final Map<DyeColor,Property> SHULKER_MAP = new HashMap<>();

    static {
        SHULKER_MAP.put(DyeColor.RED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGMzMjlhNzg5YWFlNTJiMzg5MWU1NDE1MzEwYzcwNmI4NzAxZTMyNWExMmJmZDM3YmM3NjhhMmVlMjA3YzlkMSJ9fX0="));// statue:spawn/shulker/red
        SHULKER_MAP.put(DyeColor.ORANGE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWI5OTRjMTgyNDMxM2JkNTg4YThmNzdjMTRhMDJjYjE2ZjFlODM0YzcwYTQyMDlmZjE4ZGY2ODUyOTYzZGVhZCJ9fX0="));// statue:spawn/shulker/orange
        SHULKER_MAP.put(DyeColor.YELLOW,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTUzM2Q3OGI2OWFhNDFjOWVlMzc4NjMyNTIyNDQ5OWU1NGZiNjFmOTQ4YmJiMjU5OGUxYzhkYWUwOWY2MmJhNiJ9fX0="));// statue:spawn/shulker/yellow
        SHULKER_MAP.put(DyeColor.LIME,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDIyOTM2ODcwZDNkODgyMjc5ZTQ1YTU3MWFjYzFkMDI1NTkzZmE4MDU0ZDY0MDFjYWYyNzQ3OTIwMjIwYmIzNSJ9fX0="));// statue:spawn/shulker/lime
        SHULKER_MAP.put(DyeColor.GREEN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzM4YmZkNjQ4YjU0ZTFkMWEzYjE0ODljZWY0ZTBlOTZmMzU3NDg5ZmQ0NGJjNmNmOTExMzI2YTAxMmM1ZDRkYiJ9fX0="));// statue:spawn/shulker/green
        SHULKER_MAP.put(DyeColor.BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTJkZTg1MDFlODA2MThiN2Y3NzQxYWMyYTk3NTBmZWE3ODJhYTFhMTllNjg3M2E2ZmI4MmJlNzI2NjVjYWNhNSJ9fX0="));// statue:spawn/shulker/blue
        SHULKER_MAP.put(DyeColor.CYAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjA5MmQ3Y2M1NWY1MTlhZDI4ZTBkOTRiZTUxOTVmMjdjYmVmZWM4ZTcyNGNhNDVmMzMxMDZkMTI0ZTc4ZjExYSJ9fX0="));// statue:spawn/shulker/cyan
        SHULKER_MAP.put(DyeColor.LIGHT_BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmE1YTEwNTI4OTliMTMyYTA1NjE4NmM1YzQwZTYwYmI5MzYyYWRlYjBhYjQ0M2IzMWVhZTU1OGQwMzUxODA4MyJ9fX0="));// statue:spawn/shulker/lightblue
        SHULKER_MAP.put(DyeColor.PINK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWZlYWI2MzlkOTBlOTNiZjM0M2U0OTVkOWNjNjA4ZTkxZWUyZGUyOWVjYTMzZDc5OTNjMjBhYTBjOWM5M2NkMCJ9fX0="));// statue:spawn/shulker/pink
        SHULKER_MAP.put(DyeColor.MAGENTA,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2IzZDM4MWZiYzkyNDk1YzhmNDczOGE4YTA5NmVmOGYyN2Q2MDQ2NjU3NjRiYWY2Yzg1Y2M3MGMyMWIyYTY2MiJ9fX0="));// statue:spawn/shulker/magenta
        SHULKER_MAP.put(DyeColor.PURPLE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjhjZjhiZTI4NWM5NGE1MzA1N2U5YzhmZjMzOGFkN2YzYjIyZDM3ODczMmI2MTU1ZDM4MzYzN2YwM2M3NDA3NSJ9fX0="));// statue:spawn/shulker/purple
        SHULKER_MAP.put(DyeColor.BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmFhZDdhMGE3ZTMwZWMzZmM2OGYzYTRmOGM2ZGZmOTU3MjlmNmYyYzM0NTAzMzU0MWQ4Nzk4NTlhMGE2YjIwYSJ9fX0="));// statue:spawn/shulker/brown
        SHULKER_MAP.put(DyeColor.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWNiYjc4ZmY4MWJkZDY0NjczMzhjMzMwZmQ4MmQxYzAzMzRjMjczZGVmODYxOWRmMzhjMjRiNDg2NDMzNzBmNSJ9fX0="));// statue:spawn/shulker/black
        SHULKER_MAP.put(DyeColor.GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjg2ZjllMzM3OTZlNDE2NTIyYTE4N2Y3MGRmNTY1ZGY0NjExZjc5MjMwMGQ1ODZhODg4Zjc5MzBjZmU2Zjc4In19fQ=="));// statue:spawn/shulker/gray
        SHULKER_MAP.put(DyeColor.LIGHT_GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmM5ODk3MDk4ODU3MzM1ODRlMTlkYzk0OGIwYTExMzUzOWNjYmZmMzI4MjQ4M2RjODAwODJkMTk2YWIxNmMwIn19fQ=="));// statue:spawn/shulker/lightgray
        SHULKER_MAP.put(DyeColor.WHITE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjQwNjc5NTY5N2MxYWQ5ZGYxZmVmYzVhMTY2YjBjMDI0MzlmYjYyZDU2Yzc0OTMyZTE3NzA1YTFjOGNmZDJkMiJ9fX0="));// statue:spawn/shulker/white
    }


    public static final Property SILVERFISH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGE5MWRhYjgzOTFhZjVmZGE1NGFjZDJjMGIxOGZiZDgxOWI4NjVlMWE4ZjFkNjIzODEzZmE3NjFlOTI0NTQwIn19fQ==");// statue:spawn/silverfish
    public static final Property SKELETON_HORSE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDhjODZhYWFiYWQ5NTE1MGYwOTIwNDUzMmRmMjQzYmE2MTRlNjdiNTgyZGMwMzllNzI5NmJhNWY0ZjdlNzU5YyJ9fX0=");// statue:spawn/skeleton_horse
    public static final Property SLIME = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UwY2ZmZDRkMzIwNjA2YmNkZGFlNmU5OWRlNWMyNGU1NzQzOGM3OTFkN2QzZmNhMjc1MTRlNDU4MjI5N2VhOCJ9fX0=");// statue:spawn/slime
    public static final Property SNIFFER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODdhZDkyMGE2NmUzOGNjMzQyNmE1YmZmMDg0NjY3ZTg3NzIxMTY5MTVlMjk4MDk4NTY3YzEzOWYyMjJlMmM0MiJ9fX0=");// statue:spawn/sniffer

    public static final Property SNOW_GOLEM_PUMPKIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTdlOTgzMWRhZjY4MWY4YzRjNDc3NWNiNDY1M2MzNGJlMjg5OGY4N2VmZDNiNTk4ZDU1NTUxOGYyZmFjNiJ9fX0=");// statue:spawn/snowman/pumpkin
    public static final Property SNOW_GOLEM_NO_PUMPKIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWZkZmQxZjc1MzhjMDQwMjU4YmU3YTkxNDQ2ZGE4OWVkODQ1Y2M1ZWY3MjhlYjVlNjkwNTQzMzc4ZmNmNCJ9fX0=");// statue:spawn/snowman/nopumpkin

    public static final Property SPIDER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzY0MjhjOTBjNDQ3NGMzNWFhZWZkMzk5YWFmMzFkZGVhOGFmMTBhNmM4NGIyMDMwYTYwMDYwODFkOWEzOTg4MSJ9fX0=");// statue:spawn/spider
    public static final Property SQUID = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWRmZTgzMmE4NGViYTI3ODQ0NDkxN2FkNjFjZDFiZGUxNWRiYjM3NDIxMzE2MzZmNmEyOTcwODI5YzBiMDVjYiJ9fX0=");// statue:spawn/squid
    public static final Property STRAY = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjQ5M2ZiNDM1Yjk0ZTBmYzdjZmQxMDRjNzk2MmE5M2Q3ZWJjMjZkZjA2NGUxNTc4OTc3ZDRhZDI5ZGNkMmNmNCJ9fX0=");// statue:spawn/stray
    public static final Property STRIDER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMThhOWFkZjc4MGVjN2RkNDYyNWM5YzA3NzkwNTJlNmExNWE0NTE4NjY2MjM1MTFlNGM4MmU5NjU1NzE0YjNjMSJ9fX0=");// statue:spawn/strider
    public static final Property STRIDER_FREEZE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDdlNGViMGZiNDg5ZDZmMjUwYzYwN2QyOGQ2NzJmMTI3ZWJhZWRlOGUwMDdmYTZjZDM0ZTJiYmMwYzJmYzMzYSJ9fX0=");// statue:spawn/striderfreeze

    public static final Property TADPOLE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjIzZWJmMjZiN2E0NDFlMTBhODZmYjVjMmE1ZjNiNTE5MjU4YTVjNWRkZGQ2YTFhNzU1NDlmNTE3MzMyODE1YiJ9fX0=");// statue:spawn/tadpole

    public static final Map<Llama.Variant,Property> TRADER_LLAMA_MAP = new HashMap<>();

    static {
        TRADER_LLAMA_MAP.put(Llama.Variant.CREAMY, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTYzMDdmNDJmYzg4ZWJjMjExZTA0ZWEyYmI0ZDI0N2I3NDI4YjcxMWRmOWE0ZTBjNmQxYjkyMTU4OWU0NDNhMSJ9fX0="));// statue:spawn/llama/creamy_trader
        TRADER_LLAMA_MAP.put(Llama.Variant.WHITE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTVhZDZiNjljYzZiNDc2OWQzNTE2YTBjZTk4Yjk5YjJhNWQ0MDZmZWE0OTEyZGVjNTcwZWE0YTRmMmJjYzBmZiJ9fX0="));// statue:spawn/llama/white_trader
        TRADER_LLAMA_MAP.put(Llama.Variant.BROWN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWE0ZWVkODU2OTdjNzhmNDYyYzRlYjU2NTNiMDViNzY1NzZjMTE3OGY3MDRmM2M1Njc2ZjUwNWQ4ZjM5ODNiNCJ9fX0="));// statue:spawn/llama/brown_trader
        TRADER_LLAMA_MAP.put(Llama.Variant.GRAY, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjBmZGZhNjBjNjI0ZmI2NjdjODMxM2IyZmIxZGFiNDBlMGFkMmU2ZTQ2OWI1NjdiZjU5NmFkMjYzOTIzMTljNSJ9fX0="));// statue:spawn/llama/gray_trader
    }


    public static final Property TROPICAL_FISH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTc5ZTQ4ZDgxNGFhM2JjOTg0ZThhNmZkNGZiMTcwYmEwYmI0ODkzZjRiYmViZGU1ZmRmM2Y4Zjg3MWNiMjkyZiJ9fX0=");// statue:spawn/tropical_fish
    public static final Property TURTLE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMGE0MDUwZTdhYWNjNDUzOTIwMjY1OGZkYzMzOWRkMTgyZDdlMzIyZjlmYmNjNGQ1Zjk5YjU3MThhIn19fQ==");// statue:spawn/turtle
    public static final Property VEX = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODY5YTdjNmYwYTczNThjNTk0YzI5ZDNkNDJjZjdiNjk2MzhlZjNiNWIzZWMxZjlkMzgxNTBjOGIyYmZmNzgxMyJ9fX0=");// statue:spawn/vex

    public static final Map<ResourceKey<VillagerType>,Map<ResourceKey<VillagerProfession>,Property>> VILLAGER_MAP = new HashMap<>();

    static {
        Map<ResourceKey<VillagerProfession>,Property> desertMap = new HashMap<>();
        desertMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDBhM2U2Yzk2MWZiNGQ2ZWZjZjQ1NzY0NTVmY2QyN2JjNzg0MDEyNTZmZGYzOWIyNTQ4OGYzMTk4NGFmOTZiYSJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> jungleMap = new HashMap<>();
        jungleMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWRhZDZjYThlYWU1MDViYWVhOGE0ZjJlY2ZmZTcxOWYzMTU1YTIyZDI4ZjgyZDgyZDUyODQ0MGYxYTc3YWExNCJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> savannaMap = new HashMap<>();
        savannaMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGI2Y2Q5YTlmYjRiMTNmNDlkMjViODJhMTQwNDBjMDQ1ZmY1N2FhOGMyNzljY2UyMGEyNTAzYjgxODRkOWI5YyJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> snowMap = new HashMap<>();
        snowMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWRjYjIxMDkwY2Q3ZTk3MDY2YTFmMWRjYWU3NzhjZGEwMzJkZjhhZjk1Mzc2N2QyYTA0ZjRhNzhkY2ZjMjQ5NiJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> swampMap = new HashMap<>();
        swampMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWE3YWJiMTI3YjY5MzM4YTgxYjg3YTE3YjY2NDIxNGVlOWZlMDQzN2M4YjU3N2EwZTM2NzRiMWM2ZDBmY2E3NyJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> taigaMap = new HashMap<>();
        taigaMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmZjOWZiZTE0MjJkNWIwZWRiZTA2NTBlNTExYjFkOWMyMjkxNDYwNzUyYjA2NmM0ZjcwMWMwMjk3YTYyMDFlOCJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> plainsMap = new HashMap<>();
        plainsMap.put(VillagerProfession.ARMORER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjUyMmRiOTJmMTg4ZWJjNzcxM2NmMzViNGNiYWVkMWNmZTI2NDJhNTk4NmMzYmRlOTkzZjVjZmIzNzI3NjY0YyJ9fX0="));// statue:spawn/villager/plains/armorer

        plainsMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzY3NzRkMmRmNTE1ZWNlYWU5ZWVkMjkxYzFiNDBmOTRhZGY3MWRmMGFiODFjNzE5MTQwMmUxYTQ1YjNhMjA4NyJ9fX0="));
        desertMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGE2YjcxMzZkYjkwNmEyYWY1NGZkNDQ2MDk0ZjVkNGQwNzRjNDYyNTY2NWJjZTU3MDZhZDYyMDhiOGIzODNmOSJ9fX0="));
        jungleMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWE5ZTI0MjFjZGMwOWYyZWUyNzEwZTgwYmJlYTNmNjRmZjM1ZjcyOGNmZjhkZWZhOGQ4NzU0MGVmZTc5NjZkIn19fQ=="));
        savannaMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzY2NzE1MTE1ZGU3NjZjOTQ5ZTg3MDBiNzY1MGM4OTk0ZmQzZWViOTdiZDE4MzZjMmUxNmI1ZDhkNTU1MWI1ZCJ9fX0="));
        snowMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2JiNWJmYTlhYzU0MTJlN2QxMTZmOWQ0MjRlMGZkM2ZhNDBlZWRjMmMzZTdjOTA2YzA1NWJiNWY0YzVjNTg3YSJ9fX0="));
        swampMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTM5MzM3MDQ0NGVlOTE1NTk1NjMwY2Q5MDBkMDY1YzAzY2M1YzYxZjdhOTFlZGQ4ZmVjMjRmMjA0YjNlZWI0ZiJ9fX0="));
        taigaMap.put(VillagerProfession.BUTCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjJlZmI1ZGQ4YTUwZDM3OGIzNmRiMDg4MDBmNTEzNzUwMDA4YmY3MTI0NmZhZWE0YjYzYzAwZDhiNzg4MzQ2MSJ9fX0="));
        plainsMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTQyNDhkZDA2ODAzMDVhZDczYjIxNGU4YzZiMDAwOTRlMjdhNGRkZDgwMzQ2NzY5MjFmOTA1MTMwYjg1OGJkYiJ9fX0="));
        desertMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTZmMjVlYTFjMzlhM2Q3MzU3OWU1MzMwZTA0YzJiMTczYmEyZmQ1YzBjYTM0NTJiZTVmZjFhYWUwODNmNjMyOCJ9fX0="));
        jungleMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzA4ODBjNDM2N2M0MTYyYTFkYmJiODhjZDg0ZTUyOTA2YjE4NjEyZjExODViZjZlZmU4MjQ0ZmVlMjkzOTc5OCJ9fX0="));
        savannaMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjJmOTQ0MjIyZmY2OTNmZTA4OGJkNTQzYzhlZmRkMzI0NmVhYjZhMzQ5NzhhY2RlNzc0ZjdlMjk1ZGVlOWUxNiJ9fX0="));
        snowMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDE0Mzg5NWIwNGNjZTdiM2FkOTU2NjIwYmI0OGQxYWFhYTZiYmRjYzEwYmIzYThjNGFhMGE1NTkzOWYwNTBiZSJ9fX0="));
        swampMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmUwNDA5ODMzMjhkYTQyYjRlZGE5MzFiZGNlZmIzOWE4ODE2YjMyMDQ1ZGExZWQ5ZjMzNWU1MzhjMThmM2M0MSJ9fX0="));
        taigaMap.put(VillagerProfession.CARTOGRAPHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UxZmI1MmI3YWU4MmJiMDkxYzU0YzMzYjdmYTZiODBjOGEwMjUwMzcyYjlkMWNiZDZmNzk2NTIyZjY0NzlkIn19fQ=="));
        plainsMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTg4NTZlYWFmYWQ5NmQ3NmZhM2I1ZWRkMGUzYjVmNDVlZTQ5YTMwNjczMDZhZDk0ZGY5YWIzYmQ1YjJkMTQyZCJ9fX0="));
        desertMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDI0YmE3NjBhNjFkZDI1NmM1MmIzMjUxMjlmNDYwMTZhZTg5MjIzMmEwZGVhMTcxNWY5OTdmN2M0ZDYyMmJlZiJ9fX0="));
        jungleMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODZlN2E5MGJiNTM5MDhjMTljY2Y3OTVlNmVhNWMxOWQwOTdiMTlmMWYxMTFmYzJmMzBhNjFlNjg5ZGE4YTRmZCJ9fX0="));
        savannaMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDZjYzhmYTgzNzk2NjVmYmI4YzkyNGU0NTIzNWRhMWM5ODhjMWM1MjNhZjFiMjQ3OTc5NmQ0YTQ5YWYxYzVjOCJ9fX0="));
        snowMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2UzZDM2MzVjZTQxMWFiZjFlNGYzNzNkMTYxZDA3YjhjNDdlMzU5YjZjNTZmNzRiNDEzY2I0OTRhYzc0NmUyZCJ9fX0="));
        swampMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWE4ZTNlMjI0YTc2OGJiNTc3MWQ2ZTQ2NTNlNDhhNTRmZTZjZDA5NWZjMzk5ZDNlYzM5Yjk1YzI1NDRhZjA1NCJ9fX0="));
        taigaMap.put(VillagerProfession.CLERIC,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGJmYWQzYjBmYzhkMTlhN2RkYTY4MDg3Y2Y1YTVlNjg2NWNjOWZhZjJlNzllZGYxMGFmNGJmYTcwYTRkNGJkOSJ9fX0="));
        plainsMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTVhMGIwN2UzNmVhZmRlY2YwNTljOGNiMTM0YTdiZjBhMTY3ZjkwMDk2NmYxMDk5MjUyZDkwMzI3NjQ2MWNjZSJ9fX0="));
        desertMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzU1ZDYxYTI0MDllYjBiNDliM2U4OGIyODg4NDY3ZjIwYTNiMDYyMTJhMTBlN2I2ZWZiOWNlM2JjMWEwZTIwZiJ9fX0="));
        jungleMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODdmMzM4YmNkOWZhYzBjNjY2ZjJhOTI1Y2YwN2Q5YjBmNWZhOWY1ZmQ5NDQzZjU5NTFjZTU0ZWM1YjAxNzYxMCJ9fX0="));
        savannaMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzljOTRmYWE3YWM5YjA3NTJkYzdkYTczODZiNGQ4ZmMzNGUyOTE2ZGE1YjAxNzg5Mjc1YmJjYjdkZmNlN2ZjYiJ9fX0="));
        snowMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmQ5NWFkM2YzN2JiMzIzNzg1ZjhkNjgxNjc2M2U1YTczOWUyODE0ZDYxMWE3YWI0YWZmZjk3NmY5MTcyOWZhZiJ9fX0="));
        swampMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTJjZmM3ZWFkZTAxNmE5NjljMmIzYTg3ZTAxMGEwMmFjOTEwZGY2MGQzNzE0Zjc2MTg0YjJjMTdhNzAzMTAxZSJ9fX0="));
        taigaMap.put(VillagerProfession.FARMER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjA4YmRiNTNjNTVmZWYzMmEwNjU4ZTFjNzk2NjYxNGFmMGJmZjYwOTEyNDliOGZlM2I3N2EwMjc1ZGE4MmU0MyJ9fX0="));
        plainsMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWMxNWU1ZmI1NmZhMTZiMDc0N2IxYmNiMDUzMzVmNTVkMWZhMzE1NjFjMDgyYjVlMzY0M2RiNTU2NTQxMDg1MiJ9fX0="));
        desertMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzQxMTExMTFlNTMyZDY4ZjBlNGY5MTNhNGUzYWVkZDBjOWRmYjI4NDdhOGFhZjFmZmE1MmIzZGFiY2ZmODZlZCJ9fX0="));
        jungleMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDdhOWU4YjFhZmU1ZWU1ZGQ0OTg3MzRjYzIyMWMxN2I3MWYxZGUxYTZkYzhlYWIyZmM4OGMzMzJlZDI0NGM5NyJ9fX0="));
        savannaMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmFjYWNlZjVmMDRiZWQ0MmU4YTgwOGNjZWMzOTg4OWU2NjZmYjEyOTllOTlhOWUwOTA2MGY4Y2YyOWU2YmFmNiJ9fX0="));
        snowMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjFkNjQ0NzYxZjcwNmQzMWM5OWE1OTNjOGQ1ZjdjYmJkNDM3MmQ3M2ZiZWU4NDY0ZjQ4MmZhNmMxMzlkOTdkNCJ9fX0="));
        swampMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDIyMzY2NDg4NmQ5NjY0M2QzYWZkYzRhMmFjNzJlYmMyYmNkMjI5ZTUxNzUxOWUxNWMzZTdjMTU3MGFkNzQ1ZSJ9fX0="));
        taigaMap.put(VillagerProfession.FISHERMAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWM3ZjQ0YjUxMWY3MDYzMTg3ZDBmZTEyYzc0YTBjYjhjOTNmMzRkMGY1ODczMzhiMmE5YzIyZjNmYTJmMjEyIn19fQ=="));
        plainsMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTc1MzJlOTBjNTczYTM5NGM3ODAyYWE0MTU4MzA1ODAyYjU5ZTY3ZjJhMmI3ZTNmZDAzNjNhYTZlYTQyYjg0MSJ9fX0="));
        desertMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmQ0ZDEzYmFmNjVlZTE5N2RmYzZlYzI4NjU3ZDI1ZDg5ZjQ3MjY2MjIwNGUxM2NiZjc2MWY5NDEyYzg5MTMzNSJ9fX0="));
        jungleMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTllN2MwNTRhOGFiMmQ3ZjY0NDdkZTQzOGQzMzczMjM2MzJlOWMzZmNkYjMwZDM5YWMzMzZiNTIzZjg0ZTNlNiJ9fX0="));
        savannaMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFjMjIyZWZjNmFiNGJkMWM3MDM1MWRlMDA3ZTM3YmYzZDAyOGMxZDkzZjA4ZWZlYWVhOGEwN2VjYjYyODY3YiJ9fX0="));
        snowMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWUxMjYxNTgyMjBlOTQ2NTE3YjJjMjBlMTM4MDU5MjhkZjA2ZTE5YzExMDFiZGVhMmJjNWE0ZmM5NWY5YzAxMSJ9fX0="));
        swampMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTJlZDkzMWVlNmI3NzUzOWQyZmQ3ZDI3MTYxN2RiNmIxOTM2NWNiMGUzYzUyZWFjMDA1MjcyMzAxZDA3YWM3NCJ9fX0="));
        taigaMap.put(VillagerProfession.FLETCHER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTljNDVlZDIzOGUwYjBjNjY0ZGRlMDlkZTY0YmE5ZTYwMzhkZDIzMWRkNTg0NjZmYmRjZGNjOTExZTBmZmJkMiJ9fX0="));
        plainsMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTViZjQxYzJkYWFmYzU0YjU2MGEyZTZlM2I5NDc0ZmM5ZmJiMTFhNmM5OWZjZWY4MmY2ZTg2MzhhZDIyNzg5OCJ9fX0="));
        desertMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWU2MWVjYmI4NjQ4N2VkMTZmZWRiMjc1ZGI5MmM5YzUwNDNhODMwZjUyZDk3M2JhNDRiMjhhNzc0MjAwNmI0MyJ9fX0="));
        jungleMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjJhMzU0ZGI0YjBhNzMyZGQ4NDdkZmU0YWQwYTA3MjlhYmJjN2I4YzUwMGI5ZTYzODE5NTBjZTg1NmYxZGUzOSJ9fX0="));
        savannaMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjQ1Yzk5YzgwZDAzNDVjNGJlM2ZjM2EyZjBkMDVhM2UyM2E1YzRiZjdlOTkxNTY4ZWVlNjRhNjgwNmYwNDhjMCJ9fX0="));
        snowMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjBlNGFhNmY1NDU1ZTMyMTA1OWUyMDJhYmM5ZDllMjM2NzU2NjMwNzBlOTJhMDc5ZThjYjU0NGY3YmU0Yzc1NSJ9fX0="));
        swampMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTAwN2M0YTNlM2I4ZDMxYjk0YTk1MTczYmMyYWVhNGI3MThjMTUwZjAxNjZmMGM5NjRjYTllMDRiZTY2NGEyMiJ9fX0="));
        taigaMap.put(VillagerProfession.LEATHERWORKER,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzBjNmMzYTkxM2FmOTI5M2Q2MzcyYjBiZDRjMmRlMmNjNmQzYjZlNDczZTNmYTBmZmYwMzQ3NDFhNjEyODI5ZCJ9fX0="));
        plainsMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTY2YTUzZmM3MDdjZTFmZjg4YTU3NmVmNDAyMDBjZThkNDlmYWU0YWNhZDFlM2IzNzg5YzdkMWNjMWNjNTQxYSJ9fX0="));
        desertMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWJmZjU5MDFiOTdlZmVmOTIyNTU1MzI1ZTkxMGE2ZDM1Y2M0Njk2N2ZmOGE3YzJhMGU1NzUzYWYyM2RkY2ZmMiJ9fX0="));
        jungleMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2U1OTk1MTA2ZDA4MGYxMGIyMDUyZGUwOGUzNTVmMzRhMjIxMzkwNGQ5ZDMyZjZkYzJkMWIyN2JlYzc1M2I3NCJ9fX0="));
        savannaMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzFmNzE0MTMzY2U3OGQxMTgxYzRkNWQzZTUzNzExZWNlMTBjNGM5YTI4MjAxMTg4ZWUxYTZmMzVjYzBmYTNjYSJ9fX0="));
        snowMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTgwNmY5NzY3ZjA4N2UzZTRjMDlhZDAxMmJmZDA2M2QwMTNiYTRjMzE2OWZiYjBlZmQ3NTM4ZTI4ZDdkODNkIn19fQ=="));
        swampMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTc0NzM1OTZhMWNiNDBjZjFiM2VjNWY0NmYyZjlkNTkwZDVlNzhkMDUwNzY4MGE3YjliYzQzMDQ1ODdkYTBjOSJ9fX0="));
        taigaMap.put(VillagerProfession.LIBRARIAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzRmMDRlYjIwY2QwYjgyYWFlZjI1MjBhZWQ5ODY3YzNjY2EyNDdhNGNkOTc1YTEyZWE1MGRmMDNhNzE3NjI0MSJ9fX0="));
        plainsMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmMwMmMzZmZkNTcwNWFiNDg4YjMwNWQ1N2ZmMDE2OGUyNmRlNzBmZDNmNzM5ZTgzOTY2MWFiOTQ3ZGZmMzdiMSJ9fX0="));
        desertMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjI0MjBmNGUyMWRlYTc3YWFkMDAxZThjYmIzMDk5MDg3M2I4NTQ1YjIxZTBhYTdjYjIzOTNiMjNkZGZiMDlkMCJ9fX0="));
        jungleMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTkxYzRhZTlkYjg1Mjk1MTU2ZWNjYTRmN2Q4MWQwZGQyNDU5MmEyOGY2MGVjOTY5YjZhYzljMjY3ODlkZWQ0ZiJ9fX0="));
        savannaMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzJkMTFjMzE1YjgyNDk4MDEwZTE5YzRjMTAwNTQ2NDRkY2NkZmY2MjlmZmU2YzNhMDFiYTZhOWE5ZjBjODg1YSJ9fX0="));
        snowMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmUwN2U3MTkxMTQ5NDU4NDNkNWNlOWIxYzQ1Y2NlODgyM2MwZjczMzAwNjU1MjQ4NWE2MTFiMTI2YWNlMTQ4NiJ9fX0="));
        swampMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmU1MjNlNjZjZGIwMDc4ZThkNDJhM2U3NGJhM2Y4N2U5ODdjMzI2M2E0MDYzZDZkMmFhMmRhOGE5ZGRkNWJmNCJ9fX0="));
        taigaMap.put(VillagerProfession.MASON,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjIxZWM2MTJmOGY3ODk4NGEwOGY4MjkwYmQzZjFjMTg5MmI0Zjc4MjdiNTI0ZGJhYjdlYWFjYzlkZDllMjJiMiJ9fX0="));
        plainsMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzVlNzk5ZGJmYWY5ODI4N2RmYmFmY2U5NzA2MTJjOGYwNzUxNjg5NzdhYWNjMzA5ODlkMzRhNGE1ZmNkZjQyOSJ9fX0="));
        desertMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTk4YTI4YWE1ODhjNDRmZjRjOTM0NDZhN2MyOWQ4M2VmYWMxZTVmYzhlOTBkMWQ2YzM4NmM0MTA1ZGNhOGY3NyJ9fX0="));
        jungleMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTk4ODc5NWFlNTU2ODI5MTVjZTJjNzBmYmZiZTI0ZTQxNGU4ODJjNTBkNTJmMjI4MWQwNzA0ODhhYzE4MTE1In19fQ=="));
        savannaMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGQ5ZWU1ZDhiNThmZGRkMjdiYzY3OWMwNTQ4ZjU1YmFhODQ1ZjlmMWRmNWU4OGM3YzViZGE2ZWI5ZGYyYjM5OSJ9fX0="));
        snowMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2NjMDIzNzJmNjI5MmExMzFhYTAzNWNlZjhlNTI0NzVlZmE5NjYzNTJlMDVjMmRiYTM3NGYxMzA5ZTU2OWRiYiJ9fX0="));
        swampMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjhjMGRkMDc5N2ZkMWVlOWYxODQ5ZDRhYzFlYmI4NzFhZjdmZTYxMGM5Y2E2MTY2MGNlMTEyYmU4NDJmNmI0MSJ9fX0="));
        taigaMap.put(VillagerProfession.NITWIT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjc2NmIzNDY1NTBlZjJjZjJmNjZiYzU4ZGU5MzAyZjZkNWY5OWZkOGEzMjljNjI3MTM3ODk4OGIxYjkyMTA5NiJ9fX0="));
        plainsMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWUwZTk1OTFlMTFhYWVmNGMyYzUxZDlhYzY5NTE0ZTM0MDQ4NWRlZmNjMmMxMmMzOGNkMTIzODZjMmVjNmI3OCJ9fX0="));
        desertMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzg3Y2I1MzJmODViMzNiM2IxNDEwMjBhYTA1MWMzNWRjOGU5Y2MwYWUxM2VhMjU4ZjFkZmU1ZTA0NDVmM2JjYyJ9fX0="));
        jungleMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDRiMDYyYTlmODM5OWRjY2I2MjUxYTc0ZTYxODY0NzM0MmEzYzAyNDBjYTU2ZjM0NjE0ZDUyZjYwYTNmZWNlYyJ9fX0="));
        savannaMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTIyNTY4MzU0ZjUzNWIwOTQwMzVjZWU4NjhhNGY3OTg1Nzg4YmQ1NzU1YjgwYzBkYzhkZmM0NDM5NjlmYWVhNyJ9fX0="));
        snowMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjBjNjQxZTNkMzc2NGVkMWMxZjE5MDdjNDMzNGUyYjEzMDNlMjE1MmIxM2QxZWIwYzYwNTc2M2Y5N2ZiMjU4YSJ9fX0="));
        swampMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTFkZjFmZDBmOTkzN2M2MzFjNmVjMjZlNGI0ZWM2MWRkNmJhMWRmYjJiYTA3OGY0NjM3OWQ5OTNlZTg4ZDczNSJ9fX0="));
        taigaMap.put(VillagerProfession.NONE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzdkMjE0N2FjNDdhMWM5NTg4NTU3ZjkyZjgzMTA5MjYyYTkzZWNmMzIxNzBhYThiNjIwNTZlMTYyOWY3OTBhMiJ9fX0="));
        plainsMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTllMDRhNzUyNTk2ZjkzOWY1ODE5MzA0MTQ1NjFiMTc1NDU0ZDQ1YTA1MDY1MDFlN2QyNDg4Mjk1YTVkNWRlIn19fQ=="));
        desertMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2UzNmMzNjZhZWIzMDM4NWNmZjE1MWE4Y2Y5MGJhYzVhODk3OWE1NWJjMmE4MDg4NzVlMjMzZDBmODFiMjRhOSJ9fX0="));
        jungleMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTM4YmMzODFmNzRjZTU4ZTg2ZDlkNDE3ZDUxMjVmYjcyZTc1OGM1OGQ5M2YzNGNhZmM4NmQxZmM1MTQ0N2Q1MyJ9fX0="));
        savannaMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDMxYzBmNDYwM2I1MWViNmQ4ODkyZjhlYzBiNTIwOTc5MDQxZDY3MWI4ZDM3OGM4YjI2ZDA5N2I4ZjdlMTMyNyJ9fX0="));
        snowMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDE2NDRhNTUyZGQwNmY3OTc0MTNjMDAyZDQxZGE1MjkwNGE3YmNmZDc0NGM1ZDJjMWZlMzQ4ZDlmNjZjYmJlYiJ9fX0="));
        swampMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjljZjE4YjA0NDdmZjFkZmNmYmE5ZTRjNGFjN2Y2ZTI2YTk4NjM1MmRkMTg3OGM2YTFlMDBkMGY1ZGQ2MjExZCJ9fX0="));
        taigaMap.put(VillagerProfession.SHEPHERD,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDU3NzFiNzM4MzQ5ZDFkZTBlMDFlODk0YWU0MDE2ODZmNTk4Y2ExOWEyMDg4YjA5NTE0OWZkZTliNzZhNDM3NyJ9fX0="));
        plainsMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2RmYTA3ZmQxMjQ0ZWI4OTQ1ZjRlZGVkZDAwNDI2NzUwYjc3ZWY1ZGZiYWYwM2VkNzc1NjMzNDU5ZWNlNDE1YSJ9fX0="));
        desertMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjlkOTA0ZmRhZTY4ZmIxMjBlOWFlMGYzNTM3NDYwZjJhN2MxZGU5MTU5YWIzZjJiNDRjODQ0MDQ4ZmViYWJlYiJ9fX0="));
        jungleMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTZlYzYxMDk3ZTExYmZlNmYxMGFhYTEyZTVjMGE1NGM4MjliZGJkOWQ5ZDdhMzJmYzYyN2U2YjVhOTMxZTc3In19fQ=="));
        savannaMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2Q1ODZmNTViZTQyOWRiNjg5YzA3MGM0N2FhOWIxMjg0Y2Q1MWRhNDkzNzY4NTU5ZDcxMzJkZjhjODkxNmFlZCJ9fX0="));
        snowMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmU3ZGIzYTVjYjVkZDY4MTFmYTg3ZTJkMTEzYWE2MDU3YzY2OTA3OGRkNjJmZjI4YjM3N2YxNjgyNzdkOTVjZSJ9fX0="));
        swampMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWQwNzRiMjZiMDljNjdmZWVmZWE0ZTAyNDVmNjMzMDZlNDVjYjkzNWU5OGRiZmFhMzAyMGViNDBjNzA2OTcxOSJ9fX0="));
        taigaMap.put(VillagerProfession.TOOLSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWE4NTEyNTg0OTEzNDFjMDAxNDlhOWM5MmRlMWFjZGU2NjViMTMxYzhhNzRjOWZmZTBjYjFlM2E1YWQ5NzQ5In19fQ=="));
        plainsMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWU0MDliOTU4YmM0ZmUwNDVlOTVkMzI1ZTZlOTdhNTMzMTM3ZTMzZmVjNzA0MmFjMDI3YjMwYmI2OTNhOWQ0MiJ9fX0="));
        desertMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWJiYTY5ZjZlZTNlMTI4YmMyZmVlYzc4YzI0N2IyYTJmMDBjM2FlYTExZDg5MDZjNzI4ZGU5MmM2MGE1NDJlZCJ9fX0="));
        jungleMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjVmYWZhMmJlNTViZDE1YWVhNmUyOTI1ZjVkMjRmODA2OGUwZjRhMjYxNmYzYjkyYjM4MGQ5NDkxMmYwZWM1ZiJ9fX0="));
        savannaMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzFiZWFhMDk5YzgyMzMzMmU3NzgwYTMyMTEwZjViMGJmYzI1NDZlNTNmZGU4ZTIwNjgxNzMyNTg5NDAxOGYzIn19fQ=="));
        snowMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjg0NGUzZmZjYzE3ZDRhYjBkMGVlYmI2YmZkYjk2MDNlMmY3YTA5NWQ3MDAwMjhjOWRiMjc1YWUxYTk1ZTdmMiJ9fX0="));
        swampMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDYyNWM2NGJlZGVkMTg3NWI4Y2Q5ZmRmODEwZjE2NDMwZTc0MTk3MzcxNTcyMDI0YjczMDdmMjY2Mzc1NzNmNiJ9fX0="));
        taigaMap.put(VillagerProfession.WEAPONSMITH,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGUwMmZlYmI0YzUyZGIxZmI5ZTFlNWM4NTJhNGU3MmQ4ZGZlNmM0YzA1NWE0NjQ5YWJmM2QzNTdkMjMzZmMxYiJ9fX0="));
        VILLAGER_MAP.put(VillagerType.SNOW,snowMap);
        VILLAGER_MAP.put(VillagerType.TAIGA,taigaMap);
        VILLAGER_MAP.put(VillagerType.SAVANNA,savannaMap);
        VILLAGER_MAP.put(VillagerType.PLAINS,plainsMap);
        VILLAGER_MAP.put(VillagerType.JUNGLE,jungleMap);
        VILLAGER_MAP.put(VillagerType.DESERT,desertMap);
        VILLAGER_MAP.put(VillagerType.SWAMP,swampMap);
    }


    public static final Property VINDICATOR = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTA0YjEwMzUwMWE0NWNiYmZmOWRhMzY4ZWY5ZTFkYjU1OTE2MTU1YTQ0Y2E4ODEyZjg3MWRmZDYxZGI1YWRlIn19fQ==");// statue:spawn/vindicator
    public static final Property WANDERING_TRADER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWYxMzc5YTgyMjkwZDdhYmUxZWZhYWJiYzcwNzEwZmYyZWMwMmRkMzRhZGUzODZiYzAwYzkzMGM0NjFjZjkzMiJ9fX0=");// statue:spawn/wandering_trader
    public static final Property WARDEN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzZmNzQzNjFmYjAwNDkwYTBhOThlZWI4MTQ1NDRlY2RkNzc1Y2I1NTYzM2RiYjExNGU2MGQyNzAwNGNiMTAyMCJ9fX0=");// statue:spawn/warden
    public static final Property WITCH = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDIwOGVlZWRmNDVkZTZhNDYyMzMxN2RmNzQyN2E5YjVmYWYxM2EyMzIzMDhlM2M5M2VkYWYzMGJjNTAwODBkNSJ9fX0=");// statue:spawn/witch

    public static final Property WITHER = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2RmNzRlMzIzZWQ0MTQzNjk2NWY1YzU3ZGRmMjgxNWQ1MzMyZmU5OTllNjhmYmI5ZDZjZjVjOGJkNDEzOWYifX19");// statue:spawn/wither
    public static final Property WITHER_BLUE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2U0ZjQ5NTM1YTI3NmFhY2M0ZGM4NDEzM2JmZTgxYmU1ZjJhNDc5OWE0YzA0ZDlhNGRkYjcyZDgxOWVjMmIyYiJ9fX0=");// statue:spawn/witherblue
    public static final Property WITHER_INV = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTY0ZTFjM2UzMTVjOGQ4ZmZmYzM3OTg1YjY2ODFjNWJkMTZhNmY5N2ZmZDA3MTk5ZThhMDVlZmJlZjEwMzc5MyJ9fX0=");// statue:spawn/witherinv
    public static final Property WITHER_BLUE_INV = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGRhZmIyM2VmYzU3ZjI1MTg3OGU1MzI4ZDExY2IwZWVmODdiNzljODdiMjU0YTdlYzcyMjk2ZjkzNjNlZjdjIn19fQ==");// statue:spawn/witherblueinv

    public static final Map<ResourceKey<WolfVariant>,Property> WOLF_MAP = new HashMap<>();
    public static final Map<ResourceKey<WolfVariant>,Property> ANGRY_WOLF_MAP = new HashMap<>();

    static {
        WOLF_MAP.put(WolfVariants.PALE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGYwYjIyMTc4NmYxOTNjMDZkZDE5YTc4NzVhOTAzNjM1MTEzZjg0NTIzOTI3YmI2OTc2NDIzN2ZlMjA3MDNkZSJ9fX0="));// statue:spawn/wolf/pale
        ANGRY_WOLF_MAP.put(WolfVariants.PALE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWFhODQ2MTFjOGM4OTU4MzM2ZjY0ZDU4ZGMyMDljN2FiOTU4ZGRkOTlkMmY1ODc2ZGFkNzI2M2Y3MGVjZWIyNyJ9fX0="));// statue:spawn/wolf/pale_angry
        WOLF_MAP.put(WolfVariants.WOODS,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWY3MmJiODk5ODY5Yjc2ZTFhMmIwZDUxMzczNmI4ZDZiZGM1MTM4ZjM3NGE4NTc3ZTFjNWM3NmI3MmZkNDIxOCJ9fX0="));// statue:spawn/wolf/woods
        ANGRY_WOLF_MAP.put(WolfVariants.WOODS,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjZmNzcyNWYxZTkwZjE5ZmIyOTUzNjQ0NWM5YjhiZjc1MjNjNWU1YTc1OTQ1MGMyNzBmNjk0OGIxMGI0ZTI4ZiJ9fX0="));// statue:spawn/wolf/woods_angry
        WOLF_MAP.put(WolfVariants.ASHEN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTdkZGM1MWZhZWJkYThhOGU5MTAxYTkwMGUxYWVmMzM3ODE5YThkMGUzZTkxNTY2MGY2ZjM3ZGY5YTM5OGE0OSJ9fX0="));// statue:spawn/wolf/ashen
        ANGRY_WOLF_MAP.put(WolfVariants.ASHEN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjFiYTQ5ODUzYTA0YzZmZGIwMTJiN2E3OWEwZjczODNjZDgyMTg0ZDY3MTE3OTE1MmIwZmU5OTI4MDdjMjY0MSJ9fX0="));// statue:spawn/wolf/ashen_angry
        WOLF_MAP.put(WolfVariants.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjA0NWYyZDQ3YmE1YzQ0YzA2MmRlZjcyNWQ0YTRmOTZlNTc0M2Y4MDJkMWZiNGRjZTliNDI3ZGU5NDc1MjBiMyJ9fX0="));// statue:spawn/wolf/black
        ANGRY_WOLF_MAP.put(WolfVariants.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjg2YjAxMTkyMmYyMGRmMmJiMzAyNzMzNmM0ZDgyN2Q0NjY3NjFkY2VmNTBiN2U3NzMwZmE1Nzc0OWM1NWI2NCJ9fX0="));// statue:spawn/wolf/black_angry
        WOLF_MAP.put(WolfVariants.CHESTNUT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWY3MTg5N2E2MTgyYjEwMTY2MGFiMjQzOGU0NTBmNTdjZGFkMmIwOGMyMWI0MDU2NzQ5NTU2MTg1YTRlZjg0ZiJ9fX0="));// statue:spawn/wolf/chestnut
        ANGRY_WOLF_MAP.put(WolfVariants.CHESTNUT,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzVkYzU5OWJmNzJjMTFlNzA5MTlmMzc0OGIxY2RkYjg1ZTBkZDJhZDA5OWMyY2U1YTVlMmY0NzY3NjBkOTBlMCJ9fX0="));// statue:spawn/wolf/chestnut_angry
        WOLF_MAP.put(WolfVariants.RUSTY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjcwZWVjZWE3OGZjYzg3ZjgwZTgxMjU3MzM0MjNjOTZhODhiYjYwNDA4YzcwMjVkZDU0OTk4ZDYyOWJlZTUxNCJ9fX0="));// statue:spawn/wolf/rusty
        ANGRY_WOLF_MAP.put(WolfVariants.RUSTY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjA2NmNlZmRhODAzNTQzYjczNmU5NmEzMjY2M2EwODc1NTdmMTI4OWVhMWVkNjBhNTE3NTQxM2NhNjBjODRiYSJ9fX0="));// statue:spawn/wolf/rusty_angry
        WOLF_MAP.put(WolfVariants.SPOTTED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjQzZTM0YzMwNjNkMWE1MzAxNmI2MmRhYTViYjE1YjcyMjllOWMwYjc3MjVlYTRlODk1Y2JhYmM1ZmE3ODQwMCJ9fX0="));// statue:spawn/wolf/spotted
        ANGRY_WOLF_MAP.put(WolfVariants.SPOTTED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2E0OWFiN2Q3ODk2ZDE3ZjlkNzU0ZmRlYWM4NWFlYWQ0YTVmNjQ5Y2ZmYTllZjNmOTEwMzU2N2UwMjQ5NWY3YSJ9fX0="));// statue:spawn/wolf/spotted_angry
        WOLF_MAP.put(WolfVariants.STRIPED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGNjZDBlMGRmZjkyYzA3OWY4NTlhYzVlOTAzNjkyMWI1MjBiNjhiYmQ4MmE4ZTY1ZWZjMzNkZjQ2NmUyZDk2YiJ9fX0="));// statue:spawn/wolf/striped
        ANGRY_WOLF_MAP.put(WolfVariants.STRIPED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTYyNjU0MTFlMmE2NTdmZjIzMDQ4Y2JlNDhhZjViNmJhNWU5ZDExY2Q2MjA5N2JmOGY2N2ZlNGNhYzlkZDQ5OSJ9fX0="));// statue:spawn/wolf/striped_angry
        WOLF_MAP.put(WolfVariants.SNOWY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGM4YWNmNDU1ZjY0ODMyYjZjOWRlYmIwM2EyYzI2MTZkNDI2ZmVhOTllY2E5MTA5OWI2MWZhZThiNmRiODg2OSJ9fX0="));// statue:spawn/wolf/snowy
        ANGRY_WOLF_MAP.put(WolfVariants.SNOWY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWMyOTg2ZjcxYzQ0Zjc3MGQxZmJiYjRjNWIzZWMyOWJlNzdlYTcyYWFhYzZiOTVlYzZkNmQ1MjBiZTZjOTM4YSJ9fX0="));// statue:spawn/wolf/snowy_angry
    }

    public static final Map<DyeColor,Property> WOLF_COLLAR_MAP = new HashMap<>();

    static {
        WOLF_COLLAR_MAP.put(DyeColor.WHITE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTBiNjgyYTdmOWEzMDM1NjhhODc3NDNiOTlhMmI4ODRmZDAzNGU5ZWI4ZGNiODAzZWQwNTM2MTIzNTMxN2M0MiJ9fX0="));// statue:spawn/wolf/collar_white
        WOLF_COLLAR_MAP.put(DyeColor.ORANGE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjM0NTNkOTcwODg0ZWZkMDgzZDc1MWQ4ODNjMTgwMGJmZGVmY2I0OWJmZDEzYzM1NTZlNjYzZTk1ZmEwZTdjZCJ9fX0="));// statue:spawn/wolf/collar_orange
        WOLF_COLLAR_MAP.put(DyeColor.MAGENTA,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWMyYWQ0OGUzODRmMDZkZDU5ZTY0NWMzMjBjNzBjYzIzYTE5ZGZhYjc4YmIwOWE5ODI3Y2YzOGFhZTgwNzc2ZiJ9fX0="));// statue:spawn/wolf/collar_magenta
        WOLF_COLLAR_MAP.put(DyeColor.LIGHT_BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjUzNTU0ODljYzU4MzgyMjFiOTRmM2UxOWRjMjYyOTJiZGNjMDFlM2RkNzBhOGIyMmM4MjhmMjI1ZTE5ODE0MCJ9fX0="));// statue:spawn/wolf/collar_light_blue
        WOLF_COLLAR_MAP.put(DyeColor.YELLOW,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGRkZDcxYzMxOWJlZTI5ZDRlZjdmMDE2YjRjNWMzNWRhZDI0MjM5MmY0ZDg4NTNlOTJiZDVjNmM5MDI1ZTBiOSJ9fX0="));// statue:spawn/wolf/collar_yellow
        WOLF_COLLAR_MAP.put(DyeColor.LIME,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNkMDRjYjUzOGM0Y2M1MGM0ODllYWViMWQyMjFjZWVjZDkxYzk1MzI4MjM5ZDNjZmY3YjJhZDM5ZTQ2Zjc4NiJ9fX0="));// statue:spawn/wolf/collar_lime
        WOLF_COLLAR_MAP.put(DyeColor.PINK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTdjMzM3ZWJiZjk4ZDU3YzFhNzUxOGNiNjlkYWQ2YjI3OTJjMGM1ZjI5YWJhMzdjYzVmYTRiZDlkNWRlMmMwMyJ9fX0="));// statue:spawn/wolf/collar_pink
        WOLF_COLLAR_MAP.put(DyeColor.GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2E2OTNlNTk2N2MwZTc4NWE3ZGU4MTNkMWI2MmM0YTc1YTBjMGE1OGMzYzNlNGVhN2Q0OTlkZjE3YmEwZmQ4NyJ9fX0="));// statue:spawn/wolf/collar_gray
        WOLF_COLLAR_MAP.put(DyeColor.LIGHT_GRAY,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDI0M2RiYTk3MjQxNjU5N2M2YTg5MDBhYjViZmNhMDVjYzE1Nzg2NDMxNmJlYmM2M2RmN2Q2OTU4NDI5N2ExYiJ9fX0="));// statue:spawn/wolf/collar_light_gray
        WOLF_COLLAR_MAP.put(DyeColor.CYAN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzRjZDYzNmU5MzlkODY4MGM1YWRlYTFjOTA0OTA4ZjEwMWQ4Nzk5YTA3YjdmOTgxYWY2ZGM0OWE1MTc3YzExIn19fQ=="));// statue:spawn/wolf/collar_cyan
        WOLF_COLLAR_MAP.put(DyeColor.PURPLE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDBhZjdkOThjYmU0ZTIyODc1MzUxOWYwNTBhODkzNmUwYmM3NmQyZDVhNTBmYjBmZDQ3ZWU1MDc1YzQ5YTRlYiJ9fX0="));// statue:spawn/wolf/collar_purple
        WOLF_COLLAR_MAP.put(DyeColor.BLUE,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjQ1MWM4NjhjODJmMGU3OGRlZjgyZmJmOTg4YzVjZjdjZWRmYTQ4MDM4Y2IxMTVmYmE5OGEwMTc4YTM1MDA0ZSJ9fX0="));// statue:spawn/wolf/collar_blue
        WOLF_COLLAR_MAP.put(DyeColor.BROWN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGMyMTJlNDQ4Yjk1YzI2NmMwYTFkZDRmMjA2NGYwM2MwNDYwNmFlYzFhZGJkY2ZmOTJhNGNiNDI3YTdiYTRlIn19fQ=="));// statue:spawn/wolf/collar_brown
        WOLF_COLLAR_MAP.put(DyeColor.GREEN,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM2NGUwY2M5M2MxZTE0NjAxMjY3MmJkMDMzMWRjNmE0NDRmNDEzYjEwYTg5MDlhODYzZmRmOWU3YTM0OWE4NyJ9fX0="));// statue:spawn/wolf/collar_green
        WOLF_COLLAR_MAP.put(DyeColor.RED,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTcwNjExZTA3MzRjYWFhOWQ2YjkxNWQ1MTVmNGFhNWFhODgwMzJlOTAyZGFiNGQ2YTIzMWYwNWQ0ZmNlYWRlNyJ9fX0="));// statue:spawn/wolf/collar_red
        WOLF_COLLAR_MAP.put(DyeColor.BLACK,new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGY1ZWVhNzZhMGRlMzJmMzk5NDQ0ODgzYjM2OTNhNzI5NTAyODBmNGQxNzE0ZjU1ZWNkYThkZGY1YmY5MjBjNSJ9fX0="));// statue:spawn/wolf/collar_black
    }

    public static final Property ZOGLIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2M4YzdjNWQwNTU2Y2Q2NjI5NzE2ZTM5MTg4YjIxZTdjMDQ3NzQ3OWYyNDI1ODdiZjE5ZTBiYzc2YjMyMjU1MSJ9fX0=");// statue:spawn/zoglin
    public static final Property ZOMBIE_HORSE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjQ2OTM4ZDRmOTliOGEyMTMzOWU4N2U0M2E0NjFmZDg3NDVlNzY2YjQyNTNhMzU3MTkxYTdkZGI0NjMzNDRiMiJ9fX0=");// statue:spawn/zombie_horse

    public static final Map<ResourceKey<VillagerType>,Map<ResourceKey<VillagerProfession>,Property>> ZOMBIE_VILLAGER_MAP = new HashMap<>();

    static {
        Map<ResourceKey<VillagerProfession>,Property> plainsMap = new HashMap<>();
        plainsMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTg4N2U5YzczODUxZmM0ZjVhOTYzNjE5MjhjZTBmZjQ3YWFkMjdjNzYyYTY4MDVhZjgzNzJlNzBlOGRiNGQ4YSJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> desertMap = new HashMap<>();
        desertMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjViODA5NDNhMTYzMzljOGI3ZTM2NzIxMmM5NjZjNjczNTM5ZmY4OWQyZDFiZTAwN2FkOGJmMTJmZTgzMzUxZiJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> jungleMap = new HashMap<>();
        jungleMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTBmNWJlYzBmNTBjZjM3MDc1OWNjYWQwNmNlMzViOGE0NmYwNDk0MmRiNmFmYWUxMGZmMDRmMGZkNjc3YTlhMCJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> savannaMap = new HashMap<>();
        savannaMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWU4Y2I5ODJiM2Q2NjRhZGVmNDI5YjljYzViZmM0NzNlZTcwNWVjNGY0YjczODVjNmM0MTYxMDU0NTgyMWE1NCJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> snowMap = new HashMap<>();
        snowMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzRmNzY3NDQ4MmZlODRiYzk1MWMzNjFlNTA1NDg1ZGZiMjRkNzNkYzE1MTgzN2ExYTVhMmU3OTU2OWE4YmIxNiJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> swampMap = new HashMap<>();
        swampMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWFjMDNhNmY3ODIwY2VhMjlhODI4YmM0ZmE5YThkZjM2NWNjNWM3MDg3OWQ0YmZmMzJkMzY2YWNhZTc1ZmMxZCJ9fX0="));
        Map<ResourceKey<VillagerProfession>,Property> taigaMap = new HashMap<>();
        taigaMap.put(VillagerProfession.ARMORER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmFiODBmNGQ4OTQ5YWE4OTYwMzBiZTg5NzExZmRmZmQxODk3Nzg5YzMzMzUyYmY4MDJlOTcxYmM4NWI5ZWUwIn19fQ=="));
        plainsMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjkxZjczZjA3YmZkMzg1NzI0NmU4MTRjNjkxZDVkZmZkZGI1OGNmNTVhYTYzYzBhYmM3M2FkZGM1YWFlNmUzOCJ9fX0="));
        desertMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmQ5YmYwYjU0YzhmMzk4YjIxYmE2YWE4NDkwYTQzMDg2OTY2OWU3ZjdlMmI1NDdlZWJiZWVmNmU1ZTViZTE5ZiJ9fX0="));
        jungleMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzJkNzkwZGNkMTMzZDI4ZDk1NGQ2MjIzMjNjZjQ3MzE1MWI1ODc3OTM2MTJmZWViNTA5NDljNTIwZGZlOTc1NyJ9fX0="));
        savannaMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGIwZTk4M2RhMjEwNzE2YzgwMDMyNjUzNDU4ZjBiMTJhYjM3YjczNWEzZWRhNDMyOTI5YmVmOWU3NzE5NmIwNiJ9fX0="));
        snowMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2Q2YmY5YzdiZWQ1NDQ3YjhiNGMyNmQ4MzMwMzU3OTBkZDZmMTNiMTA0NDM3MjgxMDAwYzBmM2IxMDQ1ZjIxZCJ9fX0="));
        swampMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzQ3N2Q0NzdiYjczZDMzOWRhNTAyY2FkNmJhMzg4OTA0ZTM1NTNlZjI4NWQyOTk0ZGZkODg0Mjc2ZDA1MjY5ZiJ9fX0="));
        taigaMap.put(VillagerProfession.BUTCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmU3OTAwZTI0ZmFjNWVhYzQxOWYwMTdiNjY4NTMwY2Y1OTZjN2Q4NWFmODIxZmJkMjFlYmRiY2QyYWIyMGMzNSJ9fX0="));
        plainsMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmFkN2EwZjIwN2RkZTM0YjEzZmE1YTM0ODJiMGJjN2Q4ODAxZjdjYmUyZjI5NmJkNjVhZjIxZjBlZTJkYzc4MyJ9fX0="));
        desertMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2E3NjE1YTdhNWFlNDVkNmYwNThhMTdhZDY5M2ZjNDljNzdjZjQyOTJmMDAyZTM4MzYwNGJiMmRhMGJmODRlNiJ9fX0="));
        jungleMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjhiMzFlODRiYjA0NGEyYjBmZDEwOTc0ZWQ5MTI2ZTE2ZGNlNTdjZGY2NzViN2QxZjA1MjUwNzczMDA0MGI1MiJ9fX0="));
        savannaMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDM0NTRmNmQ2NDY2MDNmYzcxMDU3OGM5NWI2NzcwMzAyYWNlM2E5NmJlMTQ4M2VhODBmNjE0Mzk2Yzg3YjIxMiJ9fX0="));
        snowMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjY3MjkxZjFmY2U4ZmY4ZjBmZDFhMzJjYzAxODE4ZDYxNjNiODFmYWYzZDJmNzFhZTRkYWM0MjRjNWRmYjk2YSJ9fX0="));
        swampMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmY5MTBlODgxYWU5NjdjM2U5YWVjYzU1YzMyZmY1YTEyMGZiM2JjZDU2ZmNkNjhiNWQxOGNhMDgzYzdlZTFmMCJ9fX0="));
        taigaMap.put(VillagerProfession.CARTOGRAPHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjJhMDY0YzNlOGU2YjIxOWQ3OTcxYTI0ZTcwNDQ4MTlkMTE2YTg0NmU4MzNiOTZhZTU3YmFlODUwNWRhZTViYSJ9fX0="));
        plainsMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTg0MmE1M2YyMzUxOGNhNjViOTRjYWI1MDg5MDIxYmE2NGU1MzkzYWQ4ZGUwZmE2MDViNmZkZDk3ZTFjZTc2YyJ9fX0="));
        desertMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjdlYTRkZmVlYzIzYTU4YWMwYjllYTUzNWI1ZDllZTNmYjU0OTg1OTk3MWI4NzA3N2ViZDZhODUxMWE5MjQyYyJ9fX0="));
        jungleMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTdhNjgwYWVlMmE4N2ExYzBiMjBmYWI5ZjM1YTIyMjczODM0MjQ0Y2M3NmQ5MDljMTcwMzFlYmUwYjBjNWI2NCJ9fX0="));
        savannaMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjQzMWNiNTE0OTYyMTkyZWQyNWIyM2FhZmM2NTkxMjU3ZjkxYmQxMDA0MjlhMDgxMzM4MDY0OGVjMjM3MGNjNiJ9fX0="));
        snowMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmMwNzMyYzgxMTE0Y2UwMWE3YmVmMGUwMTc5Y2Q2YmNmMGYyNTA1NjRiMzk0Nzk2ZDQ0OGQ1ZjMzNzk3MjhmYSJ9fX0="));
        swampMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTZhNTc3MDViNDI1YzI1MGM1MDZkOTVlZmQ0ZDdiZTEyZGE0N2ZjMzgxODM2YTNkMmVlZDhjNmU0NDk4YWNiNiJ9fX0="));
        taigaMap.put(VillagerProfession.CLERIC, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjk1YjcyOTQ3ZDIxZjRjOTJmNjQ4MmFmZWU1OGRhOTRlMzNhZmNkNDljN2Q0NjAyMTExNDlkZjRlMjVmNjhiNiJ9fX0="));
        plainsMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDU1OTYyNjViOTA1ZjQ1NmQ4OWE1MWZiZTM2M2YwZmI4NzdkMTNmZDY3OGNhM2E0MmM0YjFjZTBmMDE4NmNmYSJ9fX0="));
        desertMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWE4M2JhYmU2NmZkOWI0Nzk2YWQ3ODE5ODZiZDI3OTI0NTE1NzE3NTA4OTgyZGZhMzY3ODdlNDZmZWQ2YWMwNiJ9fX0="));
        jungleMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDFjYjQ4YmI2MmI2YTAxNTMyMTI5MGE0NDU5YzZlOGNiMzYxZTY0NDNhN2ViZjMyMmIwMzk1MmFiYTU4ZTY2YyJ9fX0="));
        savannaMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjM0OWRiYmYwZWEzM2RlM2I0NjdmYWJlZjJhMGYwMjg4NDRjOThmODBlYWIxMTkyMjgxOWRlYjdiOTYzMTg0ZiJ9fX0="));
        snowMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzZkMDgyYTlkNmQ3ZjY4ZWZjMTNiNTBhYTBiMDcxMTdmMDNkMDU5ZjRmZDYxMDUxNzljZWVkYzk5Y2FjNDhkYSJ9fX0="));
        swampMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWU2MGMyNzE5YThkOGJlYjhlMDYwZjFlNzhkMGQ3MjU3Y2M3NDJhYzk1MjYxMjU2OThkNWVlNjZiMDJiMDRmZiJ9fX0="));
        taigaMap.put(VillagerProfession.FARMER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjIzNDUyMTU0NzVhZDcyYjkzMDhlYTJiNjg2NmVmNDMxM2FkMWVmYzdkMjVjMmNjODFkMTY5OGMwNTY0N2I4In19fQ=="));
        plainsMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGExNjM3N2NmNDI1NWQ0ZGU3MGNjNDAwNDNlMTU2N2VmZGNhZDdlZmE4OTdkOTc1NzdjMTg0M2VmMmZjYjRhNSJ9fX0="));
        desertMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjQ0NGE3OWVjNDdhZTQ1NzAyNmFmMzY0ZTBiY2FkOWQ0NTRhNTJjZGE4NjQ4YWE0ODU4MzgzMjY2OGY4OTdmMCJ9fX0="));
        jungleMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTFmODljYzc1YjI1NTEwNzc5Njc1MTEzZDg5MTNlNmNkODQ0NGEyOTAzNzdjZmJlYjA4ZTBhYTg5OWJlZjE0NSJ9fX0="));
        savannaMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTZmMzMyZDQzNDM1ZGMwYjI3NDQ3ZTZjMjllMTc1ZDUwYjE5ODVmZmEyYjFiNGVmYTMwNjJiNDI4ZTE4YzRmYSJ9fX0="));
        snowMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjc4OTRkMjBiOTBlNjQwY2ZiMjI5ZTdmNjY2YTM4NWJjNWRlZmIxNGFmM2YyNTdhNjdhNjZiOWNiMjczNDQyZSJ9fX0="));
        swampMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDAxYWYwMjM3ZDExZmM0YTgzOWE5ZTdjMDk2MmI5ZGZkMzYzMDVlZjJjZGIyOTk4MjdkMGY4MjIxMjAyOWM5MSJ9fX0="));
        taigaMap.put(VillagerProfession.FISHERMAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGFjZWVlZmVmZTBiNzg3MTVjM2RlZWI0Yjc3YmFkOTM4MjNkMzE4ZGNlYzY0N2ZkMDJmMmJjNmNmN2JiZTcyMSJ9fX0="));
        plainsMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGY2YzRiOGNiYzFhYjkwZGE2MmUxMmJiMTljOGM0NmQzNzg5MzFhMmY2NjkxNGUzZmI2OTk5YWE4NzNkMGU1ZSJ9fX0="));
        desertMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2M5NmI5NDhiZWI5NDI2ZjIyN2ZiMmUyODVkMzY0ZDM3YjM2OTVlZjA0ZTE4YWFiMGQxNjMwMjRjZGM1MTcyMCJ9fX0="));
        jungleMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTQ0MDVmMTRlOGNiMDhiNDc0MGUwNDBiOGIwYjZmMDI1ZTU2MzY5OTJlNDFjMWI4Y2JmODFiNGFlODgxNmY2YyJ9fX0="));
        savannaMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGZjNDU2ZTM5NGQ1Y2YwMGMzZjUzYWVhMWEyNTg1MDg3OTgxN2IyODY4ZTI4YmU0MmYyMjA4ODRjOGNlOTNhMSJ9fX0="));
        snowMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzY4NDE1Y2NkN2YwYTM3YTZjZGE1YTE0YWY3NWNjNzIyZTNmNzY2NzlmZGZkYjM3M2IzYjkxM2EzZDYxMjQ2MSJ9fX0="));
        swampMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGJiYjdiNzFmYzE2MjM4MDRhY2U3NjlmZjQ2ZDFmYzJhODFmNDEzZDEwNWIzOWI0ZTQ0NDdmOTRkNzU2NGYxMiJ9fX0="));
        taigaMap.put(VillagerProfession.FLETCHER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNDYzZmIyMzNiZDNlZWVjZjViODllMzg0MmZjY2EwYmZjNDMxZjVmZTgxNjJmM2M4OTczZGVkZTEwYzYyZWU3YSJ9fX0="));
        plainsMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDFmZTMwMGZkZTQwMDg4NWUwODhiMzY5Nzk1OGQ5ZGI4NjE2MTgyODkzMDdhNTYzMTY4OTM3MmY5OWNlZmI4NiJ9fX0="));
        desertMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOGViMmVkOTdjODZhZDAwZTI3NTJmNWU2NmRiNjRiNWIyZjBjNmM4ZGE1MzQ0Yjg2MDg3NDdmNzI0YzRjN2E0ZSJ9fX0="));
        jungleMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTU0ZGExM2E1NjAwNTI0N2IwZDhiNzhlYTVkMTRmYTI0OGQ5NmU1N2MwYmY0MzMzNTljYTAyYmM5YjVjN2E5MiJ9fX0="));
        savannaMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzIxNjg5ZTM5M2YxODgzNDhmZmU1YmM4ZDE5OTY4NjEwZTRjYjcxMWNjODU1N2E5MTY4ZDRkZjgyYmNiZDk0YyJ9fX0="));
        snowMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmI3YmY3MWQ1Yzg0MjdmNzEzMGYyNTM0Njg3N2VhNDk3MGFlNDBiNWI0MTg5YWI4YTYyZWI0ZmFhYTQ2YTU1YiJ9fX0="));
        swampMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDYzZjRjMjViZTQ0MDE0MTk4YjEyM2I3NmQ2Y2ZhMTA5ZGZiYWNiOWY3YWIxYzcwYzYwOGM2NmE2ZGZkN2QzMiJ9fX0="));
        taigaMap.put(VillagerProfession.LEATHERWORKER, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjNjNjk4YTYwZTdiOTNiNWQ1NjFhZDg5ZjQ4OTlmYjExOTYwNjRkNjk0NWQ3OTZkN2M3MzRjYThkYmNmMmQyMiJ9fX0="));
        plainsMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjczYWYwM2M1ODZmYTgyZjhhYWM3MmVkMjkxMmZlNjM5NWVlYWEwN2VhYTUwYmQ0ZjJiOTg0MGI0NDQ4MzBmMiJ9fX0="));
        desertMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTllMWNmOTI1YjczYmQ1ZTE0YTk5N2I4NWU0ZGI2ZmM3NmE2MTljMGRiN2JiNjM2ZTM0YTVhY2UyODViZDBhZSJ9fX0="));
        jungleMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzA2NTNmZDgzYjU3MzM2MzU2ZmEzNDgxZDEzMWFkMDUxMmViZWM1YjZkNTI4ZDE2NmM1ZDM5MGQzNGYzNzBiMSJ9fX0="));
        savannaMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEzYjllZjkxNDMwYjUwNmM0ODNhOWEzOWVkMjQyMDA4NDQ3Y2UxMDJkZjc2NTZjNjJlNmRkZTg0MzNmNzI2MSJ9fX0="));
        snowMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODU4NTk3NWY5ZDA3YmYzMjY1NDY3MDg5MDU0ZmY2Mzc0ZDU3OWIxNmFhYzQxMTE0MTdhMWU5MWY2YzA2YWYwZiJ9fX0="));
        swampMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzJmZDE0NjcwMTJkMDY4YmJmZDc4MjVhODg2MTFjYzM0MWYwOGZjMWExYmRmYzY4NTgxN2I4ZGU0Y2RhOTc2ZCJ9fX0="));
        taigaMap.put(VillagerProfession.LIBRARIAN, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTEwZDc4MTA1NDVhYzIyNjVhZTkyOGJjMjlhYmJlOWRmNjgyMTAwOTVhNmEyNzUwZTAzODliNzViOWQwMTAwZCJ9fX0="));
        plainsMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQ2ZDRmNTE5OGIxMjkyODg3NDM2ZjJjNmYzYWI1NTgzMzEzZTQxZTE2NDdhZjBmMmYzNDEyMTk2YzczOTVmNSJ9fX0="));
        desertMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTBmMTBhOTQ1ZDUyMTViYmJkODBiZDA3YjliZTFmMDQ1M2FhOGU4YmE1NjQwMzU2NDc0MzM0MGVkNzAyM2E5ZSJ9fX0="));
        jungleMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzRkOGNkYTBlMjY4YmIxOTgyZjk2NWQ3ZDVmZjJiNTkwNmQ2YzIzOTg4ZjQ5NDMyNDE4NDNjODIxZjdhZGYwNSJ9fX0="));
        savannaMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjU3YTJlMzRjMGE5ZjI2MTc1NGFjMzkzOWQ5NGZlMGI2OTIzM2QzOWJkOTgwNzNhYzAwYmUwYTYyMTBhZGQ0NSJ9fX0="));
        snowMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2Y4NWMyNWVkYWRjYzMwYmZkZWMxYmI5NTM2MmMxMGRmNDA3NGU5YTZkZjg5OGU5ZGQwYmYxYzM2MDhhYTZlMCJ9fX0="));
        swampMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODhkMzRmY2M1MTM0ODliY2IxYmFmYzM4YzJjMDM2YjhmZjdiZjJjYTFiNGEyYmI0NWQ4YmJlODI4NjhkMmJjNSJ9fX0="));
        taigaMap.put(VillagerProfession.MASON, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzFhMTNmNzYxMzRjMTUxMjc2YTgyOTIxMDEyZDFmMGI0OWI5NTEwZmNjN2FmN2VjYTliODE0NDJkYWU0NGQ1YSJ9fX0="));
        plainsMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWI5NDBlNzlmOTEzYWE1ZTFlZmY4ZmE5NTA1NWM5ODM0OWNiYjk0MzAzYTRkYjYwYTc5Yzg4NmExN2FhYmU1MiJ9fX0="));
        desertMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODViMWYxN2ZlMDQxNWYyYzBjMGQzNzYzOGQzYjkyMTUzNjZkZTYzNjIwMDQzNTZjNGM1ZGZjOTJlYjA4YmNlMSJ9fX0="));
        jungleMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjBiMjZjYTIyYzc2M2QzNTJmMzBiYmMzZWVlODc0NzcxMjU3NzNjZTE2ZTY2NGYxZmIwZjljOTZjOWE4ZGI4MCJ9fX0="));
        savannaMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTEzMjg3ZjE1ZTIxZDgwMmZhNGFlOGJhMDdmYTdkM2RiMGEzZDgwYTUxZjUyMzAzNGQ1NzVmZWFiYzU2NGQ1In19fQ=="));
        snowMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjBlYTQ4OWE4ZWQyOTkxZjk3ZGE0NzYwYjkzNzlkMDA5MjVlN2M3OTFmZjRkZjRmNThiM2VlNmM3YzlmMGU5YiJ9fX0="));
        swampMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2YwYzIxYjBkOGRjN2FjMTU4NWU4MWExZWU2OGJmY2M5MjkyYTkwZWEzODU4ODU4NmY3M2E2ZDZhZTIzYmQ1NiJ9fX0="));
        taigaMap.put(VillagerProfession.NITWIT, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjJjNGQ2ZmQ2MTc3YzU0OGMwNzhkZmY1MjRhNzA3OWI4YzgxOWQwNDA5NGQ4NTZlYzQ4MDg3ZTEwNzJmMzhhYiJ9fX0="));
        plainsMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzM1MmY1ZDVhZTM4ZjE3ZGYxOTE3ZmU1ZmQ5N2RhOTFmNGMzYjY2YTFkZDBhNGI1MTEyNzMwMmI0ZWY3NmYzMyJ9fX0="));
        desertMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODVhYmRlN2JhOTllNWNmZGFhZWFjNTE0YzZhYTFkNGI0YWVhMGQxZTNjNTY5MWQ1NjA4MjhkNjYxZjQzM2RkMiJ9fX0="));
        jungleMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjQ5YTQ2Mjc1ZGVjMGMyNDdkZjk4NmRmYjRiMzUxZDI4OWYwMjQyYjVmY2Q2MjBkYWFlMTEzNzI1NzIwYzdjOSJ9fX0="));
        savannaMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWIyNGVjMzk5ODI1MGY5NTA4MzYxMDM5MTgyMjY2Njg3MTAzYjg5NGVjOGI5NDg4M2ZlYWNkM2MzNTFkYjUwNiJ9fX0="));
        snowMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWYxMmI3YjUzMDAxZWY4NTE3MTlmZGY4YzA4OGRlMDNiMTFkNGFlNDNmNmZmNTNhYzVhMjY3ZDI0ZGYxZGM2MCJ9fX0="));
        swampMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjJjY2EyZDlmMGFlZjQyY2MzMDg2NDE1ZTE0MTk1NjBmMzQzMzRiMTY3YmViZmVmZWNjNDM0OTJjYjE0MTc4OSJ9fX0="));
        taigaMap.put(VillagerProfession.NONE, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjc5ODYyMTI0ZmNmOTVhZWNlNzA4NjI0ZDQwYTRmZTQ2NTgzNTExMTNlNDM2NTI0ZWI1ZjIwZjhmZTVlNjZiNiJ9fX0="));
        plainsMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjMwOGNjYTNkNjk3YTY0ZjYyYjhlMTY5NTE4MmRhZDdjMGUzMGYyM2RkZjgyZjE2ZTFmZWEzZjIxZDZlNzkzMiJ9fX0="));
        desertMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjE1ZDM2NjdkMWNiNWE5MjAyMmYwOWQyMDA4ZmZhODQ4ODU3YzU4NjdiZGUxOTU1MmViMTQ3ZjA3ZDZjMjMxYyJ9fX0="));
        jungleMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjY1OWNmZGQxMmY3ODUzMWIyYTI5YzIyYTA5YmNlMDQ0OTE2N2JmMDNjZjYyZThlYmI5MTkxNGQ3Yjg1NzU2NiJ9fX0="));
        savannaMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWQ0ZmI4NDNjNGRlMWI3YmY5NzExMTQyNTk5OWJhYjgxODFlMGFmYmE1MmViYzNkMWIzMjA3ZjgxOWEzMjRiZiJ9fX0="));
        snowMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODY1MzQwOTI4M2YwYmY0MGZjNDFlN2NiM2UwMzQ5ZTg5MzZhMzJmNTRkYjA0YjhlMjcyZjZjYjQzZjIxNWY5In19fQ=="));
        swampMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGE1MmNhNTBhN2M3MDRlYWQ2ZjQyOGMwMmRlZjRlNzAwMDUwNmJmYTIzNjA0MTQ0YjgyM2M4NzI5MDA2ZjQ4NSJ9fX0="));
        taigaMap.put(VillagerProfession.SHEPHERD, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTJmOWI0NzVhMGU3NTAwNTYxNGExOTZkNTRiZTdkNjVhNzA2YzZjNjA1ZWI5M2EzODg2NGU1MTE2YzgxYWY5NCJ9fX0="));
        plainsMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTI5NWI0NjJmNmQxYTBkMGZiOTg0ZjcwMTBlZDc0MGUzMjgyZWM2ZmM1OWRjN2VlOTdiOGMxYmRhYTY4MGEyYyJ9fX0="));
        desertMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMThmNjIwNWFlMzMwYzYzODc0ZTk0ZWI5ZmY1OTI3M2ZhYzEzNWQyZThkMGRlNjIwZTgzYzEyMjFmZTU0YjEwMSJ9fX0="));
        jungleMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTdmMTFjMjg0YTAyODUyYmNlM2YxZDMwYTU2ZGIyZDc0NmM5YzQ4NDY5MzNmNTg0ZTYzOWQ0MTAzMDE3ZmZkNSJ9fX0="));
        savannaMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjFmMTFkYTQ0OTU5ZGJlNmZiMzFhNmViMzgxNzEyNDgyNmQyZmJkMGUxMzk5NjVkNWFkMzZjOTA3YzhkZGExYyJ9fX0="));
        snowMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjVkOGU3ZjZkMjVmZmIzY2U3MDM4YTRhMDVjZjQ2YzgzMmFmOTExYjQwZDA1NjMwYzc3MDZhMjQzNDU2OWE5NCJ9fX0="));
        swampMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTY3YWVmYjdmYWZiYzcwZjhhYjZkOGIwNTdmZWJhZDg3YWE2MzVmNDllNzhiOTY0NWY5ZmM5MjAyNjg2MzkzZCJ9fX0="));
        taigaMap.put(VillagerProfession.TOOLSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWIwYTFhYjZkMGU5ODgwNTlkMTk5Y2FjNjEyNjhlNmQ5YjBmMzQwOTE0YmM0MzY0ZjUzZDA3OGM2MTI5NTIxYyJ9fX0="));
        plainsMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGY1N2NlODUxNmQ1YzhlYjhkYjg1Mjg4MTU1ODliYjRmODg2Y2YzMDMyOGQyZGYxMzQ5MzJmYjIxMWJlZTNlNyJ9fX0="));
        desertMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzBiY2ZjYWVjYWNlOTIwYTEwYmNhN2Y5YmJjZmJmZWFiNmIxNTI5MjQzNjI3NmNiY2ExNjJiZWQ1YTIzN2I3NiJ9fX0="));
        jungleMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjk0YTk3ZjBkZWQzNWQxMDllYWJhMGIyNjU1NTYxMTE1MjVjOTdhOGEyNDI1NTMzODM3ZGYyMDc0OGYwZGY1OCJ9fX0="));
        savannaMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWQ4MjViYzQxZTQ2NDFjMzQyYjVjYTFiMzQ3YTk3MTEzMmIxZGJhM2NhMWMyMWJhZTI3MzI3NjA1YmIwZTdmYSJ9fX0="));
        snowMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzk4OWVlN2YwZWUxNmFjY2NkYzhlM2EwZmU4MWI3ZjUzMmY4ZjY5ODQ0ZjE5M2RjNmUxYWNmYTAyZDJlZmMyNyJ9fX0="));
        swampMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTk3M2YyN2QyYmJkNjhjYjg0OGU4Y2UxNjI1ZTRkNDg0NzQzYTMyNTVjZjI3YTFhYjFmNmNjOTExOGYzODkwNSJ9fX0="));
        taigaMap.put(VillagerProfession.WEAPONSMITH, new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2YxMmQ2ZTczNzBiMTNkYWVjMjcwNTBlNzBjMjMyNjJkZWY3YzBiM2E2MDYwYjNkOTRlZTQ3ODQ0MmE1NjY5NCJ9fX0="));
        ZOMBIE_VILLAGER_MAP.put(VillagerType.SNOW,snowMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.TAIGA,taigaMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.PLAINS,plainsMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.SAVANNA,savannaMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.JUNGLE,jungleMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.DESERT,desertMap);
        ZOMBIE_VILLAGER_MAP.put(VillagerType.SWAMP,swampMap);
    }

    public static final Property ZOMBIFIED_PIGLIN = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2VhYmFlY2M1ZmFlNWE4YTQ5Yzg4NjNmZjQ4MzFhYWEyODQxOThmMWEyMzk4ODkwYzc2NWUwYThkZTE4ZGE4YyJ9fX0=");// statue:spawn/zombified_piglin
    public static final Property BOGGED = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTNiOTAwM2JhMmQwNTU2MmM3NTExOWI4YTYyMTg1YzY3MTMwZTkyODJmN2FjYmFjNGJjMjgyNGMyMWViOTVkOSJ9fX0=");// statue:spawn/bogged
    public static final Property BREEZE = new Property("textures", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTI3NTcyOGFmN2U2YTI5Yzg4MTI1YjY3NWEzOWQ4OGFlOTkxOWJiNjFmZGMyMDAzMzdmZWQ2YWIwYzQ5ZDY1YyJ9fX0=");// statue:spawn/breeze


    public static InteractionResult spawnCustom(Player player, Level level, ItemStack stack, ArmorStand armorStand, Collection<Property> properties) {

        Property next = properties.iterator().next();

        Map<Property, EntityType<? extends Mob>> map = buildMap();
        Map<Property, EntityProcessor> functionMap = buildFunctionMap();
        EntityType<? extends Mob> type = map.get(next);
        if (type != null) {
            EntityProcessor processor = functionMap.getOrDefault(next, EntityProcessor.NOP);
            spawnStatueMob(player, level, stack, armorStand, type, processor);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    public static <T extends Mob> void spawnStatueMob(Player player, Level level, ItemStack stack, ArmorStand armorStand, EntityType<T> type) {
        spawnStatueMob(player, level, stack, armorStand, type, EntityProcessor.NOP);
    }

    static Map<Property, EntityProcessor> buildFunctionMap() {
        Map<Property, EntityProcessor> functionMap = new HashMap<>();

        functionMap.put(armadilloScared, entity -> {
            if (entity instanceof Armadillo armadillo) {
                armadillo.switchToState(Armadillo.ArmadilloState.SCARED);
            }
            return entity;
        });

        functionMap.put(axolotlBlue,axolotl(Axolotl.Variant.BLUE));
        functionMap.put(axolotlCyan,axolotl(Axolotl.Variant.CYAN));
        functionMap.put(axolotlGold,axolotl(Axolotl.Variant.GOLD));
        functionMap.put(axolotlLucy,axolotl(Axolotl.Variant.LUCY));
        functionMap.put(axolotlWild,axolotl(Axolotl.Variant.WILD));


        for (Map.Entry<ResourceKey<CatVariant>,Property> entry : CAT_MAP.entrySet()) {
            functionMap.put(entry.getValue(),e -> {
                if (e instanceof Cat cat) {
                    RegistryAccess registryAccess = e.registryAccess();
                    Holder<CatVariant> catVariantHolder = registryAccess.lookup(Registries.CAT_VARIANT)
                                    .get().get(entry.getKey()).orElseThrow();
                    cat.setVariant(catVariantHolder);
                }
                return e;
            });
        }

        functionMap.put(CHARGED_CREEPER,e -> {
            if (e instanceof Creeper creeper) {
                creeper.getEntityData().set(Creeper.DATA_IS_POWERED,true);
            }
            return e;
        });

        functionMap.put(SNOW_FOX,e -> {
           if (e instanceof Fox fox) {
               fox.setVariant(Fox.Variant.SNOW);
           }
            return e;
        });

        for (Map.Entry<ResourceKey<FrogVariant>,Property> entry : FROG_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Frog frog) {
                    RegistryAccess registryAccess = e.registryAccess();
                    Holder<FrogVariant> holder = registryAccess.lookup(Registries.FROG_VARIANT)
                            .get().get(entry.getKey()).orElseThrow();
                    frog.setVariant(holder);
                }
                return e;
            });
        }


        functionMap.put(GOAT_BOTH,createGoatStatue(true,true,false));
        functionMap.put(GOAT_LEFT,createGoatStatue(true,false,false));
        functionMap.put(GOAT_RIGHT,createGoatStatue(false,true,false));
        functionMap.put(GOAT_NONE,createGoatStatue(false,false,false));

        functionMap.put(SCREAMING_GOAT_BOTH,createGoatStatue(true,true,true));
        functionMap.put(SCREAMING_GOAT_LEFT,createGoatStatue(true,false,true));
        functionMap.put(SCREAMING_GOAT_RIGHT,createGoatStatue(false,true,true));
        functionMap.put(SCREAMING_GOAT_NONE,createGoatStatue(false,false,true));

        for (Map.Entry<Variant, Property> entry : HORSE_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Horse horse) {
                    horse.setVariant(entry.getKey());
                }
                return e;
            });
        }

        functionMap.put(JEB_SHEEP,e -> {
            if (e instanceof Sheep sheep) {
                sheep.setCustomName(Component.literal("jeb_"));
            }
            return e;
        });

        for (Map.Entry<Llama.Variant, Property> entry : LLAMA_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Llama horse) {
                    horse.setVariant(entry.getKey());
                }
                return e;
            });
        }

        functionMap.put(BROWN_MOOSHROOM,e -> {
            if (e instanceof MushroomCow mushroomCow) {
                mushroomCow.setVariant(MushroomCow.Variant.BROWN);
            }
            return e;
        });

        for (Map.Entry<Panda.Gene, Property> entry : PANDA_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Panda panda) {
                    panda.setMainGene(entry.getKey());
                }
                return e;
            });
        }

        for (Map.Entry<Parrot.Variant, Property> entry : PARROT_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Parrot parrot) {
                    parrot.setVariant(entry.getKey());
                }
                return e;
            });
        }

        for (Map.Entry<Rabbit.Variant, Property> entry : RABBIT_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Rabbit rabbit) {
                    rabbit.setVariant(entry.getKey());
                }
                return e;
            });
        }

        for (Map.Entry<DyeColor, Property> entry : SHEEP_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Sheep sheep) {
                    sheep.setColor(entry.getKey());
                }
                return e;
            });
        }

        for (Map.Entry<DyeColor, Property> entry : SHULKER_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Shulker shulker) {
                    shulker.setVariant(Optional.of(entry.getKey()));
                }
                return e;
            });
        }

        functionMap.put(SNOW_GOLEM_PUMPKIN,e ->{
           if (e instanceof SnowGolem snowGolem) {
               snowGolem.setPumpkin(true);
           }
            return e;
        });

        functionMap.put(SNOW_GOLEM_NO_PUMPKIN,e ->{
            if (e instanceof SnowGolem snowGolem) {
                snowGolem.setPumpkin(false);
            }
            return e;
        });

        functionMap.put(STRIDER_FREEZE,e -> {
           if (e instanceof Strider strider) {
               strider.setSuffocating(true);
           }
            return e;
        });

        for (Map.Entry<Llama.Variant, Property> entry : TRADER_LLAMA_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Llama horse) {
                    horse.setVariant(entry.getKey());
                }
                return e;
            });
        }

        for (var entry : VILLAGER_MAP.entrySet()) {
            ResourceKey<VillagerType> type = entry.getKey();
            var subMap = entry.getValue();
            for (Map.Entry<ResourceKey<VillagerProfession>,Property> entry1 : subMap.entrySet()) {
                functionMap.put(entry1.getValue(),e -> {
                    if (e instanceof Villager villager) {
                        RegistryAccess access = e.registryAccess();
                        Holder<VillagerType> typeHolder = access.lookup(Registries.VILLAGER_TYPE).get().getOrThrow(type);
                        Holder<VillagerProfession> professionHolder = access.lookup(Registries.VILLAGER_PROFESSION).get().getOrThrow(entry1.getKey());
                        villager.setVillagerData(new VillagerData(typeHolder,professionHolder,1));
                    }
                    return e;
                });
            }
        }

        functionMap.put(WITHER,e -> {
           if (e instanceof WitherBoss witherBoss) {
               witherBoss.setInvulnerableTicks(0);
           }
            return e;
        });


        functionMap.put(WITHER_BLUE,e -> {
            if (e instanceof WitherBoss witherBoss) {
                witherBoss.setInvulnerableTicks(10);
            }
            return e;
        });

        functionMap.put(WITHER_INV,e -> {
            if (e instanceof WitherBoss witherBoss) {
                witherBoss.setInvulnerableTicks(0);
                witherBoss.setHealth(10);
            }
            return e;
        });


        functionMap.put(WITHER_BLUE_INV,e -> {
            if (e instanceof WitherBoss witherBoss) {
                witherBoss.setInvulnerableTicks(10);
                witherBoss.setHealth(10);
            }
            return e;
        });

        for (Map.Entry<ResourceKey<WolfVariant>,Property> entry : WOLF_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Wolf wolf) {
                    RegistryAccess registryAccess = e.registryAccess();
                    Holder<WolfVariant> holder = registryAccess.lookup(Registries.WOLF_VARIANT)
                            .get().get(entry.getKey()).orElseThrow();
                    wolf.setVariant(holder);
                }
                return e;
            });
        }

        for (Map.Entry<ResourceKey<WolfVariant>,Property> entry : ANGRY_WOLF_MAP.entrySet()) {
            functionMap.put(entry.getValue(), e -> {
                if (e instanceof Wolf wolf) {
                    RegistryAccess registryAccess = e.registryAccess();
                    Holder<WolfVariant> holder = registryAccess.lookup(Registries.WOLF_VARIANT)
                            .get().get(entry.getKey()).orElseThrow();
                    wolf.setVariant(holder);
                    wolf.setTimeToRemainAngry(Integer.MAX_VALUE);
                }
                return e;
            });
        }

        for (Map.Entry<DyeColor,Property> entry : WOLF_COLLAR_MAP.entrySet()) {
            functionMap.put(entry.getValue(),e ->{
               if (e instanceof Wolf wolf) {
                   wolf.setCollarColor(entry.getKey());
               }
                return e;
            });
        }

        for (var entry : ZOMBIE_VILLAGER_MAP.entrySet()) {
            ResourceKey<VillagerType> type = entry.getKey();
            var subMap = entry.getValue();
            for (Map.Entry<ResourceKey<VillagerProfession>,Property> entry1 : subMap.entrySet()) {
                functionMap.put(entry1.getValue(),e -> {
                    if (e instanceof Villager villager) {
                        RegistryAccess access = e.registryAccess();
                        Holder<VillagerType> typeHolder = access.getOrThrow(Registries.VILLAGER_TYPE).value().getOrThrow(type);
                        Holder<VillagerProfession> professionHolder = access.getOrThrow(Registries.VILLAGER_PROFESSION).value().getOrThrow(entry1.getKey());
                        villager.setVillagerData(new VillagerData(typeHolder,professionHolder,1));
                    }
                    return e;
                });
            }
        }

        return functionMap;
    }

    public static EntityProcessor createGoatStatue(boolean leftHorn,boolean rightHorn,boolean screaming) {
        return   e -> {
            if (e instanceof Goat goat) {
                goat.getEntityData().set(Goat.DATA_HAS_LEFT_HORN,leftHorn);
                goat.getEntityData().set(Goat.DATA_HAS_RIGHT_HORN,rightHorn);
                goat.setScreamingGoat(screaming);
            }
            return e;
        };
    }

    public static EntityProcessor axolotl(Axolotl.Variant variant) {
        return e -> {
          if (e instanceof Axolotl axolotl) {
              axolotl.setVariant(variant);
          }
          return e;
        };
    }

    static Map<Property, EntityType<? extends Mob>> buildMap() {

        Map<Property, EntityType<? extends Mob>> map = new HashMap<>();

        map.put(allay, EntityTypes.ALLAY);

        map.put(armadilloNormal, EntityTypes.ARMADILLO);
        map.put(armadilloScared, EntityTypes.ARMADILLO);

        map.put(axolotlBlue,EntityTypes.AXOLOTL);
        map.put(axolotlCyan,EntityTypes.AXOLOTL);
        map.put(axolotlLucy,EntityTypes.AXOLOTL);
        map.put(axolotlGold,EntityTypes.AXOLOTL);
        map.put(axolotlWild,EntityTypes.AXOLOTL);

        map.put(bat,EntityTypes.BAT);

        map.put(blaze,EntityTypes.BLAZE);

        map.put(camel,EntityTypes.CAMEL);

        CAT_MAP.values().forEach(entry -> map.put(entry, EntityTypes.CAT));

        map.put(CAVE_SPIDER,EntityTypes.CAVE_SPIDER);
        map.put(CHICKEN,EntityTypes.CHICKEN);
        map.put(COD,EntityTypes.COD);
        map.put(COW,EntityTypes.COW);

        map.put(CHARGED_CREEPER,EntityTypes.CREEPER);

        map.put(DOLPHIN,EntityTypes.DOLPHIN);
        map.put(DONKEY,EntityTypes.DONKEY);
        map.put(DROWNED,EntityTypes.DROWNED);

        map.put(ELDER_GUARDIAN,EntityTypes.ELDER_GUARDIAN);
        map.put(ENDERMAN,EntityTypes.ENDERMAN);
        map.put(ENDERMITE,EntityTypes.ENDERMITE);
        map.put(EVOKER,EntityTypes.EVOKER);
        map.put(FOX,EntityTypes.FOX);
        map.put(SNOW_FOX,EntityTypes.FOX);

        FROG_MAP.values().forEach(entry -> map.put(entry, EntityTypes.FROG));

        map.put(GHAST,EntityTypes.GHAST);
        map.put(GLOW_SQUID,EntityTypes.GLOW_SQUID);

        map.put(GOAT_BOTH,EntityTypes.GOAT);
        map.put(GOAT_LEFT,EntityTypes.GOAT);
        map.put(GOAT_RIGHT,EntityTypes.GOAT);
        map.put(GOAT_NONE,EntityTypes.GOAT);

        map.put(GUARDIAN,EntityTypes.GUARDIAN);
        map.put(HOGLIN,EntityTypes.HOGLIN);

        HORSE_MAP.values().forEach(entry -> map.put(entry, EntityTypes.HORSE));

        map.put(HUSK,EntityTypes.HUSK);
        map.put(ILLUSIONER,EntityTypes.ILLUSIONER);

        map.put(IRON_GOLEM,EntityTypes.IRON_GOLEM);

        map.put(JEB_SHEEP,EntityTypes.SHEEP);

        LLAMA_MAP.values().forEach(entry -> map.put(entry, EntityTypes.LLAMA));

        map.put(MAGMA_CUBE,EntityTypes.MAGMA_CUBE);
        map.put(MOOSHROOM,EntityTypes.MOOSHROOM);
        map.put(BROWN_MOOSHROOM,EntityTypes.MOOSHROOM);
        map.put(MULE,EntityTypes.MULE);
        map.put(OCELOT,EntityTypes.OCELOT);

        PANDA_MAP.values().forEach(entry -> map.put(entry, EntityTypes.PANDA));
        PARROT_MAP.values().forEach(entry -> map.put(entry, EntityTypes.PARROT));

        map.put(PHANTOM,EntityTypes.PHANTOM);
        map.put(PIG,EntityTypes.PIG);
        map.put(PIGLIN_BRUTE,EntityTypes.PIGLIN_BRUTE);
        map.put(PILLAGER,EntityTypes.PILLAGER);
        map.put(POLAR_BEAR,EntityTypes.POLAR_BEAR);
        map.put(PUFFERFISH,EntityTypes.PUFFERFISH);

        RABBIT_MAP.values().forEach(entry -> map.put(entry, EntityTypes.RABBIT));

        map.put(RAVAGER,EntityTypes.RAVAGER);
        map.put(SALMON,EntityTypes.SALMON);

        SHEEP_MAP.values().forEach(entry -> map.put(entry, EntityTypes.SHEEP));

        map.put(COLORLESS_SHULKER,EntityTypes.SHULKER);

        SHULKER_MAP.values().forEach(property -> map.put(property,EntityTypes.SHULKER));

        map.put(SILVERFISH,EntityTypes.SILVERFISH);
        map.put(SKELETON_HORSE,EntityTypes.SKELETON_HORSE);
        map.put(SLIME,EntityTypes.SLIME);
        map.put(SNIFFER,EntityTypes.SNIFFER);

        map.put(SNOW_GOLEM_PUMPKIN,EntityTypes.SNOW_GOLEM);
        map.put(SNOW_GOLEM_NO_PUMPKIN,EntityTypes.SNOW_GOLEM);

        map.put(SPIDER,EntityTypes.SPIDER);
        map.put(SQUID,EntityTypes.SQUID);
        map.put(STRAY,EntityTypes.STRAY);

        map.put(STRIDER,EntityTypes.STRIDER);
        map.put(STRIDER_FREEZE,EntityTypes.STRIDER);

        map.put(TADPOLE,EntityTypes.TADPOLE);

        TRADER_LLAMA_MAP.values().forEach(entry -> map.put(entry, EntityTypes.TRADER_LLAMA));

        map.put(TROPICAL_FISH,EntityTypes.TROPICAL_FISH);
        map.put(TURTLE,EntityTypes.TURTLE);
        map.put(VEX,EntityTypes.VEX);


        for (var entry : VILLAGER_MAP.entrySet()) {
            var subMap = entry.getValue();
            subMap.forEach((key, value) -> map.put(value, EntityTypes.VILLAGER));
        }

        map.put(VINDICATOR,EntityTypes.VINDICATOR);
        map.put(WANDERING_TRADER,EntityTypes.WANDERING_TRADER);
        map.put(WARDEN,EntityTypes.WARDEN);
        map.put(WITCH,EntityTypes.WITCH);

        map.put(WITHER,EntityTypes.WITHER);
        map.put(WITHER_BLUE,EntityTypes.WITHER);
        map.put(WITHER_INV,EntityTypes.WITHER);
        map.put(WITHER_BLUE_INV,EntityTypes.WITHER);

        WOLF_MAP.values().forEach(entry -> map.put(entry, EntityTypes.WOLF));
        ANGRY_WOLF_MAP.values().forEach(entry -> map.put(entry, EntityTypes.WOLF));
        WOLF_COLLAR_MAP.values().forEach(entry -> map.put(entry, EntityTypes.WOLF));

        map.put(ZOGLIN,EntityTypes.ZOGLIN);
        map.put(ZOMBIE_HORSE,EntityTypes.ZOMBIE_HORSE);

        for (var entry : ZOMBIE_VILLAGER_MAP.entrySet()) {
            var subMap = entry.getValue();
            subMap.forEach((key, value) -> map.put(value, EntityTypes.ZOMBIE_VILLAGER));
        }

        map.put(ZOMBIFIED_PIGLIN,EntityTypes.ZOMBIFIED_PIGLIN);
        map.put(BOGGED,EntityTypes.BOGGED);
        map.put(BREEZE,EntityTypes.BREEZE);

        return map;
    }


    public static <T extends Mob> void spawnStatueMob(Player player, Level level, ItemStack stack, ArmorStand armorStand, EntityType<T> type,
                                                      EntityProcessor processor) {
        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel)level;
            T mob = type.create(level,EntitySpawnReason.SPAWN_ITEM_USE);
            DataAttachments.setSkullItem(mob,stack.copyWithCount(1));
            mob.setNoAi(true);
            mob.setInvulnerable(true);
            mob.setPersistenceRequired();
            mob.setSilent(true);
            mob.addTag("Statue");
            mob.setCanPickUpLoot(false);
            processor.process(mob);
            mob.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(armorStand.blockPosition()), EntitySpawnReason.SPAWN_ITEM_USE, null);
            level.addFreshEntity(mob);

            if (!mob.teleportTo(serverLevel, armorStand.getX(), armorStand.getY(), armorStand.getZ(), Set.of(), armorStand.getYRot(), armorStand.getXRot(), true)) {
            }//needed for rotation?


                if (mob instanceof PathfinderMob pathfinderMob) {
                pathfinderMob.getNavigation().stop();
            }

            armorStand.discard();
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
    }
}
