package RandomGuesser;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scnr = new Scanner(System.in);
        String playAgain = "y";

        while (playAgain.equals("y")) {
            NumberGuesser guesser = new RandomNumberGuesser(1, 100);
            System.out.println("\n***** Welcome to the Random Number Guesser! *****\n");
            Thread.sleep(500);
            System.out.println("To start, think of a number between 1 and 100...");
            Thread.sleep(1500); //This is added to give the user time to think of a number

            String response = "";
            while (!response.equals("c")) {
                Thread.sleep(1000); //this delay is added to make it seem like it's "thinking" between numbers
                System.out.print("Is your number " + guesser.getCurrentGuess() + "? (h/l/c): ");
                response = scnr.next();

                if (response.equals("h")) {
                    guesser.higher();
                } else if (response.equals("l")) {
                    guesser.lower();
                }
            }

            System.out.print("Great! Play again? (y/n): ");
            playAgain = scnr.next();
            scnr.close();
        }
    }
}
