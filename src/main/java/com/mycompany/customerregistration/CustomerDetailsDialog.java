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

public class CustomerDetailsDialog extends JDialog {
    public CustomerDetailsDialog(JFrame parent, Customer customer) {
        super(parent, "Customer Details", true);
        initializeUI(customer);
    }
    
    private void initializeUI(Customer customer) {
        setLayout(new BorderLayout(10, 10));
        setSize(400, 300);
        setLocationRelativeTo(getParent());
        
       
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        
        if (customer.getPhoto() != null) {
            JLabel imageLabel = new JLabel(customer.getPhoto());
            imageLabel.setBorder(BorderFactory.createTitledBorder("Photo"));
            contentPanel.add(imageLabel, BorderLayout.WEST);
        }
        
        
        JTextArea detailsArea = new JTextArea(customer.toString());
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        
        add(contentPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}