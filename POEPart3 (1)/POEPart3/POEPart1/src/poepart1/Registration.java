package poepart1;

import java.util.Scanner;

class Registration {
    String name;
    String surname;
    String username = "kyl_1";           // default for test
    String password = "Ch&&sec@ke99!";   // default for test
    String cellphone_number;

    public void UserDetails() {

        Scanner scan = new Scanner(System.in);

        // prompt user to enter name 
        System.out.println("Please enter your name:");
        name = scan.nextLine();

        // prompt user to enter surname 
        System.out.println("Please enter your surname:");
        surname = scan.nextLine();

        // prompt user to enter username 
        do {
            System.out.println("Please enter your username:");
            username = scan.nextLine();
        } while (!checkUsername(username));

        // prompt user to enter password 
        do {
            System.out.println("Please enter your password:");
            password = scan.nextLine();
        } while (!checkPassword(password));

        // prompt user to enter cellphone number 
        do {
            System.out.println("Please enter your cellphone number:");
            cellphone_number = scan.nextLine();
        } while (!checkPhoneNumber(cellphone_number));

        // NOTE: no login call here – login is handled in main
    }

    public boolean checkUsername(String username) {
        // username must have an underscore(_) and be no longer than five characters
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured");
            return true;
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
            return false;
        }
    }

    public boolean checkPassword(String password) {
    // Remove spaces just in case
    password = password.trim();

    boolean hasMinLength = password.length() >= 8;
    boolean hasUppercase = false;
    boolean hasDigit = false;
    boolean hasSpecialCharacters = false;

    // Go through each character and check its type
    for (int i = 0; i < password.length(); i++) {
        char ch = password.charAt(i);

        if (Character.isUpperCase(ch)) {
            hasUppercase = true;
        } else if (Character.isDigit(ch)) {
            hasDigit = true;
        } else if (!Character.isLetterOrDigit(ch)) {
            // anything that is not a letter or digit counts as special
            hasSpecialCharacters = true;
        }
    }

    // Debug (you can remove these prints once you’re happy)
    System.out.println("DEBUG password = '" + password + "'");
    System.out.println(" length ok: " + hasMinLength);
    System.out.println(" uppercase: " + hasUppercase);
    System.out.println(" digit:     " + hasDigit);
    System.out.println(" special:   " + hasSpecialCharacters);

    if (hasMinLength && hasDigit && hasUppercase && hasSpecialCharacters) {
        System.out.println("Password successfully captured");
        return true;
    } else {
        System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        return false;
    }
}
    
    public boolean checkPhoneNumber(String phoneNumber) {
        // contains country code
        boolean countryCode = phoneNumber.startsWith("+27");

        // contains 9 digits after +27
        boolean hasDigits = phoneNumber.matches("\\+27\\d{9}");

        // max length 12 chars (+27 + 9 digits)
        boolean hasMinLength = phoneNumber.length() <= 12;

        if (countryCode && hasDigits && hasMinLength) {
            System.out.println("Cell phone number successfully captured");
            return true;
        } else {
            System.out.println("Phone number did not meet the conditions. The cell phone number must contain international country code followed by the number, which is no more than ten characters long.");
            return false;
        }
    }
}