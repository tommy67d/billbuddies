package com.example.billbuddies.data;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

// 3–20 Zeichen: a–z, 0–9 und _
public class UsernameRuleTest {

    @Test
    public void validUsernames() {
        assertTrue(AuthRepository.isValidUsername("anna_99"));
        assertTrue(AuthRepository.isValidUsername("Anna_99"));
        assertTrue(AuthRepository.isValidUsername("abc"));
    }

    @Test
    public void invalidUsernames() {
        assertFalse(AuthRepository.isValidUsername("ab"));
        assertFalse(AuthRepository.isValidUsername("anna-99"));
        assertFalse(AuthRepository.isValidUsername("anna 99"));
        assertFalse(AuthRepository.isValidUsername("abcdefghijklmnopqrstu"));
    }
}
