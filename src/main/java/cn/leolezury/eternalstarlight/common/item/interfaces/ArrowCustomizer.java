package cn.leolezury.eternalstarlight.common.item.interfaces;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;

public interface ArrowCustomizer {
	void customizeArrow(AbstractArrow arrow, LivingEntity shooter, ItemStack weapon);

	default float getVelocityMultiplier() {
		return 1.0F;
	}
}