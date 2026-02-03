/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Python;

import javax.microedition.lcdui.*;

/**
 *
 * @author Devastator 
 */
public class Python_Tail extends Python_Head{
    private int Color=200;
    
    public Python_Tail(int x, int y,int Direct) {
        super();
        this.Direct=Direct;
        this.mvposX = x*Python_Draw.Dimension;
        this.mvposY = y*Python_Draw.Dimension;
    }

    public int getColor() {
        return Color;
    }

    public void setColor(int Color) {
        this.Color = Color;
    }
    
    public void Draw(Graphics g) {  
        g.setColor(0, 0, 150); 
        g.fillRoundRect(mvposX, mvposY, Python_Draw.Dimension+1, Python_Draw.Dimension+1,10,10);
        g.setColor(0, 0, 0); 
        g.drawRoundRect(mvposX, mvposY, Python_Draw.Dimension, Python_Draw.Dimension,10,10);
      
    }
    public void Change_Direction(int dir) {
        this.Direct_NOW = this.Direct;
    }
}
