package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

    @Test
    public void testValidLogin() {
        Assert.assertTrue(LoginService.login("palak", "palak_pass", "2005-12-06"));
    }

    @Test
    public void testInvalidUsername() {
        Assert.assertFalse(LoginService.login("wrong", "palak_pass", "2005-12-06"));
    }

    @Test
    public void testInvalidPassword() {
        Assert.assertFalse(LoginService.login("palak", "wrong_pass", "2005-12-06"));
    }

    @Test
    public void testInvalidDob() {
        Assert.assertFalse(LoginService.login("palak", "palak_pass", "2001-01-01"));
    }

    @Test
    public void testEmptyUsername() {
        Assert.assertFalse(LoginService.login("", "palak_pass", "2005-12-06"));
    }

    @Test
    public void testEmptyPassword() {
        Assert.assertFalse(LoginService.login("palak", "", "2005-12-06"));
    }

    @Test
    public void testEmptyDob() {
        Assert.assertFalse(LoginService.login("palak", "palak_pass", ""));
    }

    @Test
    public void testNullUsername() {
        Assert.assertFalse(LoginService.login(null, "palak_pass", "2005-12-06"));
    }

    @Test
    public void testInvalidDobFormat() {
        Assert.assertFalse(LoginService.login("palak", "palak_pass", "06-12-2005"));
    }
}