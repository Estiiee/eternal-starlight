package cn.leolezury.eternalstarlight.common.mixin;

import cn.leolezury.eternalstarlight.common.data.ESDimensions;
import cn.leolezury.eternalstarlight.common.util.ESWeatherUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {

	@Inject(method = "tickChunk", at = @At("TAIL"))
	private void tickWeatherBlocks(LevelChunk chunk, int randomTickSpeed, CallbackInfo ci) {
		ServerLevel level = (ServerLevel) (Object) this;
		if (level.dimension() != ESDimensions.STARLIGHT_KEY || level.getRandom().nextInt(16) != 0) return;

		ESWeatherUtil.getOrCreateWeathers(level).getActiveWeather().ifPresent(instance -> {
			BlockPos pos = level.getBlockRandomPos(chunk.getPos().getMinBlockX(), 0, chunk.getPos().getMinBlockZ(), 15);
			instance.getWeather().tickBlock(level, instance.ticksSinceStarted, pos);
		});
	}
}