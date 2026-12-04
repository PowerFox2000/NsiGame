package org.example;

import java.util.Random;

public class Enemy {

    private Random random = new Random();

    private int x = random.nextInt(10,110);
    private int y = random.nextInt(10,70);

    private int dx = random.nextInt(2);
    private int dy = random.nextInt(2);

    private boolean alive = true;

    public Enemy() {
    }

    public boolean updatePosition(int px, int py) {
        if (!alive) return false;

        int bufferX = 1;
        int bufferY = 1;

        if (dx == 0) bufferX = -1;
        if (dy == 0) bufferY = -1;

        x += bufferX;
        y += bufferY;


        if (x + bufferX <= -1) {
            dx = 1;
        }
        if (x + bufferX >= 118) {
            dx = 0;
        }
        if (y + bufferY <= -1) {
            dy = 1;
        }
        if (y + bufferY >= 78) {
            dy = 0;
        }

        if ((px-2 < x && px+2 > x) && (py-2 < y && py+2 > y)) {
            alive = false;
            return true;
        }
        return false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public boolean isAlive() {
        return alive;
    }
}
