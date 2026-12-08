package com.kxmi.xnetlegacy.block;
import com.kxmi.xnetlegacy.XNetLegacy;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;
import cpw.mods.fml.relauncher.*;
public class BlockCable extends Block {
 @SideOnly(Side.CLIENT) private IIcon[] icons=new IIcon[4];
 public BlockCable(){super(Material.cloth);setUnlocalizedName("xnetlegacy.cable");setTextureName(XNetLegacy.MODID+":cable");setCreativeTab(CreativeTabs.tabRedstone);setHardness(0.4F);setBlockBounds(0.25F,0.25F,0.25F,0.75F,0.75F,0.75F);}
 public boolean isOpaqueCube(){return false;} public boolean renderAsNormalBlock(){return false;} public int getRenderType(){return 0;} public int damageDropped(int m){return m&3;}
 @SideOnly(Side.CLIENT) public void registerBlockIcons(IIconRegister r){for(int i=0;i<4;i++)icons[i]=r.registerIcon(XNetLegacy.MODID+":cable_"+i);}
 @SideOnly(Side.CLIENT) public IIcon getIcon(int side,int meta){return icons[meta&3];}
}