package Lab521;

import java.util.Scanner;

public class StringReverser {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        String userInput = scnr.nextLine();

        while (!userInput.equals("Quit") &&
                !userInput.equals("quit") &&
                !userInput.equals("q")) {

            for (int i = userInput.length() - 1; i >= 0; i--) {
                System.out.print(userInput.charAt(i));
            }

            System.out.println();
            userInput = scnr.nextLine();
        }
    }
}

