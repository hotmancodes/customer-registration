/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerregistration;
import javax.swing.*;
import java.util.regex.Pattern;

/**
 *
 * @author macbook
 */
public class Validator {
    
    public static boolean validateFirstName(JFrame parent, String firstName) {
        if (firstName.isEmpty()) {
            showError(parent, "First Name is required");
            return false;
        }
        if (!firstName.matches("[a-zA-Z]+")) {
            showError(parent, "First Name should contain only letters");
            return false;
        }
        return true;
    }
    
    public static boolean validateLastName(JFrame parent, String lastName) {
        if (lastName.isEmpty()) {
            showError(parent, "Last Name is required");
            return false;
        }
        if (!lastName.matches("[a-zA-Z]+")) {
            showError(parent, "Last Name should contain only letters");
            return false;
        }
        return true;
    }
    
    public static boolean validateAge(JFrame parent, String ageText) {
        if (ageText.isEmpty()) {
            showError(parent, "Age is required");
            return false;
        }
        try {
            int age = Integer.parseInt(ageText);
            if (age < 1 || age > 120) {
                showError(parent, "Age must be between 1 and 120");
                return false;
            }
        } catch (NumberFormatException e) {
            showError(parent, "Age must be a valid number");
            return false;
        }
        return true;
    }
    
    public static boolean validateEmail(JFrame parent, String email) {
        if (email.isEmpty()) {
            showError(parent, "Email is required");
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!Pattern.compile(emailRegex).matcher(email).matches()) {
            showError(parent, "Please enter a valid email address");
            return false;
        }
        return true;
    }
    
    public static boolean validateMessage(JFrame parent, String message) {
        if (message.isEmpty()) {
            showError(parent, "Message is required");
            return false;
        }
        if (message.length() < 10) {
            showError(parent, "Message should be at least 10 characters long");
            return false;
        }
        return true;
    }
    
    private static void showError(JFrame parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}
