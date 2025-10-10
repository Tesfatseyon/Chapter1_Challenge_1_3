import java.util.Random;
import java.util.Scanner;

public class Chapter1_Challenge_1_3 {

    public static void main(String[] args) {
        // 1. Sets the player's starting health to 100.
        int health = 100;

        // Create Random and Scanner objects for use in the game
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        // 2. Uses a for loop to simulate 5 rooms.
        for (int roomNumber = 1; roomNumber <= 5; roomNumber++) {
            System.out.println("Entering room " + roomNumber + "...");

            // 3. In each room, generate a random number between 1 and 3.
            int event = rand.nextInt(3) + 1; // Generates a random number from 1 to 3

            // 5. Use a switch statement to handle the random event.
            switch (event) {
                case 1: // A trap!
                    health -= 20;
                    System.out.println("A trap sprung! Health is now " + health + ".");
                    break;

                case 2: // A healing potion!
                    health += 15;
                    // Ensure health doesn't exceed 100
                    if (health > 100) {
                        health = 100;
                        System.out.println("You found a healing potion! Health is now " + health + " -> capped to 100.");
                    } else {
                         System.out.println("You found a healing potion! Health is now " + health + ".");
                    }
                    break;

                case 3: // A monster!
                    System.out.println("A monster appears! Guess a number (1-5) to defeat it:");
                    int monsterNumber = rand.nextInt(5) + 1; // Random number between 1 and 5
                    int guess;
                    //  Use a do-while loop to keep asking until they guess the randomly generated number.
                    do {
                        System.out.print("Guess a number (1-5): ");
                        guess = scanner.nextInt();
                        if (guess != monsterNumber) {
                            System.out.println("Wrong! Try again:");
                        }
                    } while (guess != monsterNumber);
                    System.out.println("You defeated the monster!");
                    break;
            }

            // 6. If the player's health reaches 0 or below at any point, use a break statement to exit the loop early
            if (health <= 0) {
                System.out.println("You have been defeated in room " + roomNumber + ".");
                break; // Exit the loop early
            }
        }

        // 7. If the player completes all 5 rooms, announce their victory and final health.
        if (health > 0) {
            System.out.println("You cleared the dungeon! Victorious with " + health + " health!");
        }
        scanner.close(); // Close the scanner
    }
}
