/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Python;

import java.util.Random;
import javax.microedition.lcdui.*;

/**
 *
 * @author Devastator
 */
public class Field {

    private Point points[][];
    //Points array

    public int getSizeX() {
        return points.length - 1;
    }

    public int getSizeY() {
        return points[0].length - 1;
    }

    public Field(int sizeX, int sizeY, int Dimension) {
        points = new Point[sizeX + 1][sizeY];
        for (int i = 0; i < sizeX + 1; i++) {
            for (int j = 0; j < sizeY; j++) {
                points[i][j] = new Point(Dimension * i, Dimension * j);
            }
        }
    }

    public void BonusAppear(int type) {
        Random rand = Python_Draw.rand;
        first:
        {
            int i = rand.nextInt(points.length - 1);
            int j = rand.nextInt(points[0].length - 1);
            if (points[i][j].IsFree() && points[i][j].getType() == Point.empty) {
                points[i][j].setType(type);
            } else {
                break first;
            }
        }
        this.UpdateField();
    }

    public void ClearField() {
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points[i].length; j++) {
                points[i][j].setType(Point.empty);
                points[i][j].setIsFree(true);
                points[i][j].UpdatePoint();
            }
        }
    }

    public void UpdateField() {
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points[i].length; j++) {
                points[i][j].UpdatePoint();
            }
        }
    }

    public void SetPointType(int i, int j, int type) {
        points[i][j].setType(type);
        points[i][j].UpdatePoint();
    }

    public Point getNextPoint(int i, int j, int Direct) {
        switch (Direct) {
            case Canvas.RIGHT:
                return (i >= points.length) ? points[i + 1][j] : points[0][j];
            case Canvas.LEFT:
                return (i < 0) ? points[i - 1][j] : points[points.length - 1][j];
            case Canvas.UP:
                return (j < 0) ? points[i][j - 1] : points[i][points[0].length - 1];
            case Canvas.DOWN:
                return (j >= points.length) ? points[i][j + 1] : points[i][0];
        }
        return points[i][j];

    }

    public Point getPointAt(int i, int j) {
        try {
            return points[i][j];
        } catch (ArrayIndexOutOfBoundsException er) {
            System.out.println("recorsive!!!");
            Python_Draw.tail.removeElement(Python_Draw.tail.lastElement());
            Python_Draw.eaten = true;
        }
        return null;
    }

    public void Draw(Graphics g) {
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points[i].length; j++) {
                points[i][j].Draw(g);
            }
        }
    }
}

class Point {

    public final static int empty = 0;
    public final static int apple = 1;
    public final static int lower = 2;
    public final static int faster = 3;
    public final static int del = 4;
    public final static int extra_apples = 5;
    //types
    private Image img;
    //image of Point
    private final int X;
    private final int Y;
    //coordinates
    private int type = 0;
    private boolean Free = true;
    //params

    public void setType(int type) {
        this.type = type;
    }

    public int getX() {
        return X;
    }

    public int getY() {
        return Y;
    }

    public int getType() {
        return type;
    }

    public Point(int x, int y) {
        this.X = x;
        this.Y = y;
        this.type = empty;
    }

    public void Draw(Graphics g) {
        int dim = Python_Draw.Dimension;
//        g.setColor(140, 0, 140);
//        g.drawRect(X, X, dim, dim);
//        g.setColor(200, 200, 200);
//        g.fillRect(X, Y, dim, dim);
        int indent;
        if (this.type == apple) {
            indent = 3;
        } else {
            indent = 0;
        }
        if (img != null) {
            g.drawImage(img, X + indent, Y, 0);
        }
    }

    public void UpdatePoint() {
        UpdatePointGraphics();
    }

    private void UpdatePointGraphics() {
        switch (this.type) {
            case empty:
                img = null;
                break;
            case apple:
                img = Python_Draw.apple;
                break;
            case faster:
                img = Python_Draw.inc;
                break;
            case lower:
                img = Python_Draw.dec;
                break;
            case del:
                img = Python_Draw.del;
                break;
            case extra_apples:
                img = Python_Draw.extra_apples;
                break;
        }
    }

    public boolean IsFree() {
        return Free;
    }

    public void setIsFree(boolean isFree) {
        this.Free = isFree;
    }
}