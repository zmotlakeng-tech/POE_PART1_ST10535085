/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestClasses;

import com.mycompany.quickchat.login;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Zanele Motlakeng
 */
public class LoginTest {

    // 1. Test Username Validation
    @Test
    public void testValidUsername() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertTrue(user.checkUserName());
    }

    @Test
    public void testInvalidUsername_NoUnderscore() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkUserName());
    }

    @Test
    public void testInvalidUsername_TooShort() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkUserName());
    }

    // 2. Test Password Complexity
    @Test
    public void testValidPassword() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertTrue(user.checkPasswordComplexity());
    }

    @Test
    public void testInvalidPassword_NoUppercase() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    public void testInvalidPassword_NoNumber() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    public void testInvalidPassword_NoSpecialChar() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkPasswordComplexity());
    }

    // 3. Test Cellphone Validation
    @Test
    public void testValidCellphone() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertTrue(user.checkCellphoneNumber());
    }

    @Test
    public void testInvalidCellphone_NoCountryCode() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkCellphoneNumber());
    }

    @Test
    public void testInvalidCellphone_WrongLength() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.checkCellphoneNumber());
    }

    // 4. Test Registration
    @Test
    public void testSuccessfulRegistration() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertEquals("User has been registered successfully.", user.registerUser());
    }

    @Test
    public void testRegistrationFails_InvalidUsername() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertTrue(user.registerUser().contains("Username is not correctly formatted"));
    }

    // 5. Test Login Functionality
    @Test
    public void testLoginSuccess() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertTrue(user.logInUser("Liyanda_Dlamini", "Password1!"));
    }

    @Test
    public void testLoginFailure() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        assertFalse(user.logInUser("Liyanda Dlamini", "WrongPass"));
    }

    // 6. Test Login Status Message
    @Test
    public void testReturnLoginStatus_Success() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        String message = user.returnLoginStatus(true);
        assertTrue(message.contains("Welcome Liyanda Dlamini"));
    }

    @Test
    public void testReturnLoginStatus_Failure() {
        login user = new login("Liyanda", "Dlamini", "Liyanda Dlamini", "Password1!", "+27813936383");
        String message = user.returnLoginStatus(false);
        assertEquals("Username or password incorrect, please try again.", message);
    }
}