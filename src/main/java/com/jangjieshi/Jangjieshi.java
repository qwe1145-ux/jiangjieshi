package com.jangjieshi;

import com.jangjieshi.entity.JiangjieshiEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Jangjieshi implements ModInitializer {
	public static final String MOD_ID = "jangjieshi";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final ResourceKey<EntityType<?>> JIANGJIESHI_KEY = ResourceKey.create(Registries.ENTITY_TYPE, id("jiangjieshi"));
	public static final EntityType<JiangjieshiEntity> JIANGJIESHI = Registry.register(
		BuiltInRegistries.ENTITY_TYPE,
		JIANGJIESHI_KEY,
		EntityType.Builder.of(JiangjieshiEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 1.8F)
			.eyeHeight(1.62F)
			.clientTrackingRange(8)
			.noLootTable()
			.build(JIANGJIESHI_KEY)
	);

	@Override
	public void onInitialize() {
		FabricDefaultAttributeRegistry.register(JIANGJIESHI, JiangjieshiEntity.createAttributes());
		SpawnPlacements.register(
			JIANGJIESHI,
			SpawnPlacementTypes.ON_GROUND,
			Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
			JiangjieshiEntity::checkSpawnRules
		);
		BiomeModifications.addSpawn(
			BiomeSelectors.foundInOverworld(),
			MobCategory.MONSTER,
			JIANGJIESHI,
			20,
			1,
			2
		);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
