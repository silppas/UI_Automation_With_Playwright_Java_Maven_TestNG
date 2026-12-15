package com.qa.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.framework.config.ConfigManager;

public class ConfigManagerTest {
    
@Test
public void testBaseUrl()
{
    String value = ConfigManager.getProperty("base.url");
     Assert.assertEquals(value, "https://www.saucedemo.com/");
}

@Test
public void testBrowser()
{
  String value = ConfigManager.getProperty("browser");
   Assert.assertEquals(value, "chromium");
}

@Test
public void testHeadless()
{
      Boolean value = ConfigManager.getBooleanProperty("headless");
      Assert.assertFalse(value);
}

@Test
public void testDefaultTimeout()
{
     String value = ConfigManager.getProperty("default.timeout");
      Assert.assertEquals(value, "30000");
}

@Test
public void navigationTimeout()
{
      String value = ConfigManager.getProperty("navigation.timeout");
      Assert.assertEquals(value, "60000");
}

}