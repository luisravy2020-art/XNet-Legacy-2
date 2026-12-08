package com.kxmi.xnetlegacy.gui;
import com.kxmi.xnetlegacy.container.ContainerController;
import com.kxmi.xnetlegacy.tile.TileController;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
public class GuiHandler implements IGuiHandler {
 public Object getServerGuiElement(int id,EntityPlayer player,World world,int x,int y,int z){if(id!=0)return null;Object t=world.getTileEntity(x,y,z);return t instanceof TileController?new ContainerController(player,(TileController)t):null;}
 public Object getClientGuiElement(int id,EntityPlayer player,World world,int x,int y,int z){return id==0&&world.getTileEntity(x,y,z) instanceof TileController?new GuiController(world,x,y,z):null;}
}