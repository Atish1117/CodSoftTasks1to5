import java.util.Scanner;

public class Task1NumberGame {
    public static void numberguessing() {

        Scanner sc = new Scanner(System.in);
        int random, user, attempts;
        int strt, end;
        int maxTries = 7;
        int totalScore = 0;
        int roundsWon = 0;
        char playAgain;

        do {
            do {
                System.out.print("Enter start of range: ");
                strt = sc.nextInt();
                System.out.print("Enter end of range: ");
                end = sc.nextInt();

                if ((end - strt) < maxTries || (end - strt) < 10) {
                    System.out.println("Invalid range! The difference must be at least " + Math.max(10, maxTries) + ". Try again.");
                }

            } while ((end - strt) < maxTries || (end - strt) < 10);

            random = strt + (int)(Math.random() * (end - strt + 1));
            attempts = 0;
            boolean guessed = false;

            System.out.println("\nGuess the number between " + strt + " and " + end + "!");
            System.out.println("You have " + maxTries + " attempts.");

            while (attempts < maxTries) {
                System.out.print("Enter your guess: ");
                user = sc.nextInt();
                attempts++;

                if (user == random) {
                    System.out.println("Correct! You got it in " + attempts + " attempt(s).");
                    guessed = true;
                    roundsWon++;
                    int roundScore = (maxTries - attempts + 1) * 10;
                    totalScore += roundScore;
                    System.out.println("Round score: " + roundScore);
                    break;
                } else if (user < random) {
                    System.out.println("Too low! " + (maxTries - attempts) + " attempt(s) left.");
                } else {
                    System.out.println("Too high! " + (maxTries - attempts) + " attempt(s) left.");
                }
            }

            if (!guessed) {
                System.out.println("Out of attempts! The number was: " + random);
            }

            System.out.println("\nTotal Score: " + totalScore + " | Rounds Won: " + roundsWon);

            System.out.print("Play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("Final Score : " + totalScore);
        System.out.println("Rounds Won  : " + roundsWon);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}