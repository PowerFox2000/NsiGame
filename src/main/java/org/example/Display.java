package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Display extends JPanel {

    private final JFrame frame;
    private ArrayList<Enemy> enemies = new ArrayList<>();

    private int x = 5;
    private int y = 5;

    private final JLabel label = new JLabel("Score: 0");
    private final Set<Integer> pressedKeys = new HashSet<>();

    private final static ArrayList<String> MAP = new ArrayList<>();
    static {
        MAP.add("_o_o_");
        MAP.add("_o_o_");
        MAP.add("_____");
        MAP.add("o___o");
        MAP.add("_ooo_");
    }

    public Display() {
        this.setLayout(null);

        label.setBounds(20, 20, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.BLACK);
        this.add(label);

        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                pressedKeys.add(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                pressedKeys.remove(e.getKeyCode());
            }
        });

        frame = new JFrame("Tourette");
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setVisible(true);

        this.requestFocusInWindow();
    }

    public void updateMovement() {
        if (pressedKeys.contains(KeyEvent.VK_Z)) y -= 1;
        if (pressedKeys.contains(KeyEvent.VK_S)) y += 1;
        if (pressedKeys.contains(KeyEvent.VK_Q)) x -= 1;
        if (pressedKeys.contains(KeyEvent.VK_D)) x += 1;

        if (y < 0) y = 0;
        if (y > 75) y = 75;

        if (x < 0) x = 0;
        if (x > 115) x = 115;
    }

    public int getPlayerX() { return x; }
    public int getPlayerY() { return y; }

    public void UpdateDisplay(ArrayList<Enemy> enemies, int x, int y, int score) {
        this.enemies = enemies;
        this.x = x;
        this.y = y;

        label.setText("Score: " + score);
        repaint();
        updateMovement();
    }

    private void DrawEnemies(Graphics g) {
        g.setColor(Color.PINK);
        for (Enemy enemy : enemies) {
            if (!enemy.isAlive()) continue;
            g.fillRect(
                    enemy.getX() * 10 - 5,
                    enemy.getY() * 10 - 5,
                    10,
                    10
            );
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.GREEN);
        g.fillRect(0, 0, getWidth(), getHeight());

        DrawEnemies(g);

        g.setColor(Color.ORANGE);
        g.fillRect(
                x * 10 - 25,
                y * 10 - 25,
                50,
                50
        );

        g.setColor(Color.BLUE);
        for (int tY = 0; tY < 5; tY++) {
            for (int tX = 0; tX < 5; tX++) {
                char ch = MAP.get(tY).charAt(tX);
                String letter = String.valueOf(ch);
                if (letter.equals("o")) {
                    g.fillRect(tX * 10 + (x * 10 - 25), tY * 10 + (y * 10 - 25), 10, 10);
                }
            }
        }
    }
}
