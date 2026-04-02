package com.anhlh.BT_OOP3.common;

public class BaseTest {
    Constants constants = new Constants();

    protected void createDriver() {
        // Set
        constants.setBrowser("chromium");
        constants.setReport(false);
        constants.setHeadless(false);

        // Get
        System.out.println("Open browser: " + constants.getBrowser());
        System.out.println("Report: " + constants.isReport());
        System.out.println("Headless: " + constants.isHeadless());
    }

    protected void closeDriver() {
        String browser = constants.getBrowser();
        System.out.println("Closed browser: " + browser);
    }
}
