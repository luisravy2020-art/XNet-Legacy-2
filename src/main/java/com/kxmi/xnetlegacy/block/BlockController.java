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
 public BlockController(){super(Material.iron);setUnlocalizedName("xnetlegacy.controller");setTextureName(XNetLegacy.MODID+":controller");setCreativeTab(net.minecraft.creativetab.CreativeTabs.tabRedstone);setHardness(2.0F);}
 public TileEntity createNewTileEntity(World w,int m){return new TileController();}
 public boolean isOpaqueCube(){return false;} public boolean renderAsNormalBlock(){return false;}
 public boolean onBlockActivated(World w,int x,int y,int z,EntityPlayer p,int side,float hx,float hy,float hz){if(!w.isRemote)p.openGui(XNetLegacy.instance,0,w,x,y,z);return true;}
}
