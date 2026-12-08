package com.kxmi.xnetlegacy.block;
import com.kxmi.xnetlegacy.XNetLegacy;
import com.kxmi.xnetlegacy.tile.TileController;
import com.kxmi.xnetlegacy.channel.ChannelConfig;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
public class BlockController extends BlockContainer {
 public BlockController(){super(Material.iron);setBlockName("xnetlegacy.controller");setBlockTextureName(XNetLegacy.MODID+":controller");setCreativeTab(net.minecraft.creativetab.CreativeTabs.tabRedstone);setHardness(2.0F);}
 public TileEntity createNewTileEntity(World w,int m){return new TileController();}
 public boolean isOpaqueCube(){return false;} public boolean renderAsNormalBlock(){return false;}
 public boolean onBlockActivated(World w,int x,int y,int z,EntityPlayer p,int side,float hx,float hy,float hz){
  TileEntity tile=w.getTileEntity(x,y,z);if(!(tile instanceof TileController))return true;
  if(!w.isRemote){TileController c=(TileController)tile;
   if(p.isSneaking()){c.toggleSelectedChannel();ChannelConfig cfg=c.getChannel(c.getSelectedChannel());p.addChatMessage(new ChatComponentText("XNet: canal "+(c.getSelectedChannel()+1)+(cfg.isEnabled()?" ativado":" desativado")));}
   else if(side==1){c.cycleSelectedChannelType();ChannelConfig cfg=c.getChannel(c.getSelectedChannel());p.addChatMessage(new ChatComponentText("XNet: canal "+(c.getSelectedChannel()+1)+" tipo "+cfg.getType()));}
   else{c.cycleSelectedChannel();ChannelConfig cfg=c.getChannel(c.getSelectedChannel());p.addChatMessage(new ChatComponentText("XNet: canal selecionado "+(c.getSelectedChannel()+1)+", tipo "+cfg.getType()+(cfg.isEnabled()?", ativo":", inativo")));}
  }return true;
 }
}
