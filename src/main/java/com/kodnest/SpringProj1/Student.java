package com.kodnest.SpringProj1;

public class Student {
	private int id;
    private String name;
    private Address address;   // Aggregation

    // Constructor
    public Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return "id = " + id +
               "\nname = " + name +
               "\naddress = " + address;
    }
}

