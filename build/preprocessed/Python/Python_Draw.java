/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 * 
 * 
 */
package Python;

import javax.microedition.lcdui.*;
import java.util.Vector;
import java.util.Random;

/**
 *
 * @author Devastator
 */

public class Python_Draw extends Canvas {

    static Image apple;
    static Image inc;
    static Image dec;
    static Image del;
    static Image extra_apples;
    
    //images
    final static int indentBar=40;
    //Indent for Statistic bar
    private final int StartPositionX;
    private final int StartPositionY;
    //start position
    public static int Dimension = 0;
    //Dimension 
    private int Player_score=0;
    //main score
    
    public final int min_size = 3;
    public float control_takt = 0;
    public int speed = 0;
    public int cur_speed = 0;
    private Python_Head PH;
    
    
    private boolean grid = false;
    //grid parametr
    static boolean eaten = false;
    //eaten status
    private long oldTime = System.currentTimeMillis();
    //current time
    public static Vector tail = new Vector();
    //tail declaration ad dinamic array Vector
    private Field field;
    //field declaration
    static Random rand = new Random();
    int random_10 = 5;
    int random_20 = 10;
    //takt Randomiser
    int apple_takt = 0;
    //apple takt
    int special_bonus_takt = 0;
    //special bonus takt
    int g_score_time=0;
    //score appears time (takts)
    int g_speed_change=0;
    //speed appears time (takts)
    int score=0;
    //score for current bonus. Regulates by SetScore
    
    public final int getHeight() {
        return super.getHeight()-indentBar;
    }
    
    
    public Python_Draw() {
        super();
        Python_Head.stopped=false;
        PH = new Python_Head(RIGHT);
        Dimension =20;
//                (PH.HeadImage.getWidth() > PH.HeadImage.getHeight())
//                ? PH.HeadImage.getWidth()
//                : PH.HeadImage.getHeight();
        field = new Field(getWidth() / Dimension, getHeight() / Dimension, Dimension);
        field.ClearField();
        StartPositionX = 8 * Dimension;
        StartPositionY = 8 * Dimension;
        PH.setMvposX(StartPositionX);
        PH.setMvposY(StartPositionY); 
        tail.removeAllElements();
        for (int i = 1; i <= min_size+rand.nextInt(3); i++) {
            Python_Tail PT = new Python_Tail((PH.getMvposX() - i), PH.getMvposY(), RIGHT);
            tail.addElement(PT);
        }
        speed = 100;
    }
    
    public void paint_grid(Graphics g) {
        for (int ln1 = 0; ln1 <= getWidth() / Dimension; ln1++) {
            g.drawLine(0 + ln1 * Dimension, 0,
                    ln1 * Dimension, getHeight()- getHeight() % Dimension);
        }
        for (int ln2 = 0; ln2 <= getHeight() / Dimension; ln2++) {
            g.drawLine(0, ln2 * Dimension,
                    getWidth() - getWidth()% Dimension, ln2 * Dimension);
        }
    }   
      
   public void draw_status_bar(Graphics g){
        g.setColor(0xffffff);
        g.fillRect(0+1, getHeight()+1, getWidth()-4, indentBar);
        g.setColor(0, 0, 200);
        g.drawRect(0, getHeight(), getWidth()-3, indentBar-1);
        g.drawRect(0+1, getHeight()+1, getWidth()-4, indentBar-1);
        g.setColor(100, 0, 200);
        g.drawString("Score : "+Integer.toString(Player_score), 15, getHeight(), 0);
        g.drawString("Speed : "+Integer.toString(speed), 125, getHeight(), 0);
    }
        
    int score_posX=0;
    int score_posY=0;
    float change=0;
    
    public void paint(Graphics g) {
        draw_status_bar(g);
        if (!Python_Head.stopped) {
        long now = System.currentTimeMillis();
        long dt = now - oldTime;
        oldTime = now;
        g.setColor(0xffffff);
        g.fillRect(0, 0, g.getClipWidth(), g.getClipHeight()-indentBar);
        g.setColor(0, 0, 200);
        control_takt += dt / 1000.0f * speed;
            if (control_takt >= Dimension) {
                for (int i = 0; i < tail.size(); i++) {
                    int ind = tail.size() - i - 1;
                    ((Python_Tail) tail.elementAt(ind)).NextXY(field);
                    ((Python_Tail) tail.elementAt(ind)).Direct = (ind > 0) ? ((Python_Tail) tail.elementAt(ind - 1)).Direct : PH.Direct; 
                }
                //direction transfer
                PH.NextXY(field);
                //Head coordinates update

                if (apple_takt == 10 + random_10) {
                    random_10 = rand.nextInt(10);
                    apple_takt = 0;
                    field.BonusAppear(Point.apple);
                } else {
                    apple_takt++;
                }
                //apple appearing        
                if  (special_bonus_takt == 80 + random_20) {
                    random_20 = rand.nextInt(20);
                    special_bonus_takt = 0;
                    int random_next= rand.nextInt(100);
                    if (random_next<=10)
                        field.BonusAppear(Point.extra_apples);
                    else if (random_next<=60)
                        field.BonusAppear(Point.faster);
                    else if (random_next<=90)
                        field.BonusAppear(Point.lower);
                    else field.BonusAppear(Point.del);
                } else {
                    special_bonus_takt++;
                }
                if (eaten) {
                    eaten = false;
                    Eat();
                }
                //apple eaten

                if (field.getPointAt(PH.getMvposX(), PH.getMvposY()).getType() != Point.empty) {
                    BonusActivate(field.getPointAt(PH.getMvposX(), PH.getMvposY()).getType());
                    score_posX=PH.getMvposX()*Dimension;
                    score_posY=PH.getMvposY()*Dimension+((PH.getMvposY()==0)?2*Dimension:0);
                    field.getPointAt(PH.getMvposX(), PH.getMvposY()).setType(Point.empty);
                }
                if(g_score_time>0) g_score_time--;
                Update_Score(0);
                 control_takt -= Dimension;
                //takt "nulling"
            } // end if
            //Bonus activating
        
        if (field.getPointAt(PH.getMvposX(), PH.getMvposY()).IsFree()) {
            PH.Draw(g);
        } else {
            Python_Head.stopped = true;
        }
        //head drawing
        for (int j = 0; j < tail.size(); j++) {
            ((Python_Tail) tail.elementAt(j)).Draw(g);
        }
        //tail drawing
        field.Draw(g);
        //play field drawing
        if (grid) {
            paint_grid(g);
        }
        // grid drowing
        if (g_score_time>1){
            change+=dt/10.0f;
            g.setColor(100, (int)(change*1.3), 100);
            g.drawString(" + "+Integer.toString(score), score_posX-((score_posX+Dimension<getWidth())?0:2*Dimension), score_posY-(int)change, 0);
        } else change-=change;
        //score near head_drawing
        repaint();
        } else Game_end(g);
    }
    
    
    
