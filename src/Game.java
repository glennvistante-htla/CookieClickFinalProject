import java.util.Timer;
import java.util.TimerTask;

public class Game {
    protected int cookieCounter;
    private int cookiesPerClick;
    private int cookiesPerSecond;
    protected int upgrade1Cost;
    protected int upgrade2Cost;
    protected int upgrade3Cost;
    protected int upgrade4Cost;
    protected int upgrade5Cost;


    public Game() {
        this.cookieCounter = 0;
        this.cookiesPerClick = 1;
        this.cookiesPerSecond = 0;
        this.upgrade1Cost = 5;
        this.upgrade2Cost = 100;
        this.upgrade3Cost = 1000;
        this.upgrade4Cost = 15000;
        this.upgrade5Cost = 100000;

        Timer timer = new Timer();
        TimerTask slow = new TimerTask() {

            @Override
            public void run() {
                slowCookie();
            }
        };
        timer.schedule(slow, 0, 1000);

    }


    public void slowCookie() {
        this.cookieCounter+=cookiesPerSecond;
    }


    public void click() {
        cookieCounter+=cookiesPerClick;
    }
    public void fastCookie() {

    }

    public void buyUpgrade1() {
        if (cookieCounter >= upgrade1Cost) {
            cookieCounter -= upgrade1Cost;
            cookiesPerClick++;
            upgrade1Cost += cookiesPerClick;
        }

    }

    public void buyUpgrade2() {
        if (cookieCounter >= upgrade2Cost) {
            cookieCounter -= upgrade2Cost;
            cookiesPerSecond++;
            upgrade2Cost += cookiesPerSecond;
        }
    }
    public void buyUpgrade3() {
        if (cookieCounter >= upgrade3Cost) {
            cookieCounter -= upgrade3Cost;
            cookiesPerClick = cookiesPerClick*2;
            upgrade3Cost += cookiesPerClick;
        }
    }
    public void buyUpgrade4() {
        if (cookieCounter >= upgrade4Cost) {
            cookieCounter -= upgrade4Cost;
            cookiesPerSecond = cookiesPerClick*3;
            upgrade4Cost += cookiesPerClick;
        }
    }
    public void buyUpgrade5() {
        if (cookieCounter >= upgrade5Cost) {
            cookieCounter -= upgrade5Cost;
            cookiesPerClick = cookiesPerClick*5;
            upgrade5Cost += cookiesPerClick;
        }
    }
}
