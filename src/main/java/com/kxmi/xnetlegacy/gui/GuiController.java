package com.kxmi.xnetlegacy.gui;
import com.kxmi.xnetlegacy.container.ContainerController;
import com.kxmi.xnetlegacy.tile.TileController;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.util.StatCollector;
public class GuiController extends GuiScreen {
 private final World world; private final int x,y,z;
 public GuiController(World world,int x,int y,int z){this.world=world;this.x=x;this.y=y;this.z=z;}
 public void initGui(){buttonList.clear();int cx=width/2-90;buttonList.add(new GuiButton(0,cx,height/2-45,180,20,"Canal seguinte"));buttonList.add(new GuiButton(1,cx,height/2-21,180,20,"Alterar tipo"));buttonList.add(new GuiButton(2,cx,height/2+3,180,20,"Ativar / desativar"));buttonList.add(new GuiButton(3,cx,height/2+27,86,20,"Taxa +8"));buttonList.add(new GuiButton(4,cx+94,height/2+27,86,20,"Taxa -8"));buttonList.add(new GuiButton(5,cx,height/2+51,180,20,"Restaurar taxa 64"));}
 protected void actionPerformed(GuiButton b){if(mc.thePlayer.openContainer instanceof ContainerController)mc.playerController.windowClick(mc.thePlayer.openContainer.windowId,b.id,0,0,mc.thePlayer);}
 public void drawScreen(int mx,int my,float partial){drawDefaultBackground();drawCenteredString(fontRendererObj,"XNet Legacy - Controlador",width/2,height/2-88,0xFFFFFF);TileController t=(TileController)world.getTileEntity(x,y,z);if(t!=null){com.kxmi.xnetlegacy.channel.ChannelConfig c=t.getChannel(t.getSelectedChannel());drawCenteredString(fontRendererObj,"Canal: "+(t.getSelectedChannel()+1)+" / 8",width/2,height/2-68,0xFFFFFF);drawCenteredString(fontRendererObj,"Tipo: "+new String[]{"Itens","Fluidos","Energia","Logica","Redstone"}[c.getType()],width/2,height/2-56,0xFFFFFF);drawCenteredString(fontRendererObj,"Estado: "+(c.isEnabled()?"Ativo":"Inativo")+" | Taxa: "+c.getRate(),width/2,height/2-44,0xFFFFFF);}super.drawScreen(mx,my,partial);}
 public boolean doesGuiPauseGame(){return false;}
}