    public void Eat() {
        Python_Tail last = (Python_Tail) tail.lastElement();
        switch (last.Direct) {
            case RIGHT:
                tail.addElement(new Python_Tail((last.getMvposX() - 1), last.getMvposY(), last.Direct));
                break;
            case LEFT:
                tail.addElement(new Python_Tail(last.getMvposX() + 1, last.getMvposY(), last.Direct));
                break;
            case DOWN:
                tail.addElement(new Python_Tail(last.getMvposX(), last.getMvposY() - 1, last.Direct));
                break;
            case UP:
                tail.addElement(new Python_Tail(last.getMvposX(), last.getMvposY() + 1, last.Direct));
                break;
        }
        field.UpdateField();
    }
        
    public void Update_Score(int addition_score){
        Player_score+=speed/40+addition_score;
    }
    
    public void TailElDel()
    {
        int lasti= speed/30 + rand.nextInt(speed/50);
        for(int i=0; i<lasti; i++)
        if (tail.size() > min_size) {
                    field.getPointAt(((Python_Tail)tail.lastElement()).getMvposX(), ((Python_Tail)tail.lastElement()).getMvposY()).setIsFree(true);
                    tail.removeElement(tail.lastElement());
                }
    }
    
    public void ExtraApples(){
        for(int i=0; i<random_10+5; i++)
        field.BonusAppear(Point.apple);
    }
    
    public void BonusActivate(int type) {
        switch (type) {
            case Point.apple:
                eaten = true;
                break;
            case Point.faster:
                speed += 40;
                break;
            case Point.lower:
                if (speed>40) speed-=20;
                break;
            case Point.del:
                TailElDel();
                break;
            case Point.extra_apples:
                ExtraApples();
                break;
        }
        SetScore(type);
        g_score_time=5;
        change=0;
        Update_Score(score);
    }
    
    public void SetScore(int type){
        switch(type)
        {
            case Point.apple:
                score=50;
                break;
            case Point.faster:
                score=250;
                break;
            case Point.lower:
                score=400;
                break;
            case Point.del:
                score=500;
                break;
            case Point.extra_apples:
                score=350;
                break;
        }
        
    } 
    public void Game_end(Graphics g){ 
        g.drawString(Integer.toString(Player_score)+" Points you've got)))", 15 , getHeight()+20, 0);
    }
    
    public void keyPressed(int keyCode) {
        int act = getGameAction(keyCode);
        switch (act) {
            case GAME_A:
                grid = !grid;
                repaint();
                break;
                
            case DOWN:
                if ((PH.Direct != act) && (PH.Direct_NOW != UP) && (PH.Direct != UP)) {
                    if (PH.Direct == RIGHT) {
                        PH.Change_Direct_right(act);
                    } else {
                        PH.Change_Direct_left(act);
                    }
                }
                break;


            case UP:
                if ((PH.Direct != act) && (PH.Direct_NOW != DOWN) && (PH.Direct != DOWN)) {
                    if (PH.Direct == LEFT) {
                        PH.Change_Direct_right(act);
                    } else {
                        PH.Change_Direct_left(act);
                    }
                }
                break;

            case RIGHT:
                if ((PH.Direct != act) && (PH.Direct_NOW != LEFT) && (PH.Direct != LEFT)) {
                    if (PH.Direct == UP) {
                        PH.Change_Direct_right(act);
                    } else {
                        PH.Change_Direct_left(act);
                    }
                }
                break;


            case LEFT:
                if ((PH.Direct != act) && (PH.Direct_NOW != RIGHT) && (PH.Direct != RIGHT)) {
                    if (PH.Direct == DOWN) {
                        PH.Change_Direct_right(act);
                    } else {
                        PH.Change_Direct_left(act);
                    }
                }
                break;
        }
    }
}
