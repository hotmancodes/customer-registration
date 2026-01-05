/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerregistration;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.awt.Image;
import javax.imageio.ImageIO;

/**
 *
 * @author macbook
 */
public class FormController {
    private RegistrationForm view;
    private ImageIcon customerPhoto;
    private String photoPath;
    
    public FormController(RegistrationForm view) {
        this.view = view;
        attachEventListeners();
    }
    
    private void attachEventListeners() {
       
        view.getSubmitButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSubmit();
            }
        });
        
        
        view.getClearButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleClear();
            }
        });
        
        
        view.getUploadButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handlePhotoUpload();
            }
        });
    }
    
    private void handleSubmit() {
        
        if (!validateAllFields()) {
            return;
        }
        
        
        Customer customer = createCustomer();
        
       
        showCustomerDetails(customer);
    }
    
    private void handleClear() {
        view.clearForm();
        customerPhoto = null;
        photoPath = null;
    }
    
    private void handlePhotoUpload() {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
        fileChooser.setFileFilter(filter);
        
        int result = fileChooser.showOpenDialog(view);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                // To Load and resize image
                BufferedImage originalImage = ImageIO.read(selectedFile);
                if (originalImage != null) {
                    Image scaledImage = originalImage.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    customerPhoto = new ImageIcon(scaledImage);
                    photoPath = selectedFile.getAbsolutePath();
                    view.setPhotoLabel("Photo selected");
                    view.showSuccess("Photo uploaded successfully!");
                }
            } catch (Exception ex) {
                view.showError("Error loading image: " + ex.getMessage());
            }
        }
    }
    
    private boolean validateAllFields() {
        return Validator.validateFirstName(view, view.getFirstName()) &&
               Validator.validateLastName(view, view.getLastName()) &&
               Validator.validateAge(view, view.getAgeText()) &&
               Validator.validateEmail(view, view.getEmail()) &&
               Validator.validateMessage(view, view.getMessage());
    }
    
    private Customer createCustomer() {
        String firstName = view.getFirstName();
        String lastName = view.getLastName();
        int age = Integer.parseInt(view.getAgeText());
        String email = view.getEmail();
        String message = view.getMessage();
        
        return new Customer(firstName, lastName, age, email, message, customerPhoto, photoPath);
    }
    
    private void showCustomerDetails(Customer customer) {
        CustomerDetailsDialog dialog = new CustomerDetailsDialog(view, customer);
        dialog.setVisible(true);
    }
}