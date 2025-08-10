package com.mycompany.event_management_system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    Dashboard() {
        super("Event MANAGEMENT SYSTEM");
        
        // Set the window size and position
        setBounds(300, 300, 1366, 768);
        
        // Set the background image
        ImageIcon i1 = new ImageIcon("C:/Users//krish//Desktop//backgroundff.jpg/");
        Image i2 = i1.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        
        // Label to display background image
        JLabel NewLabel = new JLabel(i3);
        NewLabel.setBounds(0, 0, getWidth(), getHeight());
        add(NewLabel);
        
        // Title label
        JLabel titleLabel = new JLabel("A Series Of Fortunate Events");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(" sans serif", Font.PLAIN, 60));
        titleLabel.setBounds(200, 60, 1000, 85);
        NewLabel.add(titleLabel);

        // Button to Add Venue
        JButton addVenueButton = new JButton("Add Venue");
        addVenueButton.setFont(new Font("Arial", Font.PLAIN, 20));
        addVenueButton.setBounds(200, 200, 200, 40);
        NewLabel.add(addVenueButton);
        addVenueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "name", "image_url", "price", "capacity", "facilities", "description"};
                    setVisible(false);
                    new addtodb(s, "venue").setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Button to Add Photographer
        JButton addPhotographerButton = new JButton("Add Photographer");
        addPhotographerButton.setFont(new Font("Arial", Font.PLAIN, 20));
        addPhotographerButton.setBounds(200, 280, 250, 40);
        NewLabel.add(addPhotographerButton);
        addPhotographerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "name", "contact_id", "price", "duration"};
                    setVisible(false);
                    new addtodb(s, "photographer").setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Button to Add Caterer
        JButton addCatererButton = new JButton("Add Caterer");
        addCatererButton.setFont(new Font("Arial", Font.PLAIN, 20));
        addCatererButton.setBounds(200, 360, 250, 40);
        NewLabel.add(addCatererButton);
        addCatererButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "Caterer", "Menu", "Budget/Plate"};
                    setVisible(false);
                    new addtodb(s, "caterer").setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Button to View Venue Details
        JButton viewVenueButton = new JButton("View  Details");
        viewVenueButton.setFont(new Font("Arial", Font.PLAIN, 20));
        viewVenueButton.setBounds(500, 200, 250, 40);
        NewLabel.add(viewVenueButton);
        viewVenueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    new viewdetails("venue").setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Button to View Photographer Details
       
        // Button to Go Back
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 20));
        backButton.setBounds(200, 440, 150, 40);
        NewLabel.add(backButton);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    setVisible(false);
                    new Event_Management_System().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Set layout and visibility
        setLayout(null);
        setVisible(true);
    }

    public static void main(String args[]) {
        new Dashboard();
    }
}