package BlackJack;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random rand = new Random();
        int card1;
        int card2;
        int card;
        int total;
        String choice;

        card1 = rand.nextInt(10) + 1;
        card2 = rand.nextInt(10) + 1;
        total = card1 + card2;

        System.out.println("*** BLACKJACK ***");


        System.out.println("First cards: " + card1 + ", " + card2);
        System.out.println("Total: " + total);

        System.out.print("Do you want another card? (y/n): ");
        choice = scnr.next();

        while (choice.equals("y")) {
            card = rand.nextInt(10) + 1;
            total = total + card;

            System.out.println("Card: " + card);
            System.out.println("Total: " + total);

            if (total > 21) {
                System.out.println("Busted (over 21!)");
                choice = "n";
                
            }
            else {
                System.out.print("Do you want another card? (y/n): ");
                choice = scnr.next();
                System.out.println("Game over you got " + total);
            }
            
        }
        scnr.close();
    }
}
