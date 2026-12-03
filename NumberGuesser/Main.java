package NumberGuesser;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        String playAgain = "y";

        while (playAgain.equals("y")) {
            playOneGame(scnr);
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = scnr.next();
        }
    }

    public static void playOneGame(Scanner scnr) {
        NumberGuesser guesser = new NumberGuesser(1, 100);
        String response = "";

        System.out.println("Think of a number between 1 and 100.");
        

        while (!response.equals("c")) {
            System.out.print("Is your number " + guesser.getCurrentGuess() + "? (h/l/c): ");
            response = scnr.next();

            if (response.equals("h")) {
                guesser.higher();
            }
            else if (response.equals("l")) {
                guesser.lower();
            }
        }
    }
}
