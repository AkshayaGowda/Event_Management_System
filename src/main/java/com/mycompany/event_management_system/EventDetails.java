package com.mycompany.event_management_system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class EventDetails extends JFrame {
    
    // Constructor for displaying event details
    public EventDetails() {
        // Set the title and size of the frame
        setTitle("Event Details");
        setBounds(300, 300, 1366, 768);
        
        // Background setup
        ImageIcon i1 = new ImageIcon("C:/Users/krish/Desktop/backgroundff.jpg");
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel NewLabel = new JLabel(i3);
        NewLabel.setBounds(0, 0, 1366, 768); 
        add(NewLabel);

        // Create a JTable to display event details
        String[] columnNames = {"Event Type", "Venue", "Caterer", "Photographer", "Date"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable eventTable = new JTable(model);

        // Setting the table size
        eventTable.setPreferredScrollableViewportSize(new Dimension(1000, 300)); // Width, Height
        eventTable.setFillsViewportHeight(true);
        
        // Adjust column widths to make the table smaller
        TableColumn column;
        for (int i = 0; i < eventTable.getColumnCount(); i++) {
            column = eventTable.getColumnModel().getColumn(i);
            if (i == 0) column.setPreferredWidth(150); // Event Type
            else if (i == 1) column.setPreferredWidth(250); // Venue
            else if (i == 2) column.setPreferredWidth(150); // Caterer
            else if (i == 3) column.setPreferredWidth(150); // Photographer
            else column.setPreferredWidth(100); // Date
        }

        // Scroll Pane for the table
        JScrollPane scrollPane = new JScrollPane(eventTable);
        scrollPane.setBounds(50, 100, 1200, 150); // Adjusting the table size and placement
        NewLabel.add(scrollPane);

        // Fetch and display event details from the database
        displayEventDetails(model);

        // Back button
        JButton backButton = new JButton("Back");
        backButton.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
        backButton.setBounds(500, 450, 150, 40); // Adjusting back button position
        NewLabel.add(backButton);
        backButton.addActionListener(e -> {
            setVisible(false);
            new Dashboard2().setVisible(true);
        });

        setLayout(null);
        setVisible(true);
    }

    // Method to fetch and display event details from the database
    private void displayEventDetails(DefaultTableModel model) {
        conn c = new conn();  // Assuming you have a connection class 'conn' for database access
        String query = "SELECT * FROM event";  // Adjust the table name and columns as per your schema
        
        try {
            // Execute the query
            ResultSet rs = c.s.executeQuery(query);
            
            // Loop through the results and add them to the table
            while (rs.next()) {
                String eventType = rs.getString("type");
                String eventVenue = rs.getString("venue");
                String eventCaterer = rs.getString("caterer");
                String eventPhotographer = rs.getString("photographer");
                String eventDate = rs.getString("date");
                
                // Add the event data to the table model
                model.addRow(new Object[]{eventType, eventVenue, eventCaterer, eventPhotographer, eventDate});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EventDetails();
    }
}
