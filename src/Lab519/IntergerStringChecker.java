package Lab519;

import java.util.Scanner;

public class IntegerStringChecker {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        String userString;
        // Add more variables as needed

        userString = scnr.next();
        boolean allDigits = true;

        for (int i = 0; i < userString.length(); i++) {
            if (!Character.isDigit(userString.charAt(i))) {
                allDigits = false;
            }
        }

        if (allDigits) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
