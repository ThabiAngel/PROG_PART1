/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart1;

import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class login {
    Registration register;
    
    public login(Registration register){
      this.register = register;  
}
    public void log(){
        Scanner scan = new Scanner(System.in);
        String loginUsername;
        String loginPassword;
        
        do{
        System.out.println("Enter Username");
        loginUsername = scan.nextLine();
        
        
        System.out.println("Enter Password");
        loginPassword = scan.nextLine();
        } while(!checkUserDetails(register.username,register.password));
       
    }// End of log method
    
    public boolean checkUserDetails(String username, String password){
        if (username.equals(register.username) &&
                password.equals(register.password)){
            System.out.println("Welcome" + register.name);
            return true;
        }else{
            System.out.println("Username or password incorrect, please try again");
            return false;
        }
    }

}
