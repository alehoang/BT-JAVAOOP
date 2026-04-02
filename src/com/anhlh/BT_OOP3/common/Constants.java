package com.anhlh.BT_OOP3.common;

public class Constants {
    private static String browser;
    private static boolean report;
    private static boolean headless;

    public String getBrowser() {
        return browser;
    }

    public boolean isReport() {
        return report;
    }

    public boolean isHeadless() {
        return headless;
    }

    public void setBrowser(String browser) {
        Constants.browser = browser;
    }

    public void setReport(boolean report) {
        Constants.report = report;
    }

    public void setHeadless(boolean headless) {
        Constants.headless = headless;
    }
}
