package com.kxmi.xnetlegacy.block;
import com.kxmi.xnetlegacy.XNetLegacy;
import com.kxmi.xnetlegacy.tile.TileConnector;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
public class BlockConnector extends BlockContainer {
 public BlockConnector(){super(Material.iron);setUnlocalizedName("xnetlegacy.connector");setTextureName(XNetLegacy.MODID+":connector");setCreativeTab(net.minecraft.creativetab.CreativeTabs.tabRedstone);setHardness(1.5F);}
 public TileEntity createNewTileEntity(World w,int m){return new TileConnector();}
 public boolean isOpaqueCube(){return false;} public boolean renderAsNormalBlock(){return false;}
 public boolean onBlockActivated(World w,int x,int y,int z,EntityPlayer p,int side,float hx,float hy,float hz){if(!w.isRemote){TileEntity t=w.getTileEntity(x,y,z);if(t instanceof TileConnector){if(p.isSneaking())((TileConnector)t).cycleMode();else ((TileConnector)t).cycleFacing();}}return true;}
}