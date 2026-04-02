package com.anhlh.BT_OOP1;

public class NhanVien {
    String name;
    int age;
    String department;

    public NhanVien(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public void displayInfo() {
        System.out.println("Thông tin nhân viên:");
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Phòng ban: " + department);
    }
}
