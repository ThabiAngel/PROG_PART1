/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poepart1;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationNGTest {
    
    Registration registration = new Registration();
    login login = new login(registration);

    
    /**
     * Test of checkUserName method, of class Registration.
     */
    @Test
    public void testCheckUserNameCorrectlyFormatted() {
        boolean result = registration.checkUsername("kyl_1");
        Assert.assertTrue(result);
    }

    @Test
    public void testCheckUserNameIncorrectlyFormatted() {
        boolean result = registration.checkUsername("kyle!!!!!!");
        Assert.assertFalse(result);
    }

    /**
     * Test of checkPasswordComplexity method, of class Registration.
     */
    @Test
    public void testCheckPasswordComplexityCorrectlyFormatted() {
        boolean result = registration.checkPassword("Ch&&sec@ke99!");
        Assert.assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityIncorrectlyFormatted() {
        boolean result = registration.checkPassword("password");
        Assert.assertFalse(result);
    }

    /**
     * Test of checkCellPhoneNumber method, of class Registration.
     */
    @Test
    public void testCheckCellPhoneNumberCorrectlyFormatted() {
        boolean result = registration.checkPhoneNumber("+27838968976");
        Assert.assertTrue(result);
    }
    
    @Test
    public void testCheckCellPhoneNumberIncorrectlyFormatted() {
        boolean result = registration.checkPhoneNumber("08966553");
        Assert.assertFalse(result);
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUserSuccess() {
        // Set up a registered user for the test
        //registration.setUsername("kyl_1");
        //registration.setPassword("Ch&&sec@ke99!");
        boolean result = login.checkUserDetails("kyl_1", "Ch&&sec@ke99!");
        Assert.assertTrue(result);
    }
    
    @Test
    public void testLoginUserFailure() {
        // Set up a registered user
        //registration.setUsername("kyl_1");
        //registration.setPassword("Ch&&sec@ke99!");
        // Test with incorrect credentials
        boolean result = login.checkUserDetails("invalid_user", "wrong_password");
        Assert.assertFalse(result);
    }

    /**
     * Test of loginUser method, of class login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String kyl_1 = "";
        String chsecke99 = "";
        
        boolean expResult = false;
        boolean result = login.checkUserDetails(kyl_1, chsecke99);
        Assert.assertEquals(expResult, result);
    }
    
}
