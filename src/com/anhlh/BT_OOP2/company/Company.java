package com.anhlh.BT_OOP2.company;

import com.anhlh.BT_OOP2.person.Person;

public class Company {
    public static void main(String[] args) {
        Person person = new Person("Anna", 29, "Female");

        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Gender: " + person.getGender());
    }
}
