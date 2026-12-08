package com.kxmi.xnetlegacy.channel;
import com.kxmi.xnetlegacy.tile.TileConnector;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
/** Optional CoFH RF bridge. Simulates both sides before committing a transfer. */
public final class EnergyChannel {
 private EnergyChannel(){}
 public static void transfer(ChannelConfig cfg,List<TileConnector> cs){
  for(TileConnector s:cs){if(!s.canExtract())continue;TileEntity src=adjacent(s);if(src==null)continue;ForgeDirection sd=s.getFacing().getOpposite();int available=extract(src,sd,cfg.getRate(),true);if(available<=0)continue;
   for(TileConnector d:cs){if(d==s||!d.canInsert())continue;TileEntity dst=adjacent(d);if(dst==null||dst==src)continue;ForgeDirection dd=d.getFacing().getOpposite();int room=receive(dst,dd,available,true);if(room<=0)continue;int amount=extract(src,sd,Math.min(available,room),false);if(amount<=0)break;int accepted=receive(dst,dd,amount,false);
    if(accepted<amount){receive(src,sd,amount-accepted,false);break;}available-=accepted;if(available<=0)break;
   }
  }
 }
 private static TileEntity adjacent(TileConnector c){ForgeDirection d=c.getFacing();return c.getWorldObj().getTileEntity(c.xCoord+d.offsetX,c.yCoord+d.offsetY,c.zCoord+d.offsetZ);}
 private static int extract(TileEntity t,ForgeDirection d,int max,boolean simulate){try{Method m=t.getClass().getMethod("extractEnergy",ForgeDirection.class,int.class,boolean.class);return ((Number)m.invoke(t,d,max,simulate)).intValue();}catch(Exception e){return 0;}}
 private static int receive(TileEntity t,ForgeDirection d,int n,boolean simulate){try{Method m=t.getClass().getMethod("receiveEnergy",ForgeDirection.class,int.class,boolean.class);return ((Number)m.invoke(t,d,n,simulate)).intValue();}catch(Exception e){return 0;}}
}