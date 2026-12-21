package com.fae_feather.cottage_exterior;

import com.fae_feather.cottage_exterior.block.ModBlocks;
import com.fae_feather.cottage_exterior.client.MalletClickTracker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

public class CottageExteriorClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.WINDOW_PANE, RenderLayer.getTranslucent());
		ModBlocks.SUPPORT_BEAMS.forEach(beam -> BlockRenderLayerMap.INSTANCE.putBlock(beam, RenderLayer.getCutout()));
		MalletClickTracker.register();
	}
}
