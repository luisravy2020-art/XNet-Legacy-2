package com.kxmi.xnetlegacy.tile;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;
public class TileConnector extends TileEntity {
 private int facing=ForgeDirection.NORTH.ordinal(),priority,limit=64;
 private boolean enabled=true,advanced;
 public ForgeDirection getFacing(){return ForgeDirection.getOrientation(facing);}
 public void cycleFacing(){facing=(facing+1)%6;markDirty();}
 public boolean isEnabled(){return enabled;} public boolean isAdvanced(){return advanced;}
 public int getPriority(){return priority;} public int getTransferLimit(){return limit;}
 public void setEnabled(boolean v){enabled=v;markDirty();} public void setAdvanced(boolean v){advanced=v;markDirty();}
 public void setPriority(int v){priority=v;markDirty();}
 public void setTransferLimit(int v){limit=Math.max(1,Math.min(4096,v));markDirty();}
 public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);facing=n.getInteger("Facing");priority=n.getInteger("Priority");limit=n.hasKey("Limit")?n.getInteger("Limit"):64;enabled=!n.hasKey("Enabled")||n.getBoolean("Enabled");advanced=n.getBoolean("Advanced");}
 public void writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setInteger("Facing",facing);n.setInteger("Priority",priority);n.setInteger("Limit",limit);n.setBoolean("Enabled",enabled);n.setBoolean("Advanced",advanced);}
}