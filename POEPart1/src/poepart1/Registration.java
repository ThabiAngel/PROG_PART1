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
class Registration {
    String name;
    String surname;
    String username = "kyl_1"; //default for test
    String password = "Ch&&sec@ke99!"; // ||
    String cellphone_number;
        
    public void UserDetails(){
        
        Scanner scan = new Scanner(System.in);
        
        //prompt user to enter name 
        System.out.println("Please enter your name:");
        name = scan.nextLine();
        
        //prompt user to enter surname 
        System.out.println("Please enter your surname:");
        surname = scan.nextLine();
        
        //prompt user to enter username 
        do{
        System.out.println("Please enter your username:");
        username = scan.nextLine();
        }while (!checkUsername(username));
        
        //prompt user to enter password 
        do{
        System.out.println("Please enter your password:");
        password = scan.nextLine();
        }while (!checkPassword(password));
        
        do{
        //prompt user to enter cellphone number 
        System.out.println("Please enter your cellphone number:");
        cellphone_number = scan.nextLine();
        }while (!checkPhoneNumber(cellphone_number));
        
        login logged = new login(this);
        logged.log();
    }//End of UserDetails
    
    
    
    public boolean checkUsername(String username){
         //username must have an underscore(_) and be no longer than five characters
         if(username.contains("_") && username.length() <=5){
             System.out.println("Username successfully captured");
             return true;
         }else{
             System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
             return false;
         }
    }//End of checkUsername method
    
    public boolean checkPassword(String password){
        //check password length
        boolean hasMinLength = password.length() >=8;
        
        //check password has uppercase
        boolean hasUppercase = password.matches(".*[A-Z].*");
        
        //checks if password contains a number
        boolean hasDigit = password.matches(".*\\d.*");
                
        //check if password has special character
        boolean hasSpecialCharacters = password.matches(".*[!@#$%&^()_-].*");
        
        if(hasMinLength  && hasDigit && hasUppercase && hasSpecialCharacters){
            System.out.println("Password successfully captured");
             return true;
        }else{
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        return false;}
          
    }//End of checkPaaword method
    
    public boolean checkPhoneNumber(String phoneNumber){
        
        //contains country code
        boolean countryCode = phoneNumber.contains("+27");
        
        //contains on digits
        boolean hasDigit = phoneNumber.matches(".*\\d{9}");
                
        boolean hasMinLength = phoneNumber.length()< 13;
        
        if(countryCode && hasDigit && hasMinLength){
            System.out.println("Cell phone number successfully captured ");
            return true;
        }else{
            System.out.println("Phone number did not meeet the conditions.The cell phone number must contain international country code followed by the number, which is no more than ten characters long.");
            return false;
        }
    }

    void setUsername(String kyl_1) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setPassword(String chsecke99) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}//End of registration class
