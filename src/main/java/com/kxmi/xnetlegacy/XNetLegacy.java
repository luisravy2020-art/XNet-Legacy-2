package com.kxmi.xnetlegacy;
import com.kxmi.xnetlegacy.block.*;
import com.kxmi.xnetlegacy.tile.*;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.*;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
@Mod(modid=XNetLegacy.MODID,name="XNet Legacy",version=XNetLegacy.VERSION,acceptedMinecraftVersions="[1.7.10]")
public class XNetLegacy {
 public static final String MODID="xnetlegacy", VERSION="4.0.1-1.7.10";
 public static Block cable,connector,controller;
 public static XNetLegacy instance;
 @Mod.EventHandler public void preInit(FMLPreInitializationEvent e) {
  instance=this;
  cpw.mods.fml.common.network.NetworkRegistry.INSTANCE.registerGuiHandler(this,new com.kxmi.xnetlegacy.gui.GuiHandler());
  cable=new BlockCable(); connector=new BlockConnector(); controller=new BlockController();
  GameRegistry.registerBlock(cable,"cable"); GameRegistry.registerBlock(connector,"connector"); GameRegistry.registerBlock(controller,"controller");
  GameRegistry.registerTileEntity(TileConnector.class,MODID+".connector");
  GameRegistry.registerTileEntity(TileController.class,MODID+".controller");
 }
 @Mod.EventHandler public void init(FMLInitializationEvent e) {}
}