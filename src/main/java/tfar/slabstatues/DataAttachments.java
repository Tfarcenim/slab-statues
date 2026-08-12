package tfar.slabstatues;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

public interface DataAttachments {

    AttachmentType<ItemStack> SKULL_ITEM = AttachmentRegistry.create(
            SlabStatues.id("skull_item"),itemStackBuilder -> itemStackBuilder.initializer(
                    () -> ItemStack.EMPTY).persistent(ItemStack.OPTIONAL_CODEC));

    static void setSkullItem(Mob mob, ItemStack stack) {
        mob.setAttached(SKULL_ITEM, stack);
    }

    static ItemStack getSkullItem(Mob mob) {
        return mob.getAttached(SKULL_ITEM);
    }

    static void init() {

    }

}
