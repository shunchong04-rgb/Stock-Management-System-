package sms;

import java.util.Scanner;

public class UserInfo {
    private String name;
    private String userID;

    // Prompts the user to enter full name.
    public void getName(Scanner sc) {
        System.out.print("Please enter your full name: ");
        String input = sc.nextLine().trim();
        this.name = input;
        // Generate user ID
        if (containsSpace(input)) {
            this.userID = generateUserID(input);
        } else {
            this.userID = "guest";
        }
    }

    // Check if the name entered contains space(s).
    private boolean containsSpace(String name) {
        return name.contains(" ");
    }

    private String generateUserID(String fullName) {
        String[] parts = fullName.trim().split("\\s+");
        char firstInitial = Character.toUpperCase(parts[0].charAt(0));
        String surname = parts[parts.length - 1];
        surname = Character.toUpperCase(surname.charAt(0)) + surname.substring(1);
        return firstInitial + surname;
    }

    public String getName() {
        return name;
    }

    public String getUserID() {
        return userID;
    }
}
