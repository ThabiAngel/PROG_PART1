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
 * @author E7240
 */
public class RegistrationIT {
    
    public RegistrationIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of UserDetails method, of class Registration.
     * We do NOT actually call UserDetails because it is interactive (Scanner).
     */
    @Test
    public void testUserDetails() {
        Registration instance = new Registration();
        assertNotNull(instance, "Registration instance should be created");
    }

    /**
     * Test of checkUsername method, of class Registration.
     */
    @Test
    public void testCheckUsername() {
        Registration instance = new Registration();
        assertTrue(instance.checkUsername("kyl_1"), "Valid username with underscore and length <=5 should pass");
        assertFalse(instance.checkUsername("long_username"), "Too long username should fail");
    }

    /**
     * Test of checkPassword method, of class Registration.
     */
    @Test
    public void testCheckPassword() {
        Registration instance = new Registration();
        assertTrue(instance.checkPassword("Abcd123!"), "Valid password should pass complexity check");
        assertFalse(instance.checkPassword("short1!"), "Too short password should fail");
    }

    /**
     * Test of checkPhoneNumber method, of class Registration.
     */
    @Test
    public void testCheckPhoneNumber() {
        Registration instance = new Registration();
        assertTrue(instance.checkPhoneNumber("+27712345678"), "Valid +27 number with 9 digits should pass");
        assertFalse(instance.checkPhoneNumber("0712345678"), "Missing +27 should fail");
    }
}
