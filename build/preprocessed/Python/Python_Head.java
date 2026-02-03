/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Python;

import java.io.IOException;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.Sprite;

/**
 *
 * @author Devastator
 */
public class Python_Head {

    int Direct_NOW = Canvas.RIGHT;
    int Direct = Canvas.RIGHT;
    Image HeadImage;
    protected int mvposX;
    protected int mvposY;
    static boolean stopped = true;

    public void setMvposX(int mvposX) {
        this.mvposX = mvposX;
    }

    public void setMvposY(int mvposY) {
        this.mvposY = mvposY;
    }
    
    protected int getMvposX() {
        return mvposX/Python_Draw.Dimension;
    }

    protected int getMvposY() {
        return mvposY/Python_Draw.Dimension;
    }

    public Python_Head() {
    }

    
    public Python_Head(int Direct) {
        try {
            HeadImage = Image.createImage("/heada.png");
        } catch (IOException er) {
            System.err.println(er);
        }
        Direct_NOW = Direct;
        Direct = Direct;
    }
    
    protected void NextXY(Field field){
        if (this.getClass()!=Python_Head.class) field.getPointAt(getMvposX(), getMvposY());
        Point nextPT = field.getNextPoint(getMvposX(), getMvposY(), Direct);
        mvposX = nextPT.getX();
        mvposY = nextPT.getY();
        if (this.getClass()!=Python_Head.class) nextPT.setIsFree(false);
        if (Direct_NOW!=Direct) Direct_NOW=Direct;
    }

    public void Draw(Graphics g) {
        g.drawImage(HeadImage, mvposX, mvposY, 0);
    }
    
    public void Change_Direct_right(int dir) {
        this.Direct = dir;
        HeadImage = Image.createImage(HeadImage, 0, 0,
                HeadImage.getWidth(),
                HeadImage.getHeight(),
                Sprite.TRANS_ROT90);
    }

    public void Change_Direct_left(int dir) {
        this.Direct = dir;
        HeadImage = Image.createImage(HeadImage, 0, 0,
                HeadImage.getWidth(),
                HeadImage.getHeight(),
                Sprite.TRANS_ROT270);
    }
}
