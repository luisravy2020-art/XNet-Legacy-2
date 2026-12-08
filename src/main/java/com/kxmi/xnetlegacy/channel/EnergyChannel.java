package com.kxmi.xnetlegacy.channel;
import com.kxmi.xnetlegacy.tile.TileConnector;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
/** Optional CoFH RF bridge using reflection to avoid a mandatory CoFH dependency. */
public final class EnergyChannel {
 private EnergyChannel(){}
 public static void transfer(ChannelConfig cfg,List<TileConnector> cs){
  for(TileConnector s:cs){if(!s.isEnabled())continue;TileEntity src=adjacent(s);if(src==null)continue;ForgeDirection sd=s.getFacing().getOpposite();int energy=extract(src,sd,cfg.getRate());if(energy<=0)continue;
   for(TileConnector d:cs){if(d==s||!d.isEnabled())continue;TileEntity dst=adjacent(d);if(dst==null)continue;int used=receive(dst,d.getFacing().getOpposite(),energy);energy-=used;if(energy<=0)break;}
   if(energy>0)receive(src,sd,energy);
  }
 }
 private static TileEntity adjacent(TileConnector c){ForgeDirection d=c.getFacing();return c.getWorldObj().getTileEntity(c.xCoord+d.offsetX,c.yCoord+d.offsetY,c.zCoord+d.offsetZ);}
 private static int extract(TileEntity t,ForgeDirection d,int max){try{Method m=t.getClass().getMethod("extractEnergy",ForgeDirection.class,int.class,boolean.class);return ((Number)m.invoke(t,d,max,false)).intValue();}catch(Exception e){return 0;}}
 private static int receive(TileEntity t,ForgeDirection d,int n){try{Method m=t.getClass().getMethod("receiveEnergy",ForgeDirection.class,int.class,boolean.class);return ((Number)m.invoke(t,d,n,false)).intValue();}catch(Exception e){return 0;}}
}