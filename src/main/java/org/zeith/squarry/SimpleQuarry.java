package org.zeith.squarry;

import lombok.AccessLevel;
import lombok.extern.slf4j.Slf4j;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.zeith.hammerlib.api.items.CreativeTab;
import org.zeith.hammerlib.api.proxy.IProxy;
import org.zeith.hammerlib.core.adapter.LanguageAdapter;
import org.zeith.hammerlib.proxy.HLConstants;
import org.zeith.hammerlib.util.mcf.Resources;
import org.zeith.squarry.blocks.BlockFuelQuarry;
import org.zeith.squarry.client.SQClientProxy;
import org.zeith.squarry.init.TagsSQ;

@Slf4j(topic = "SimpleQuarry", access = AccessLevel.PUBLIC)
@Mod(SimpleQuarry.MOD_ID)
public class SimpleQuarry
{
	public static final String MOD_ID = "squarry";
	public static final SQCommonProxy PROXY = IProxy.create(() -> SQClientProxy::new, () -> SQCommonProxy::new);
	
	@CreativeTab.RegisterTab
	public static final CreativeTab ITEM_GROUP = new CreativeTab(Resources.location(SQConstants.MOD_ID, "root"),
			b -> b.icon(BlockFuelQuarry.FUEL_QUARRY.asItem()::getDefaultInstance)
					.title(Component.translatable("itemGroup." + SQConstants.MOD_ID))
					.withTabsBefore(HLConstants.HL_TAB.id())
	);
	
	public SimpleQuarry(IEventBus modBus)
	{
		GradleBuild.construct(getClass());
		
		LanguageAdapter.registerMod(SQConstants.MOD_ID);
		TagsSQ.init();
		SQConfig.reload();
		
		PROXY.setup(modBus);
		modBus.addListener(GradleBuild::fingerprint);
	}
	
	public static ResourceLocation id(String path)
	{
		return Resources.location(MOD_ID, path);
	}
}