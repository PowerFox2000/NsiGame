package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        int playerX = 30;
        int playerY = 30;

        int score = 0;

        ArrayList<Enemy> enemies = new ArrayList<>();

        for (int i = 0; i < 250; i++) {
            enemies.add(new Enemy());
        }

        Display display = new Display();

        while (true) {
            Thread.sleep(20);
            playerX = display.getPlayerX();
            playerY = display.getPlayerY();
            for (Enemy enemy : enemies) {
                if (enemy.updatePosition(playerX, playerY)) {
                    score ++;
                }
            }
            display.UpdateDisplay(enemies, playerX, playerY, score);
        }

    }


}