/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customerregistration;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author macbook
 */
public class RegistrationForm extends JFrame {
   
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField ageField;
    private JTextField emailField;
    private JTextArea messageArea;
    private JLabel photoLabel;
    private JButton uploadButton;
    private JButton submitButton;
    private JButton clearButton;
    
    public RegistrationForm() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Customer Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        pack();
        setLocationRelativeTo(null); 
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("First Name *:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(20);
        formPanel.add(firstNameField, gbc);
        
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Last Name *:"), gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(20);
        formPanel.add(lastNameField, gbc);
        
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Age *:"), gbc);
        gbc.gridx = 1;
        ageField = new JTextField(20);
        formPanel.add(ageField, gbc);
        
       
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email *:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);
        
       
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Message *:"), gbc);
        gbc.gridx = 1;
        messageArea = new JTextArea(4, 20);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(messageArea);
        formPanel.add(scrollPane, gbc);
        
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Photo:"), gbc);
        gbc.gridx = 1;
        JPanel photoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        uploadButton = new JButton("Upload Photo");
        photoLabel = new JLabel("No photo selected");
        photoPanel.add(uploadButton);
        photoPanel.add(photoLabel);
        formPanel.add(photoPanel, gbc);
        
        return formPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");
        
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        
        return buttonPanel;
    }
    
    
    public String getFirstName() { return firstNameField.getText().trim(); }
    public String getLastName() { return lastNameField.getText().trim(); }
    public String getAgeText() { return ageField.getText().trim(); }
    public String getEmail() { return emailField.getText().trim(); }
    public String getMessage() { return messageArea.getText().trim(); }
    
    
    public void setPhotoLabel(String text) { photoLabel.setText(text); }
    public String getPhotoLabel() { return photoLabel.getText(); }
    
    
    public JButton getUploadButton() { return uploadButton; }
    public JButton getSubmitButton() { return submitButton; }
    public JButton getClearButton() { return clearButton; }
    
    
    public void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        ageField.setText("");
        emailField.setText("");
        messageArea.setText("");
        photoLabel.setText("No photo selected");
    }
    
    
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}