package model;

import java.io.Serializable;

public class Contact implements Serializable, Comparable<Contact> {
    private static final long serialVersionUID = 1L;

    private String fullName;
    private String phoneNumber;
    private String email;
    private String address;

    public Contact(String fullName, String phoneNumber, String email, String address) {
        this.fullName = fullName.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = (email == null) ? "" : email.trim();
        this.address = (address == null) ? "" : address.trim();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = (email == null) ? "" : email.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = (address == null) ? "" : address.trim();
    }

    @Override
    public int compareTo(Contact other) {
        return this.fullName.compareToIgnoreCase(other.fullName);
    }

    @Override
    public String toString() {
        return String.format("Họ tên: %s | SĐT: %s | Email: %s | Địa chỉ: %s",
                fullName,
                phoneNumber,
                email.isEmpty() ? "(Trống)" : email,
                address.isEmpty() ? "(Trống)" : address);
    }
}