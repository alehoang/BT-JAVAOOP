package com.anhlh.BT_OOP3.testcases;

import com.anhlh.BT_OOP3.common.BaseTest;

public class TestCases extends BaseTest {
    public void login(String email, String password) {
        TestCases testCases = new TestCases();
        testCases.createDriver();
        System.out.println("Navigate to URL: https://cms.anhtester.com/login");
        System.out.println("Enter email: " + email);
        System.out.println("Enter password: " + password);
        System.out.println("Click Login button");
        System.out.println("Assert login successfully");
        testCases.closeDriver();
    }

    public void addCategory(String categoryName) {
        TestCases testCases = new TestCases();
        testCases.createDriver();
        System.out.println("Click Add Category button");
        System.out.println("Enter Category Name: " + categoryName);
        System.out.println("Click Submit button");
        System.out.println("Assert add new category successfully");
        testCases.closeDriver();
    }

    public static void main(String[] args) {
        TestCases testCases = new TestCases();
        System.out.println("--Test 1: Login");
        testCases.login("admin@example.com", "123456");
        System.out.println("--Test 2: Add category");
        testCases.addCategory("New Category");
    }
}
