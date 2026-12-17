package cn.leolezury.eternalstarlight.common.item.combat;

import cn.leolezury.eternalstarlight.common.item.interfaces.ArrowCustomizer;
import cn.leolezury.eternalstarlight.common.util.ESConventionalTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public class UnrealiumCrossbowItem extends CrossbowItem implements ArrowCustomizer {
	public UnrealiumCrossbowItem(Properties properties) {
		super(properties);
	}

	@Override
	public void customizeArrow(AbstractArrow arrow, LivingEntity shooter, ItemStack weapon) {
		arrow.setBaseDamage(arrow.getBaseDamage() + 0.6 + arrow.getPierceLevel() * 0.1);
		arrow.setPierceLevel(Byte.MAX_VALUE);
	}

	@Override
	public float getVelocityMultiplier() {
		return 1.5F;
	}

	@Override
	public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
		return repairCandidate.is(ESConventionalTags.Items.INGOTS_UNREALIUM) || super.isValidRepairItem(stack, repairCandidate);
	}
}
