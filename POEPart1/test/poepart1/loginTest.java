/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package poepart1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class loginTest {
    
    Registration registration = new Registration();
    login login = new login(registration);

    @BeforeAll
    public static void setUpClass() throws Exception {
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
    }

    @BeforeEach
    public void setUp() throws Exception {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }
    
    /**
     * Test of checkUserName method, of class Registration.
     */
    @Test
    public void testCheckUserNameCorrectlyFormatted() {
        boolean result = registration.checkUsername("kyl_1");
        assertTrue(result);
    }

    @Test
    public void testCheckUserNameIncorrectlyFormatted() {
        boolean result = registration.checkUsername("kyle!!!!!!");
        assertFalse(result);
    }

    /**
     * Test of checkPasswordComplexity method, of class Registration.
     */
    @Test
    public void testCheckPasswordComplexityCorrectlyFormatted() {
        boolean result = registration.checkPassword("Ch&&sec@ke99!");
        assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityIncorrectlyFormatted() {
        boolean result = registration.checkPassword("password");
        assertFalse(result);
    }

    /**
     * Test of checkCellPhoneNumber method, of class Registration.
     */
    @Test
    public void testCheckCellPhoneNumberCorrectlyFormatted() {
        boolean result = registration.checkPhoneNumber("+27838968976");
        assertTrue(result);
    }
    
    @Test
    public void testCheckCellPhoneNumberIncorrectlyFormatted() {
        boolean result = registration.checkPhoneNumber("08966553");
        assertFalse(result);
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUserSuccess() {
        // Set up a registered user for the test
        registration.setUsername("kyl_1");
        registration.setPassword("Ch&&sec@ke99!");
        boolean result = login.checkUserDetails("kyl_1", "Ch&&sec@ke99!");
        assertTrue(result);
    }
    
    @Test
    public void testLoginUserFailure() {
        // Set up a registered user
        registration.setUsername("kyl_1");
        registration.setPassword("Ch&&sec@ke99!");
        // Test with incorrect credentials
        boolean result = login.checkUserDetails("invalid_user", "wrong_password");
        assertFalse(result);
    }

    /**
     * Test of loginUser method, of class login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String kyl_1 = "";
        String chsecke99 = "";
        login instance = null;
        boolean expResult = false;
        boolean result = instance.checkUserDetails(kyl_1, chsecke99);
        assertEquals(expResult, result);
    }
}
    

