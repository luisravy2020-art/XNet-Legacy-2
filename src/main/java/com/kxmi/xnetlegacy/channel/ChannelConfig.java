package com.kxmi.xnetlegacy.channel;
import net.minecraft.nbt.NBTTagCompound;
public class ChannelConfig {
 public static final int ITEM=0,FLUID=1,ENERGY=2,LOGIC=3,REDSTONE=4;
 private int type=ITEM,rate=64,priority,color;
 private boolean enabled,roundRobin,logicState;
 public int getType(){return type;} public void setType(int v){type=Math.max(0,Math.min(4,v));}
 public void cycleType(){type=(type+1)%4;}
 public int getRate(){return Math.max(1,rate);} public void setRate(int v){rate=Math.max(1,Math.min(4096,v));}
 public int getPriority(){return priority;} public void setPriority(int v){priority=v;}
 public int getColor(){return color;} public void setColor(int v){color=Math.max(0,Math.min(6,v));}
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public boolean isRoundRobin(){return roundRobin;} public void setRoundRobin(boolean v){roundRobin=v;}
 public boolean getLogicState(){return logicState;} public void setLogicState(boolean v){logicState=v;}
 public void readFromNBT(NBTTagCompound n){type=n.getInteger("Type");if(type<0||type>4)type=ITEM;rate=n.hasKey("Rate")?Math.max(1,Math.min(4096,n.getInteger("Rate"))):64;priority=n.getInteger("Priority");color=n.getInteger("Color");if(color<0||color>6)color=0;enabled=n.getBoolean("Enabled");roundRobin=n.getBoolean("RoundRobin");logicState=n.getBoolean("LogicState");}
 public void writeToNBT(NBTTagCompound n){n.setInteger("Type",type);n.setInteger("Rate",rate);n.setInteger("Priority",priority);n.setInteger("Color",color);n.setBoolean("Enabled",enabled);n.setBoolean("RoundRobin",roundRobin);n.setBoolean("LogicState",logicState);}
}
