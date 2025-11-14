import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Player hero = new Player();
        Monster monster = new Monster();
        Treasure treasure = new Treasure();
        Hole hole = new Hole();
        Scanner sc = new Scanner(System.in);

        hero.image(" P ");
        monster.image(" E ");
        treasure.image(" T ");
        hole.image(" O ");

        int personX = 0;
        int personY = 0;

        int damage = 0;
        int size = 0;

        System.out.println("Choose difficult from 1 to 4");
        int difficult = sc.nextInt();
        int numMonsters = 0;
        switch (difficult) {
            case 1 -> {
                size = 5;
                numMonsters = 5;
                personX = 2;
                personY = 2;
                damage = 2;
            }
            case 2 -> {
                size = 7;
                numMonsters = 9;
                personX = 3;
                personY = 3;
                damage = 3;
            }
            case 3 -> {
                size = 9;
                numMonsters = 21;
                personX = 4;
                personY = 4;
                damage = 4;
            }
            case 4 -> {
                size = 11;
                numMonsters = 31;
                personX = 5;
                personY = 5;
                damage = 5;
            }
            default -> {
                System.out.println("Unknown difficult!");
            }
        }

        String[][] board = new String[size][size];
        String[][] objects = new String[size][size];

        boolean running = true;

        for (int y = 1; y <= size; y++) {
            for (int x = 1; x <= size; x++) {
                board[y - 1][x - 1] = " * ";
                objects[y - 1][x - 1] = " * ";
            }
        }

        for (int i = 0; i <= numMonsters; i++) {
            objects[random.nextInt(size - 1)][random.nextInt(size - 1)] = monster.image;
        }

        hero.position(personX, personY);

        objects[random.nextInt(size - 1)][random.nextInt(size - 1)] = treasure.image;
        while (running) {
            System.out.println("Your position is x: " + (personX + 1) + ", y: " + (personY + 1));
            System.out.println("Your hp is " + hero.hp + "\n");

            for (int y = 1; y <= size; y++) {
                for (int x = 1; x <= size; x++) {
                    if (!board[y - 1][x - 1].equals(monster.image) && !board[y - 1][x - 1].equals(treasure.image)) {
                        board[y - 1][x - 1] = " * ";
                    }
                    if (objects[y - 1][x - 1].equals(hole.image)) {
                        board[y - 1][x - 1] = hole.image;
                    }
                }
            }
            board[personY][personX] = hero.image;

            for (String[] raw : board) {
                for (String col : raw) {
                    System.out.print(col);
                }
                System.out.println();
            }
            System.out.println();
            System.out.println("Where will you go?");
            String move = sc.next();
            switch (move) {
                case "w" -> {
                    if (personY == 0) {
                        System.out.println("You can't go into the wall\n");
                    }
                    else {
                        hero.position(personX, personY--);
                    }
                }
                case "s" -> {
                    if (personY == size - 1) {
                        System.out.println("You can't go into the wall\n");
                    }
                    else {
                        hero.position(personX, personY++);
                    }
                }
                case "a" -> {
                    if (personX == 0) {
                        System.out.println("You can't go into the wall\n");
                    }
                    else {
                        hero.position(personX--, personY);
                    }
                }
                case "d" -> {
                    if (personX == size - 1) {
                        System.out.println("You can't go into the wall\n");
                    }
                    else {
                        hero.position(personX++, personY);
                    }
                }
                case "m" -> {
                    if (objects[personY][personX].equals(monster.image)) {
                        numMonsters--;
                        hero.damage(damage);
                        objects[personY][personX] = hole.image;
                        if (hero.hp <= 0) {
                            System.out.println("You lost all your hp!\nGame Over!");
                            running = false;
                        }
                        else {
                            System.out.println("You were attacked by monster\nYou lost " + damage + " hp");
                        }
                    }
                    else if (objects[personY][personX].equals(treasure.image)) {
                        System.out.println("You found treasure!\nVictory!");
                        running = false;
                    }
                    else {
                        objects[personY][personX] = hole.image;
                        System.out.println("Nothing found!");
                    }
                }
                case null, default -> System.out.println("Unknown command\n");
            }
        }
        sc.close();
    }
}