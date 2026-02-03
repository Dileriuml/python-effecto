/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Python;

import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 *
 * @author Devastator
 */
public class Help extends Canvas {

    int page = 0;

    public Help() {
        try {
            Python_Draw.apple = Image.createImage("/apple.png");
            Python_Draw.inc = Image.createImage("/inc.png");
            Python_Draw.dec = Image.createImage("/dec.png");
            Python_Draw.del = Image.createImage("/del.png");
            Python_Draw.extra_apples = Image.createImage("/exapl.png");
        } catch (IOException er) {
            System.out.println(er);
        }
    }

    public void switch_page() {
        if (page < 5) {
            page++;
        } else {
            page = 0;
        }
        repaint();
    }

    protected void paint(Graphics g) {
        g.setColor(0xffffff);
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(0, 0, 200);
        g.drawString("THE PYTHON", getWidth() / 2 - 40, 20, 0);
        g.drawString("Please read this!", getWidth() / 2 - 60, 50, 0);
        switch (page) {
            case 0:
                g.drawImage(Python_Draw.apple, getWidth() / 2, 80, 0);
                g.drawString("Apple - simple bonus, that", 0, 140, 0);
                g.drawString("increases the Python size", 0, 160, 0);
                g.drawString("Brings 50 pts", 0, 180, 0);
                g.drawString("Appears every 10-20 takts", 0, 200, 0);
                g.drawString("In game:1-set Grid on/off", 0, 220, 0);
                g.drawString("In game:LeftButton-exit Game", 0, 240, 0);
                g.drawString("In game:RightButton-restart Game", 0, 260, 0);
                break;
            case 2:
                g.drawImage(Python_Draw.inc, getWidth() / 2, 80, 0);
                g.drawString("Faster - special bonus,that", 0, 140, 0);
                g.drawString("increases speed by 50.", 0, 160, 0);
                g.drawString("Brings 200 pts", 0, 180, 0);
                g.drawString("It appears oftener", 0, 200, 0);
                g.drawString("Than other S.bonuses", 0, 220, 0);
                g.drawString("  Earn point by move:", 0, 240, 0);
                g.drawString("  As quickly you move", 0, 260, 0);
                g.drawString("  As quickly you earn))", 0, 280, 0);
                break;
            case 3:
                g.drawImage(Python_Draw.dec, getWidth() / 2, 80, 0);
                g.drawString("Lower - special bonus, ", 0, 140, 0);
                g.drawString("that reduces speed by 50", 0, 160, 0);
                g.drawString("Brings 300 pts", 0, 180, 0);
                break;
            case 4:
                g.drawImage(Python_Draw.del, getWidth() / 2, 80, 0);
                g.drawString("Del - special bonus,", 0, 140, 0);
                g.drawString(" that reduces the Python size", 0, 160, 0);
                g.drawString(" depend on speed", 0, 180, 0);
                g.drawString("Brings 400 pts", 0, 200, 0);
                break;
            case 5:
                g.drawImage(Python_Draw.extra_apples, getWidth() / 2, 80, 0);
                g.drawString("Extra apples - special bonus,", 0, 140, 0);
                g.drawString(" that force to appear some", 0, 160, 0);
                g.drawString(" apples (5-15)", 0, 180, 0);
                g.drawString(" Brings 350 pts", 0, 200, 0);
                break;
            case 1:
                g.drawString("SPECIAL BONUSES", getWidth()/2-80, 80, 0);
                g.drawString("They appears every 80-100 takts", 0, 120, 0);
                g.drawString("with different chances", 0, 140, 0);
                g.drawString("CHANCES:", getWidth()/2-80, 160, 0);
                g.drawString("Faster : 50%", 0, 180, 0);
                g.drawString("Lower : 30%", 0, 200, 0);
                g.drawString("Del : 10%", 0, 220, 0);
                g.drawString("EApples : 10%", 0, 240, 0);
                break;
        }
    }
}
