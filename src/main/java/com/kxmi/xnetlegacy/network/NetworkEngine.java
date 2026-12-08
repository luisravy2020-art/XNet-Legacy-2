package com.kxmi.xnetlegacy.network;
import com.kxmi.xnetlegacy.XNetLegacy;
import com.kxmi.xnetlegacy.tile.*;
import com.kxmi.xnetlegacy.channel.*;
import java.util.*;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
/** Cable blocks have no TileEntity. The controller walks the connected cable component on demand. */
public final class NetworkEngine {
 private NetworkEngine(){}
 public static void process(TileController c){
  List<TileConnector> nodes=findConnectors(c);Collections.sort(nodes,new Comparator<TileConnector>(){public int compare(TileConnector a,TileConnector b){return b.getPriority()-a.getPriority();}});
  int itemBudget=64;
  for(int i=0;i<8;i++){ChannelConfig cfg=c.getChannel(i);if(!cfg.isEnabled())continue;
   if(cfg.getType()==ChannelConfig.ITEM&&itemBudget>0)itemBudget-=ItemChannel.transfer(cfg,nodes,itemBudget);
   else if(cfg.getType()==ChannelConfig.FLUID)FluidChannel.transfer(cfg,nodes);
   else if(cfg.getType()==ChannelConfig.ENERGY)EnergyChannel.transfer(cfg,nodes);
   else if(cfg.getType()==ChannelConfig.LOGIC)LogicChannel.evaluate(cfg,nodes);
  }
 }
 private static List<TileConnector> findConnectors(TileController c){
  World w=c.getWorld();Queue<int[]> q=new ArrayDeque<int[]>();Set<String> seen=new HashSet<String>();List<TileConnector> out=new ArrayList<TileConnector>();
  for(ForgeDirection d:ForgeDirection.VALID_DIRECTIONS){int x=c.xCoord+d.offsetX,y=c.yCoord+d.offsetY,z=c.zCoord+d.offsetZ;if(w.getBlock(x,y,z)==XNetLegacy.cable)q.add(new int[]{x,y,z});TileEntity t=w.getTileEntity(x,y,z);if(t instanceof TileConnector)out.add((TileConnector)t);}
  while(!q.isEmpty()){int[] p=q.remove();String key=p[0]+":"+p[1]+":"+p[2];if(!seen.add(key))continue;
   for(ForgeDirection d:ForgeDirection.VALID_DIRECTIONS){int x=p[0]+d.offsetX,y=p[1]+d.offsetY,z=p[2]+d.offsetZ;if(!w.blockExists(x,y,z))continue;if(w.getBlock(x,y,z)==XNetLegacy.cable)q.add(new int[]{x,y,z});TileEntity t=w.getTileEntity(x,y,z);if(t instanceof TileConnector&&!out.contains(t))out.add((TileConnector)t);}
  }return out;
 }
}