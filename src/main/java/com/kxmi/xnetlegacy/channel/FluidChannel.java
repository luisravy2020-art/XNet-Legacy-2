package com.kxmi.xnetlegacy.channel;
import com.kxmi.xnetlegacy.tile.TileConnector;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.*;
public final class FluidChannel {
 private FluidChannel(){}
 public static void transfer(ChannelConfig cfg,List<TileConnector> cs){
  for(TileConnector s:cs){if(!s.canExtract())continue;TileEntity se=adjacent(s);if(!(se instanceof IFluidHandler))continue;IFluidHandler src=(IFluidHandler)se;ForgeDirection sd=s.getFacing().getOpposite();FluidStack offered=src.drain(sd,Math.min(1000,cfg.getRate()),false);if(offered==null||offered.amount<=0)continue;
   for(TileConnector d:cs){if(d==s||!d.canInsert())continue;TileEntity de=adjacent(d);if(de==se||!(de instanceof IFluidHandler))continue;IFluidHandler dst=(IFluidHandler)de;ForgeDirection dd=d.getFacing().getOpposite();int can=dst.fill(dd,offered,false);if(can<=0)continue;FluidStack drained=src.drain(sd,can,true);if(drained==null||drained.amount<=0)break;int accepted=dst.fill(dd,drained,true);if(accepted<drained.amount){FluidStack back=drained.copy();back.amount=drained.amount-accepted;src.fill(sd,back,true);}break;
   }
  }
 }
 private static TileEntity adjacent(TileConnector c){ForgeDirection d=c.getFacing();return c.getWorldObj().getTileEntity(c.xCoord+d.offsetX,c.yCoord+d.offsetY,c.zCoord+d.offsetZ);}
}