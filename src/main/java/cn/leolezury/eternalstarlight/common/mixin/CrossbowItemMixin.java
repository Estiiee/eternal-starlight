package cn.leolezury.eternalstarlight.common.mixin;

import cn.leolezury.eternalstarlight.common.item.interfaces.ArrowCustomizer;
import cn.leolezury.eternalstarlight.common.util.GalacticQuiverUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin {

	@Inject(method = "loadProjectile", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;split(I)Lnet/minecraft/world/item/ItemStack;"))
	private static void consumeQuiverProjectile(LivingEntity shooter, ItemStack crossbowStack, ItemStack ammoStack, boolean hasAmmo, boolean isCreative, CallbackInfoReturnable<Boolean> cir) {
		if (!(shooter instanceof Player player)) return;
		if (!GalacticQuiverUtil.isFromQuiver(ammoStack)) return;
		GalacticQuiverUtil.consumeFromQuiver(player, ammoStack);
	}

	@Inject(method = "getArrow", at = @At("RETURN"))
	private static void customizeArrow(Level level, LivingEntity shooter, ItemStack crossbow, ItemStack ammo, CallbackInfoReturnable<AbstractArrow> cir) {
		if (crossbow.getItem() instanceof ArrowCustomizer customizer) customizer.customizeArrow(cir.getReturnValue(), shooter, crossbow);
	}

	@ModifyVariable(method = "shootProjectile", at = @At("HEAD"), argsOnly = true, ordinal = 1)
	private static float scaleVelocity(float velocity, Level level, LivingEntity shooter, InteractionHand hand, ItemStack crossbow) {
		return crossbow.getItem() instanceof ArrowCustomizer c ? velocity * c.getVelocityMultiplier() : velocity;
	}
}