package poepart1;

import java.util.Scanner;

public class login {

    Registration register;

    public login(Registration register) {
        this.register = register;
    }

    public void log() {
        Scanner scan = new Scanner(System.in);
        String loginUsername;
        String loginPassword;
        boolean success;

        do {
            System.out.println("Enter Username");
            loginUsername = scan.nextLine();

            System.out.println("Enter Password");
            loginPassword = scan.nextLine();

            success = checkUserDetails(loginUsername, loginPassword);
        } while (!success);
    }

    public boolean checkUserDetails(String username, String password) {
        if (username.equals(register.username)
                && password.equals(register.password)) {
            System.out.println("Welcome " + register.name);
            return true;
        } else {
            System.out.println("Username or password incorrect, please try again");
            return false;
        }
    }
}