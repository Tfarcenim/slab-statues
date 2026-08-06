package tfar.slabstatues.mixin;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractVillager.class)
public abstract class VillagerMixin extends Mob {


	protected VillagerMixin(EntityType<? extends Mob> type, Level level) {
		super(type, level);
	}

	@Inject(at = @At("HEAD"), method = "getOffers",cancellable = true)
	private void init(CallbackInfoReturnable<MerchantOffers> cir) {
		if (entityTags().contains("Statue")) {
			cir.setReturnValue(new MerchantOffers());
		}
	}
}