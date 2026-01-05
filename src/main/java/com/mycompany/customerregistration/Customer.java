/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerregistration;
import javax.swing.*;

/**
 *
 * @author macbook
 */
public class Customer {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String message;
    private ImageIcon photo;
    private String photoPath;

    
    public Customer(String firstName, String lastName, int age, String email, String message, ImageIcon photo, String photoPath) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.message = message;
        this.photo = photo;
        this.photoPath = photoPath;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public ImageIcon getPhoto() { return photo; }
    public void setPhoto(ImageIcon photo) { this.photo = photo; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    @Override
    public String toString() {
        return "CUSTOMER DETAILS\n" +
               "================\n" +
               "First Name: " + firstName + "\n" +
               "Last Name: " + lastName + "\n" +
               "Age: " + age + "\n" +
               "Email: " + email + "\n" +
               "Message: " + message + "\n" +
               "Photo: " + (photoPath != null ? photoPath : "No photo");
    }
}
