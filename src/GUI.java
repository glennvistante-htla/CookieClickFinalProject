import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI implements ActionListener {
    JFrame frame; //It's a window
    JPanel panel;
    JPanel panel2;
    JPanel panel3;
    JPanel fillerPanel;
    JLabel label;
    JLabel cost1;
    JLabel cost2;
    JLabel cost3;
    JLabel cost4;
    JLabel cost5;
    JButton cookieButton;
    JButton upgradeButton1;
    JButton upgradeButton2;
    JButton upgradeButton3;
    JButton upgradeButton4;
    JButton upgradeButton5;
    Game game;
    ActionListener guiUpdate;
    Timer updateTimer;
    int counter = 0;

    public GUI() {
        this.game = new Game();
        frame = new JFrame("COOKIE CLICKER!");
        panel = new JPanel();
        panel2 = new JPanel();
        panel3 = new JPanel();
        fillerPanel = new JPanel();
        label = new JLabel("Welcome to Cookie Clicker.");
        cost1 = new JLabel("Upgrade Cost: " + game.upgrade1Cost);
        cost2 = new JLabel("Upgrade Cost: " + game.upgrade2Cost);
        cost3 = new JLabel("Upgrade Cost: " + game.upgrade3Cost);
        cost4 = new JLabel("Upgrade Cost: " + game.upgrade4Cost);
        cost5 = new JLabel("Upgrade Cost: " + game.upgrade5Cost);
        cookieButton = new JButton("COOKIE");
        cookieButton.setBackground(Color.RED);

        upgradeButton1 = new JButton("MOUSE CLICK");
        upgradeButton1.setBackground(Color.ORANGE);
        cookieButton.addActionListener(this);
        upgradeButton1.addActionListener(e -> {
            game.buyUpgrade1();
        });
        upgradeButton2 = new JButton("A CHEF");
        upgradeButton2.setBackground(Color.YELLOW);
        cookieButton.addActionListener(this);
        upgradeButton2.addActionListener(e -> {
            game.buyUpgrade2();
        });
        upgradeButton3 = new JButton("MEGA MOUSE");
        upgradeButton3.setBackground(Color.GRAY);
        cookieButton.addActionListener(this);
        upgradeButton3.addActionListener(e ->{
            game.buyUpgrade3();
        });
        upgradeButton4 = new JButton("WRITING BOOK");
        upgradeButton4.setBackground(Color.CYAN);
        cookieButton.addActionListener(this);
        upgradeButton4.addActionListener(e -> {
            game.buyUpgrade4();
        });
        upgradeButton5 = new JButton("SKETCHBOOK");
        upgradeButton5.setBackground(Color.GREEN);
        cookieButton.addActionListener(this);
        upgradeButton5.addActionListener(e ->{
            game.buyUpgrade5();
        });
        guiUpdate = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(" Cookies: " + game.cookieCounter);
                cost1.setText("Upgrade Cost: " + game.upgrade1Cost);
                cost2.setText("Upgrade Cost: " + game.upgrade2Cost);
                cost3.setText("Upgrade Cost: " + game.upgrade3Cost);
                cost4.setText("Upgrade Cost: " + game.upgrade4Cost);
                cost5.setText("Upgrade Cost: " + game.upgrade5Cost);
            }
        };
        updateTimer = new Timer(500, guiUpdate);
        updateTimer.start();
        //first need to add the label to the panel
        panel.add(cookieButton);
        panel.add(upgradeButton1);
        panel.add(upgradeButton2);
        panel.add(upgradeButton3);
        panel.add(upgradeButton4);
        panel.add(upgradeButton5);
        //each element needs to be added to our panel after creation.
        panel.add(label);
        panel.add(cost1);
        panel.add(cost2);
        panel.add(cost3);
        panel.add(cost4);
        panel.add(cost5);
        panel.setSize(1000,800 );
        panel2.setSize(400, 100);
        frame.setSize(1000, 1000);

        fillerPanel.setSize(400, 400);
        fillerPanel.setBackground(Color.PINK);
        panel.setBackground(Color.PINK);

        panel.setLayout(new GridLayout(2,1));
        //next, we add the panel to the frame
        frame.add(panel);
        frame.add(panel2);
        frame.add(fillerPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        game.click();
        label.setText(" Cookies: " + game.cookieCounter);
    }
}

/*
TODO:
Change the button colors. (Figure it out)
Add more upgrades (You'll need to change your grid)
5-10 upgrades
They need to be unique and do different things.
 */


