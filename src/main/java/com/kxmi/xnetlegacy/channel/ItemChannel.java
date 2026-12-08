package com.kxmi.xnetlegacy.channel;
import com.kxmi.xnetlegacy.tile.TileConnector;
import java.util.List;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
public final class ItemChannel {
 private ItemChannel(){}
 public static int transfer(ChannelConfig cfg,List<TileConnector> cs,int maxItems){
  int budget=Math.max(0,Math.min(maxItems,cfg.getRate()));int initialBudget=budget;
  transferLoop: for(TileConnector source:cs){
   if(budget<=0)break;
   if(!source.canExtract())continue;
   TileEntity st=adjacent(source);if(!(st instanceof IInventory))continue;
   IInventory from=(IInventory)st;int side=source.getFacing().getOpposite().ordinal();
   for(int s=0;s<from.getSizeInventory()&&budget>0;s++){
    ItemStack stack=from.getStackInSlot(s);if(stack==null)continue;
    if(from instanceof ISidedInventory&&!((ISidedInventory)from).canExtractItem(s,stack,side))continue;
    for(TileConnector dest:cs){
     if(budget<=0)break transferLoop;
     if(dest==source||!dest.canInsert())continue;
     TileEntity dt=adjacent(dest);if(dt==st||!(dt instanceof IInventory))continue;
     IInventory to=(IInventory)dt;int ds=dest.getFacing().getOpposite().ordinal();
     for(int d=0;d<to.getSizeInventory()&&stack!=null&&budget>0;d++){
      if(to instanceof ISidedInventory&&!((ISidedInventory)to).canInsertItem(d,stack,ds))continue;
      if(!to.isItemValidForSlot(d,stack))continue;
      ItemStack old=to.getStackInSlot(d);
      if(old!=null&&(!old.isItemEqual(stack)||!ItemStack.areItemStackTagsEqual(old,stack)))continue;
      int room=Math.min(to.getInventoryStackLimit(),stack.getMaxStackSize())-(old==null?0:old.stackSize);
      int n=Math.min(Math.min(room,stack.stackSize),Math.min(budget,dest.getTransferLimit()));
      if(n<=0)continue;
      if(old==null){ItemStack put=stack.copy();put.stackSize=n;to.setInventorySlotContents(d,put);}
      else{old.stackSize+=n;to.setInventorySlotContents(d,old);}
      stack.stackSize-=n;budget-=n;if(stack.stackSize<=0)stack=null;
      from.setInventorySlotContents(s,stack);from.markDirty();to.markDirty();
     }
    }
   }
  }
  return initialBudget-budget;
 }
 private static TileEntity adjacent(TileConnector c){ForgeDirection d=c.getFacing();return c.getWorld().getTileEntity(c.xCoord+d.offsetX,c.yCoord+d.offsetY,c.zCoord+d.offsetZ);}
}