package cn.leolezury.eternalstarlight.common.command;

import cn.leolezury.eternalstarlight.common.EternalStarlight;
import cn.leolezury.eternalstarlight.common.data.ESDimensions;
import cn.leolezury.eternalstarlight.common.registry.ESWeathers;
import cn.leolezury.eternalstarlight.common.util.ESWeatherUtil;
import cn.leolezury.eternalstarlight.common.weather.AbstractWeather;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.commands.arguments.TimeArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.IntProvider;

public class ESWeatherCommand {
	public static ArgumentBuilder<CommandSourceStack, ?> register(CommandBuildContext commandBuildContext) {
		return Commands.literal("weather")
			.requires(source -> source.hasPermission(2))
			.then(Commands.argument("weather", ResourceLocationArgument.id())
				.suggests((ctx, builder) -> SharedSuggestionProvider.suggestResource(
					ESWeathers.WEATHERS.values().stream().map(ESWeathers.WEATHERS::getId), builder))
				.executes(ctx -> setWeather(ctx.getSource(),
					ESWeathers.WEATHERS.get(ResourceLocationArgument.getId(ctx, "weather")), -1))
				.then(Commands.argument("duration", TimeArgument.time(1))
					.executes(ctx -> setWeather(ctx.getSource(),
						ESWeathers.WEATHERS.get(ResourceLocationArgument.getId(ctx, "weather")),
						IntegerArgumentType.getInteger(ctx, "duration")))))
			.then(Commands.literal("clear")
				.executes(ctx -> setClear(ctx.getSource(), -1))
				.then(Commands.argument("duration", TimeArgument.time(1))
					.executes(ctx -> setClear(ctx.getSource(), IntegerArgumentType.getInteger(ctx, "duration")))));
	}

	private static int getDuration(CommandSourceStack commandSourceStack, int i, IntProvider intProvider) {
		return i == -1 ? intProvider.sample(commandSourceStack.getLevel().getRandom()) : i;
	}

	private static int setWeather(CommandSourceStack commandSourceStack, AbstractWeather weather, int duration) {
		if (weather == null) {
			commandSourceStack.sendFailure(Component.literal("Unknown weather"));
			return 0;
		}

		int trueDuration = getDuration(commandSourceStack, duration, weather.weatherProperties().duration());
		if (trueDuration > 0 && commandSourceStack.getLevel().dimension() == ESDimensions.STARLIGHT_KEY) {
			ESWeatherUtil.getOrCreateWeathers(commandSourceStack.getLevel()).setActiveWeather(weather, trueDuration);
			commandSourceStack.sendSuccess(() -> Component.translatable("commands." + EternalStarlight.ID + ".weather.set", weather.getDescription()), true);
		} else {
			commandSourceStack.sendFailure(Component.translatable("commands." + EternalStarlight.ID + ".weather.fail", weather.getDescription()));
		}
		return duration;
	}

	private static int setClear(CommandSourceStack commandSourceStack, int duration) {
		int trueDuration = getDuration(commandSourceStack, duration, ServerLevel.RAIN_DELAY);
		if (trueDuration > 0 && commandSourceStack.getLevel().dimension() == ESDimensions.STARLIGHT_KEY) {
			ESWeatherUtil.getOrCreateWeathers(commandSourceStack.getLevel()).clearAllWeathers(trueDuration);
			commandSourceStack.sendSuccess(() -> Component.translatable("commands." + EternalStarlight.ID + ".weather.clear"), true);
		} else {
			commandSourceStack.sendFailure(Component.translatable("commands." + EternalStarlight.ID + ".weather.clear_fail"));
		}
		return duration;
	}
}

