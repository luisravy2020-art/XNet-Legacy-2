package com.kxmi.xnetlegacy.channel;
import com.kxmi.xnetlegacy.tile.TileConnector;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
/** Seven logic colors are represented independently; current sensor source is adjacent redstone power. */
public final class LogicChannel {
 private static final boolean[] COLORS=new boolean[7];
 private LogicChannel(){}
 public static void evaluate(ChannelConfig cfg,List<TileConnector> cs){boolean active=false;for(TileConnector c:cs){if(!c.isEnabled())continue;ForgeDirection d=c.getFacing();TileEntity target=c.getWorld().getTileEntity(c.xCoord+d.offsetX,c.yCoord+d.offsetY,c.zCoord+d.offsetZ);if(target!=null&&c.getWorld().getIndirectPowerLevelTo(c.xCoord,c.yCoord,c.zCoord,d.ordinal())>0)active=true;}COLORS[cfg.getColor()]=active;cfg.setLogicState(active);}
 public static boolean isActive(int color){return color>=0&&color<7&&COLORS[color];}
 public static void setActive(int color,boolean state){if(color>=0&&color<7)COLORS[color]=state;}
}