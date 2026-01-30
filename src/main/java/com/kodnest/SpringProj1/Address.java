package com.kodnest.SpringProj1;

public class Address {
	private String houseNo;
    private String state;

    // Constructor
    public Address(String houseNo, String state) {
        this.houseNo = houseNo;
        this.state = state;
    }

    @Override
    public String toString() {
        return houseNo + ", " + state;
    }
}

