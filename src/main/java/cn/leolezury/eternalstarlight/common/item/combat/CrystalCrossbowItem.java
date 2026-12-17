package cn.leolezury.eternalstarlight.common.item.combat;

import cn.leolezury.eternalstarlight.common.handler.ESCommonHandler;
import cn.leolezury.eternalstarlight.common.item.interfaces.ArrowCustomizer;
import cn.leolezury.eternalstarlight.common.registry.ESDataAttachments;
import cn.leolezury.eternalstarlight.common.util.ESConventionalTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public class CrystalCrossbowItem extends CrossbowItem implements ArrowCustomizer {
	public CrystalCrossbowItem(Properties properties) {
		super(properties);
	}

	@Override
	public void customizeArrow(AbstractArrow arrow, LivingEntity shooter, ItemStack weapon) {
		ESDataAttachments.ARROW_TYPE.setData(arrow, ESCommonHandler.CRYSTAL_ARROW);
		arrow.setBaseDamage(arrow.getBaseDamage() + 0.25F);
	}

	@Override
	public float getVelocityMultiplier() {
		return 1.35F;
	}

	@Override
	public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
		return repairCandidate.is(ESConventionalTags.Items.INGOTS_GOLEM_STEEL) || super.isValidRepairItem(stack, repairCandidate);
	}
}
