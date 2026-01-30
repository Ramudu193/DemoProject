package com.kodnest.SpringProj1;

import org.springframework.stereotype.Component;

@Component
public class Student1 {

    int roll = 11;
    String name = "Ajay";

    public Student1() {
        super();
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
