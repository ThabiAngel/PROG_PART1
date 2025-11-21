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
public class loginIT {
    
    public loginIT() {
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
     * Test of log method, of class login.
     * We do NOT call log() here because it is interactive (Scanner).
     * Instead, we validate the logic through checkUserDetails().
     */
    @Test
    public void testLog() {
        Registration reg = new Registration();
        reg.username = "user_1";
        reg.password = "Pass123!";
        login instance = new login(reg);
        assertTrue(instance.checkUserDetails("user_1", "Pass123!"));
    }

    /**
     * Test of checkUserDetails method, of class login.
     */
    @Test
    public void testCheckUserDetails() {
        Registration reg = new Registration();
        reg.username = "user_1";
        reg.password = "Pass123!";

        login instance = new login(reg);

        assertTrue(instance.checkUserDetails("user_1", "Pass123!"), "Correct credentials should pass");
        assertFalse(instance.checkUserDetails("user_1", "WrongPass"), "Wrong password should fail");
        assertFalse(instance.checkUserDetails("wrongUser", "Pass123!"), "Wrong username should fail");
    }
}
