
package com.demo.junit;

import com.demo.model.User;
import com.demo.repository.DataStore;
import com.demo.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    private DataStore dataStore;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        dataStore = mock(DataStore.class);
        authService = new AuthService(dataStore);
    }

    @Test
    void testLoginSuccess() {
        User user = new User(1, "admin", "admin@gmail.com",
                "Admin123", "ADMIN", true);

        when(dataStore.findUserByUsername("admin")).thenReturn(user);

        assertEquals(user, authService.login("admin", "Admin123"));
    }

    @Test
    void testLoginWrongPassword() {
        User user = new User(1, "admin", "admin@gmail.com",
                "Admin123", "ADMIN", true);

        when(dataStore.findUserByUsername("admin")).thenReturn(user);

        assertNull(authService.login("admin", "Wrong123"));
    }

    @Test
    void testLoginLockedAccount() {
        User user = new User(1, "admin", "admin@gmail.com",
                "Admin123", "ADMIN", false);

        when(dataStore.findUserByUsername("admin")).thenReturn(user);

        assertThrows(IllegalStateException.class,
                () -> authService.login("admin", "Admin123"));
    }

    @Test
    void testLoginEmptyUsername() {
        assertNull(authService.login(" ", "Admin123"));
        verify(dataStore, never()).findUserByUsername(anyString());
    }

@Test
void testPasswordBoundary() {
    assertTrue(authService.isValidPassword("Abc123"));

    // 32 ký tự: hợp lệ
    assertTrue(authService.isValidPassword(
            "Abcdefghijklmnopqrstuvwxyz123456"));

    // 33 ký tự: không hợp lệ
    assertFalse(authService.isValidPassword(
            "Abcdefghijklmnopqrstuvwxyz1234567"));

    assertFalse(authService.isValidPassword("Ab123"));
}

    @Test
    void testRegisterSuccess() {
        User savedUser = new User(1, "newuser", "new@gmail.com",
                "New123", "USER", true);

        when(dataStore.findUserByUsername("newuser")).thenReturn(null);
        when(dataStore.findUserByEmail("new@gmail.com")).thenReturn(null);
        when(dataStore.saveUser(any(User.class))).thenReturn(savedUser);

        User result = authService.register(
                "newuser", "new@gmail.com", "New123", "New123");

        assertNotNull(result);
        assertEquals("newuser", result.getUsername());
        verify(dataStore).saveUser(any(User.class));
    }

    @Test
    void testRegisterInvalidUsername() {
        assertThrows(IllegalArgumentException.class,
                () -> authService.register(
                        "ab", "new@gmail.com", "New123", "New123"));

        verify(dataStore, never()).saveUser(any(User.class));
    }
}
