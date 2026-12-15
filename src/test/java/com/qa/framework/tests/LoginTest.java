
package com.qa.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.framework.base.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPageTitle() {
        Assert.assertEquals(
            page.locator(".login_logo").textContent(),
            "Swag Labs"
        );
    }

    @Test
    public void verifyUsernameFieldIsVisible() {
        Assert.assertTrue(
            page.locator("#user-name").isVisible()
        );
    }
}
