package com.kxmi.xnetlegacy.container;
import com.kxmi.xnetlegacy.tile.TileController;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
public class ContainerController extends Container {
 private final TileController tile;
 public ContainerController(EntityPlayer player,TileController tile){this.tile=tile;}
 public boolean canInteractWith(EntityPlayer player){return tile!=null&&!tile.isInvalid()&&player.getDistanceSq(tile.xCoord+0.5D,tile.yCoord+0.5D,tile.zCoord+0.5D)<64.0D;}
 public ItemStack slotClick(int id,int button,int mode,EntityPlayer player){
  if(tile==null||player.worldObj.isRemote)return null;
  if(id==0)tile.cycleSelectedChannel();
  else if(id==1)tile.cycleSelectedChannelType();
  else if(id==2)tile.toggleSelectedChannel();
  else if(id==3)tile.adjustSelectedRate(8);
  else if(id==4)tile.adjustSelectedRate(-8);
  else if(id==5)tile.adjustSelectedRate(64-tile.getChannel(tile.getSelectedChannel()).getRate());
  player.worldObj.markBlockForUpdate(tile.xCoord,tile.yCoord,tile.zCoord);
  return null;
 }
}