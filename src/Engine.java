import java.util.Random;
import java.util.Scanner;

public class Engine {

    private static final String developer = "ShaddyCode";
    private static final String author = "Shadrack";
    private static final String company = "CodvedaTechnologies";
    private static int numberOfAttempts = 5;

    public static void main(String[] agrs) {
        Scanner scanner = new Scanner(System.in);

        int dice = generateNumber();
        System.out.println("\n*********** Dice Engine: **********" +
                "\n--- A game of dice from which the player needs to guess the number the dice landed on from the range 1 - 12.  -----" +
                "\n************");


        while(numberOfAttempts > 0) {
            int guess;

                System.out.println("Number Of Attempts Available "  + numberOfAttempts);



                System.out.println("Guess the number the dice landed on? ");
                System.out.println("Enter Guess: ");
                while(true) {
                    if (!scanner.hasNextInt()) {
                        System.out.println("\nInvalid input, Please enter a number. \nTry Again" + "\nAnswer: ");
                        // discard the invalid input
                        scanner.next();
                    }
                    else{
                        guess = scanner.nextInt();
                        break;
                    }
                }

                if (guess == dice) {
                    System.out.println("Correct, Win!!" + "\nDice: " + dice + "\nGuess:" + guess);
                    break;
                }
                else if (guess < dice) {
                    System.out.println("\nToo low, Try again");

                    numberOfAttempts--;
                }
                else {
                    System.out.println("\nToo high, Try Again");

                    numberOfAttempts--;
                }
        }

        if (numberOfAttempts == 0) {
            System.out.println("\n\nGame Over.");
        }

        System.out.println(
                "\nThank you for playing DICE ENGINE, See YOU Next TIME." +
                "" +
                "\n\nDeveloper: " + developer +
                "\nDirector: "  + author +
                "\nBrought to you by " + company);

    }

    public static int generateNumber() {
       Random randomNumber = new Random();

        /** we pass the random generated number to roll.
         * the number that are being genrated are within bounds,
         * they cannot exceed 10 and the start position would be 0 if I didn't add the + 1;
         */
       int roll = randomNumber.nextInt(12) + 1;
       return roll;
    }
}
