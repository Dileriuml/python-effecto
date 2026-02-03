/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Python;

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;

/**
 * @author Devastator
 */
public class Python extends MIDlet implements CommandListener {
    private Command nextPage;
    private Command gotoGame;
    private Command gotoHelp;
    private Command restart;
    private Command exitMidlet;
    private Display CurDisplay;
    
    
    
    Help Help_form ;

    public Python() {
        nextPage = new Command("Следующая", Command.ITEM, 1);
        gotoGame = new Command("Начать игру", Command.SCREEN, 1);
        restart = new Command("Новая игра", Command.STOP, 1);
        gotoHelp = new Command("Справка", Command.HELP, 1);
        exitMidlet = new Command("Выход", Command.EXIT, 1);
        CurDisplay= Display.getDisplay(this);
    }
    
    public void startApp() {
        Help_form = new Help();
        Help_form.addCommand(nextPage);
        Help_form.addCommand(gotoGame);
        Help_form.setCommandListener(this);
        CurDisplay.setCurrent(Help_form);
    }

    public void pauseApp() {
    }

    public void destroyApp(boolean unconditional) {
    }

    public void commandAction(Command c, Displayable s) {
        if (c == exitMidlet) {
            destroyApp(false);
            notifyDestroyed();
        }
        if (c == gotoGame){
            Python_Draw dr;
            dr = new Python_Draw();
            dr.setFullScreenMode(true);
            dr.addCommand(exitMidlet);
            dr.addCommand(restart);
            dr.setCommandListener(this);
            CurDisplay.setCurrent(dr);
        }
        
        if (c == restart)
        {
            destroyApp(true);
            startApp();
        }
        
        if (c == gotoHelp)
        {
            Help_form.addCommand(nextPage);
            Help_form.addCommand(gotoGame);
            Help_form.setCommandListener(this);
            CurDisplay.setCurrent(Help_form);
        }
        
        if (c == nextPage){
            Help_form.switch_page();
        }
    }
}