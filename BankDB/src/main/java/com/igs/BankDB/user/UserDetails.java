package com.igs.BankDB.user;

import java.time.LocalDate;

public class UserDetails {
    private String cnp;
    private String name;
    private String address;
    private LocalDate birthday;
    private String phoneNumber;
    private String email;

    // Constructor
    public UserDetails(String cnp, String name, String address, LocalDate birthday, String phoneNumber, String email) {
        this.cnp = cnp;
        this.name = name;
        this.address = address;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public UserDetails() {
    }

    // Getters
    public String getCnp() {
        return cnp;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
