package com.anhlh.BT_OOP3.common;

public class BaseTest {
    //Constants constants = new Constants();

    protected void createDriver() {
        // Set
        //Constants constants;
        Constants.setBrowser("chromium");
        Constants.setReport(false);
        Constants.setHeadless(false);

        // Get
        System.out.println("Open browser: " + Constants.getBrowser());
        System.out.println("Report: " + Constants.isReport());
        System.out.println("Headless: " + Constants.isHeadless());
    }

    protected void closeDriver() {
        String browser = Constants.getBrowser();
        System.out.println("Closed browser: " + browser);
    }
}
