/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.event_management_system;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class viewdetails extends JFrame {
    String v1 = "SELECT Name FROM venue LIMIT 100";
    String v2 = "SELECT name FROM photographer LIMIT 100";
    String v3 = "SELECT caterer FROM catering LIMIT 100";
    private JPanel contentPane;
    
    // Path to your background image
    private Image backgroundImage;

    viewdetails(String it) {
        setBounds(450, 200, 1000, 450);
        contentPane = new JPanel() {
            // Override paintComponent to add custom painting (background image)
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this); // Draw the background image
                }
            }
        };
        
        // Load the background image
        backgroundImage = new ImageIcon("path/to/your/image.jpg").getImage(); // Provide your image path here
        
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        conn c = new conn();
        try {
            // Venue Buttons
            ResultSet rs = c.s.executeQuery(v1);
            int j = 0;
            while (rs.next()) {
                String name = rs.getString(1);
                JButton b2 = new JButton(name);
                b2.setBackground(Color.BLACK);
                b2.setForeground(Color.WHITE);
                b2.setBounds(10, 10 + j, 100, 30);
                contentPane.add(b2);
                b2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ae) {
                        try {
                            setVisible(false);
                            Venue v = new Venue(name);
                        } catch (Exception e) {
                        }
                    }
                });
                j = j + 40;
            }

            // Photographer Buttons
            rs = c.s.executeQuery(v2);
            j = 0;
            while (rs.next()) {
                String name = rs.getString(1);
                JButton b2 = new JButton(name);
                b2.setBackground(Color.BLACK);
                b2.setForeground(Color.WHITE);
                b2.setBounds(120, 10 + j, 100, 30);
                contentPane.add(b2);
                b2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ae) {
                        try {
                            setVisible(false);
                            Photographer u = new Photographer(name);
                        } catch (Exception e) {
                        }
                    }
                });
                j = j + 40;
            }

            // Caterer Buttons
            rs = c.s.executeQuery(v3);
            j = 0;
            while (rs.next()) {
                String name = rs.getString(1);
                JButton b2 = new JButton(name);
                b2.setBackground(Color.BLACK);
                b2.setForeground(Color.WHITE);
                b2.setBounds(230, 10 + j, 100, 30);
                contentPane.add(b2);
                b2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ae) {
                        try {
                            setVisible(false);
                            Caterer w = new Caterer(name);
                        } catch (Exception e) {
                        }
                    }
                });
                j = j + 40;
            }

        } catch (SQLException ex) {
            Logger.getLogger(Venue.class.getName()).log(Level.SEVERE, null, ex);
        }

        contentPane.setBackground(Color.WHITE); // This can be removed, as the background image will now cover the panel
        setVisible(true);
        setSize(4366, 900);
    }

    public static void main(String args[]) {
        viewdetails v = new viewdetails("venue");
        viewdetails u = new viewdetails("photographer");
        viewdetails w = new viewdetails("caterer");
    }
}