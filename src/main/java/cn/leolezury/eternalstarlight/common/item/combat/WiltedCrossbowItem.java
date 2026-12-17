package cn.leolezury.eternalstarlight.common.item.combat;

import cn.leolezury.eternalstarlight.common.handler.ESCommonHandler;
import cn.leolezury.eternalstarlight.common.item.interfaces.ArrowCustomizer;
import cn.leolezury.eternalstarlight.common.registry.ESDataAttachments;
import cn.leolezury.eternalstarlight.common.registry.ESItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public class WiltedCrossbowItem extends CrossbowItem implements ArrowCustomizer {
	public WiltedCrossbowItem(Properties properties) {
		super(properties);
	}

	@Override
	public void customizeArrow(AbstractArrow arrow, LivingEntity shooter, ItemStack weapon) {
		ESDataAttachments.ARROW_TYPE.setData(arrow, ESCommonHandler.WILTED_ARROW);
		arrow.setBaseDamage((arrow.getBaseDamage() * 1.5F));
	}

	@Override
	public float getVelocityMultiplier() {
		return 1.5F;
	}

	@Override
	public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
		return repairCandidate.is(ESItems.TENACIOUS_PETAL.get()) || repairCandidate.is(ESItems.TENACIOUS_VINE.get()) || super.isValidRepairItem(stack, repairCandidate);
	}
}
