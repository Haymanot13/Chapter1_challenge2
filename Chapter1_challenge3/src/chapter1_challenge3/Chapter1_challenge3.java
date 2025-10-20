import java.util.Random;
import java.util.Scanner;

public class Chapter1_challenge3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int health = 100;
        boolean defeated = false;

        for (int room = 1; room <= 5; room++) {
            System.out.println("\nEntering room " + room + "...");
            int event = rand.nextInt(3) + 1;

            switch (event) {
                case 1 -> {
                    System.out.println("A trap sprung! You lose 20 health.");
                    health -= 20;
                }
                case 2 -> {
                    System.out.println("You found a healing potion! You gain 15 health.");
                    health += 15;
                    if (health > 100) health = 100;
                }
                case 3 -> {
                    System.out.println("A monster appears!");
                    int monsterNum = rand.nextInt(5) + 1;
                    int guess;
                    do {
                        System.out.print("Guess a number (1-5): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Please enter a valid number (1-5): ");
                            sc.next(); // Clear invalid input
                        }
                        guess = sc.nextInt();
                        if (guess < 1 || guess > 5) {
                            System.out.println("Number must be between 1 and 5.");
                        }
                    } while (guess != monsterNum);
                    System.out.println("You defeated the monster!");
                }
            }

            System.out.println("Health is now: " + health);

            if (health <= 0) {
                System.out.println("You have been defeated in room " + room + ".");
                defeated = true;
                break;
            }
        }

        if (!defeated) {
            System.out.println("\nYou cleared the dungeon! Victorious with " + health + " health!");
        }

        sc.close(); // Good practice to close the Scanner
    }
}
