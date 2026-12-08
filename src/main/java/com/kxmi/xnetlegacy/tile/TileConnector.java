package com.kxmi.xnetlegacy.tile;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;
public class TileConnector extends TileEntity {
 private int facing=ForgeDirection.NORTH.ordinal(),priority,limit=64,mode=1;
 private boolean enabled=true,advanced;
 public net.minecraft.world.World getWorld(){return worldObj;}
 public ForgeDirection getFacing(){return ForgeDirection.getOrientation(facing);}
 public void cycleFacing(){facing=(facing+1)%6;markDirty();}
 public void cycleMode(){mode=mode>=3?1:mode+1;markDirty();}
 public boolean canExtract(){return enabled&&(mode==1||mode==3);}
 public boolean canInsert(){return enabled&&(mode==2||mode==3);}
 public boolean isEnabled(){return enabled;} public boolean isAdvanced(){return advanced;}
 public int getMode(){return mode;} public int getPriority(){return priority;} public int getTransferLimit(){return limit;}
 public void setEnabled(boolean v){enabled=v;markDirty();} public void setAdvanced(boolean v){advanced=v;markDirty();}
 public void setPriority(int v){priority=v;markDirty();}
 public void setTransferLimit(int v){limit=Math.max(1,Math.min(4096,v));markDirty();}
 public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);facing=n.hasKey("Facing")?n.getInteger("Facing"):ForgeDirection.NORTH.ordinal();if(facing<0||facing>=6)facing=ForgeDirection.NORTH.ordinal();priority=n.getInteger("Priority");limit=n.hasKey("Limit")?Math.max(1,Math.min(4096,n.getInteger("Limit"))):64;mode=n.hasKey("Mode")?n.getInteger("Mode"):1;if(mode<1||mode>3)mode=1;enabled=!n.hasKey("Enabled")||n.getBoolean("Enabled");advanced=n.getBoolean("Advanced");}
 public void writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setInteger("Facing",facing);n.setInteger("Priority",priority);n.setInteger("Limit",limit);n.setInteger("Mode",mode);n.setBoolean("Enabled",enabled);n.setBoolean("Advanced",advanced);}
}