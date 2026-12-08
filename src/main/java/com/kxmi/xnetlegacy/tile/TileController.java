package com.kxmi.xnetlegacy.tile;
import com.kxmi.xnetlegacy.network.NetworkEngine;
import com.kxmi.xnetlegacy.channel.ChannelConfig;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
public class TileController extends TileEntity {
 private ChannelConfig[] channels=new ChannelConfig[8];
 private int tick,energy,capacity=100000,selectedChannel;
 private boolean running=true;
 public TileController(){for(int i=0;i<8;i++)channels[i]=new ChannelConfig();channels[0].setEnabled(true);}
 public void updateEntity(){if(worldObj==null||worldObj.isRemote||!running)return;if(++tick>=5){tick=0;NetworkEngine.process(this);}}
 public net.minecraft.world.World getWorld(){return worldObj;}
 public void adjustSelectedRate(int delta){channels[selectedChannel].setRate(channels[selectedChannel].getRate()+delta);markDirty();if(worldObj!=null)worldObj.markBlockForUpdate(xCoord,yCoord,zCoord);}
 public void setSelectedChannel(int i){selectedChannel=((i%8)+8)%8;markDirty();}
 public ChannelConfig getChannel(int i){return i>=0&&i<8?channels[i]:null;}
 public int getSelectedChannel(){return selectedChannel;}
 public void cycleSelectedChannel(){selectedChannel=(selectedChannel+1)%8;markDirty();}
 public void cycleSelectedChannelType(){channels[selectedChannel].cycleType();markDirty();}
 public void toggleSelectedChannel(){channels[selectedChannel].setEnabled(!channels[selectedChannel].isEnabled());markDirty();}
 public int getEnergy(){return energy;} public boolean consumeEnergy(int n){if(n<0||energy<n)return false;energy-=n;markDirty();return true;}
 public void addEnergy(int n){energy=Math.min(capacity,energy+Math.max(0,n));markDirty();}
 public void readFromNBT(NBTTagCompound n){super.readFromNBT(n);running=!n.hasKey("Running")||n.getBoolean("Running");energy=n.getInteger("Energy");selectedChannel=n.hasKey("SelectedChannel")?n.getInteger("SelectedChannel"):0;if(selectedChannel<0||selectedChannel>=8)selectedChannel=0;NBTTagList l=n.getTagList("Channels",10);for(int i=0;i<8&&i<l.tagCount();i++)channels[i].readFromNBT(l.getCompoundTagAt(i));}
 public net.minecraft.network.Packet getDescriptionPacket(){NBTTagCompound n=new NBTTagCompound();writeToNBT(n);return new net.minecraft.network.play.server.S35PacketUpdateTileEntity(xCoord,yCoord,zCoord,1,n);}
 public void onDataPacket(net.minecraft.network.NetworkManager net,net.minecraft.network.play.server.S35PacketUpdateTileEntity packet){readFromNBT(packet.getNbtCompound());}
 public void writeToNBT(NBTTagCompound n){super.writeToNBT(n);n.setBoolean("Running",running);n.setInteger("Energy",energy);n.setInteger("SelectedChannel",selectedChannel);NBTTagList l=new NBTTagList();for(int i=0;i<8;i++){NBTTagCompound c=new NBTTagCompound();channels[i].writeToNBT(c);l.appendTag(c);}n.setTag("Channels",l);}
}
