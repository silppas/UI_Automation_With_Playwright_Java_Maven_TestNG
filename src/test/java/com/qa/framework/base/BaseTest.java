package com.qa.framework.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;
import com.qa.framework.config.ConfigManager;
import com.qa.framework.driver.DriverFactory;

public class BaseTest {

    protected Page page ;

    @BeforeMethod
    public void setUp()
    {
        page = DriverFactory.createPage();
        page.navigate(ConfigManager.getProperty("base.url"));
    }
    
    @AfterMethod(alwaysRun=true)
    public void cleanUp()
    {
        DriverFactory.closeDriver();
    }
}
