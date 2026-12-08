package com.kxmi.xnetlegacy.tile;
import com.kxmi.xnetlegacy.network.NetworkEngine;
import com.kxmi.xnetlegacy.channel.ChannelConfig;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
public class TileController extends TileEntity {
 private ChannelConfig[] channels=new ChannelConfig[8];
 private int tick,energy,capacity=100000;
 private boolean running=true;
 public TileController(){for(int i=0;i<8;i++)channels[i]=new ChannelConfig();}
 public void updateEntity(){if(worldObj==null||worldObj.isRemote||!running)return;if(++tick>=5){tick=0;NetworkEngine.process(this);}}
 public ChannelConfig getChannel(int i){return i>=0&&i<8?channels[i]:null;}
 public int getEnergy(){return energy;} public boolean consumeEnergy(int n){if(n<0||energy<n)return false;energy-=n;markDirty();return true;}
 public void addEnergy(int n){energy=Math.min(capacity,energy+Math.max(0,n));markDirty();}
 public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);running=!n.hasKey("Running")||n.getBoolean("Running");energy=n.getInteger("Energy");NBTTagList l=n.getTagList("Channels",10);for(int i=0;i<8&&i<l.tagCount();i++)channels[i].readFromNBT(l.getCompoundTagAt(i));}
 public void writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setBoolean("Running",running);n.setInteger("Energy",energy);NBTTagList l=new NBTTagList();for(int i=0;i<8;i++){NBTTagCompound c=new NBTTagCompound();channels[i].writeToNBT(c);l.appendTag(c);}n.setTag("Channels",l);}
}