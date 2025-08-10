package com.mycompany.event_management_system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Event_Management_System extends JFrame {

    Event_Management_System() {
        setBounds(300, 300, 1366, 768); // Set window size and position
        setTitle("Event Management System");

        // Set background image
        ImageIcon i1 = new ImageIcon("C://Users//krish//Desktop//eventbgg.jpg");  // Fixed path
        JLabel backgroundLabel = new JLabel(i1);
        backgroundLabel.setBounds(0, 0, 1600, 768);
        add(backgroundLabel);

        // Create Heading Label
        JLabel headingLabel = new JLabel("Welcome to Event Management System");
        headingLabel.setFont(new Font("Serif", Font.BOLD, 40));  // Set font style and size
        headingLabel.setForeground(Color.BLACK);  // Set text color
        headingLabel.setBounds(400, 50, 600, 50);  // Position the heading label
        backgroundLabel.add(headingLabel);

        // Create 'Customer' Button
        JButton customerButton = createButton("Customer", 800, 300);
        customerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openLogin("customer");
            }
        });
        backgroundLabel.add(customerButton);

        // Create 'Admin' Button
        JButton adminButton = createButton("Admin", 1000, 300);
        adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openLogin("admin");
            }
        });
        backgroundLabel.add(adminButton);

        // Set layout and visibility
        setLayout(null);
        setVisible(true);
    }

    // Utility method to create buttons
    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.setBounds(x, y, 150, 50);
        return button;
    }

    // Method to open the login page
    private void openLogin(String userType) {
        setVisible(false); // Hide current window
        new Login1(userType).setVisible(true); // Open Login screen for 'customer' or 'admin'
    }

    public static void main(String[] args) {
        new Event_Management_System(); // Create and show the main screen
    }
}