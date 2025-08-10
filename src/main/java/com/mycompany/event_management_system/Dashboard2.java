/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.event_management_system;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Dashboard2 extends JFrame {
    Dashboard2(){
        // Set the size and position of the window
        setBounds(300, 300, 1366, 768);
        
        // Set the background image
        ImageIcon i1 = new ImageIcon("C:/Users//krish//Desktop//backgroundff.jpg/");
        Image i2 = i1.getImage().getScaledInstance(1950, 1000, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
        
        // Create and add the background label
        JLabel NewLabel = new JLabel(i3);
        NewLabel.setBounds(0, 0, 1950, 1000); 
        add(NewLabel);
        
        // Button to Add Event
        JButton addEventButton = new JButton("Add an Event");
        addEventButton.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
        addEventButton.setBounds(500, 200, 200, 40);
        NewLabel.add(addEventButton);
        addEventButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    setVisible(false);
                    new addevent().setVisible(true);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        JButton viewEventDetailsButton = new JButton("Event Details");
        viewEventDetailsButton.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
        viewEventDetailsButton.setBounds(500, 270, 200, 40);
        NewLabel.add(viewEventDetailsButton);
        viewEventDetailsButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    setVisible(false);
                    new EventDetails().setVisible(true); // Navigate to the Event Details screen
                } catch(Exception e){
                    e.printStackTrace();
                }
            }
        });

        
        
        // Button to go Back
        JButton backButton = new JButton("Back");
        backButton.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
        backButton.setBounds(500, 350, 150, 40);
        NewLabel.add(backButton);
        backButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try{
                    setVisible(false);
                    new Event_Management_System().setVisible(true);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        
        // Set the layout to null for absolute positioning and make the frame visible
        setLayout(null);
        setVisible(true);
    }
    
    public static void main(String args[]){
        new Dashboard2();
    }
}