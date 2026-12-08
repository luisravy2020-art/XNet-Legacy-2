package com.kxmi.xnetlegacy.block;
import com.kxmi.xnetlegacy.XNetLegacy;
import com.kxmi.xnetlegacy.tile.TileController;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
public class BlockController extends BlockContainer {
 public BlockController(){super(Material.iron);setBlockName("xnetlegacy.controller");setBlockTextureName(XNetLegacy.MODID+":controller");setCreativeTab(net.minecraft.creativetab.CreativeTabs.tabRedstone);setHardness(2.0F);}
 public TileEntity createNewTileEntity(World w,int m){return new TileController();}
 public boolean isOpaqueCube(){return false;} public boolean renderAsNormalBlock(){return false;}
}