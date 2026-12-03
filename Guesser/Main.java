package Guesser;

import java.util.Scanner;

public class Main {
    static Scanner scnr = new Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain = true;
        while (playAgain) {
            playOneGame();
            playAgain = shouldPlayAgain();
        }
    }

    public static void playOneGame() {
        int low = 1;
        int high = 100;
        int guess;
        int guesses = 1; 
        char response;

        System.out.println("*** Number Guesser ***");
        System.out.println("Think of a number between 1 to 100.");

        guess = getMidpoint(low, high);
        response = getUserResponseToGuess(guess);

        while (response != 'c') {
            if (response == 'h') {
                low = guess + 1;
                guesses ++;
            }
            else if (response == 'l') {
                high = guess - 1;
                guesses ++;
            }
            guess = getMidpoint(low, high);
            response = getUserResponseToGuess(guess);
        }
        System.out.println("Your number was guessed correctly in " + guesses + " guesses.");
    }

    public static boolean shouldPlayAgain() {
        System.out.print("Play again? (y/n): ");
        char answer = scnr.next().charAt(0);
        return answer == 'y';
    }

    public static char getUserResponseToGuess(int guess) {
        System.out.print("Is it " + guess + "? (h/l/c): ");
        char response = scnr.next().charAt(0);

        while (response != 'h' && response != 'l' && response != 'c') {
            System.out.print("Please enter h, l, or c: ");
            response = scnr.next().charAt(0);
        }
        return response;
    }

    public static int getMidpoint(int low, int high) {
        return (low + high) / 2;
    }
}
