package test2;

import javax.swing.*;
import java.awt.*;

public class LibraryGUI extends JFrame {

    private JTextArea outputArea;

    public LibraryGUI() {
        setTitle("Library System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Buttons
        JPanel topPanel = new JPanel();

        JButton showBooks = new JButton("Show Books");
        JButton addBook = new JButton("Add Book");
        JButton updateBook = new JButton("Update Book Year");
        JButton deleteBook = new JButton("Delete Book");

        JButton showPatrons = new JButton("Show Patrons");
        JButton addPatron = new JButton("Add Patron");
        JButton updatePatron = new JButton("Update Patron Phone");
        JButton deletePatron = new JButton("Delete Patron");

        topPanel.add(showBooks);
        topPanel.add(addBook);
        topPanel.add(updateBook);
        topPanel.add(deleteBook);
        topPanel.add(showPatrons);
        topPanel.add(addPatron);
        topPanel.add(updatePatron);
        topPanel.add(deletePatron);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button actions
        showBooks.addActionListener(e -> BookRepository.printAllBooks(outputArea));
        addBook.addActionListener(e -> addBookDialog());
        updateBook.addActionListener(e -> updateBookDialog());
        deleteBook.addActionListener(e -> deleteBookDialog());

        showPatrons.addActionListener(e -> LibraryPatrons.printAllPatrons(outputArea));
        addPatron.addActionListener(e -> addPatronDialog());
        updatePatron.addActionListener(e -> updatePatronDialog());
        deletePatron.addActionListener(e -> deletePatronDialog());
    }

    private void addBookDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Book ID:"));
            String name = JOptionPane.showInputDialog(this, "Enter Book Name:");
            String author = JOptionPane.showInputDialog(this, "Enter Author:");
            int year = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Year:"));

            BookRepository.addBook(id, name, author, year);
            JOptionPane.showMessageDialog(this, "Book added!");
            BookRepository.printAllBooks(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updateBookDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Book ID to update:"));
            int year = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter new Year:"));

            BookRepository.updateBookYear(id, year);
            JOptionPane.showMessageDialog(this, "Book updated!");
            BookRepository.printAllBooks(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteBookDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Book ID to delete:"));

            BookRepository.deleteBook(id);
            JOptionPane.showMessageDialog(this, "Book deleted!");
            BookRepository.printAllBooks(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void addPatronDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Patron ID:"));
            String name = JOptionPane.showInputDialog(this, "Enter Patron Name:");
            String phone = JOptionPane.showInputDialog(this, "Enter Phone Number:");

            LibraryPatrons.addPatron(id, name, phone);
            JOptionPane.showMessageDialog(this, "Patron added!");
            LibraryPatrons.printAllPatrons(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updatePatronDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Patron ID to update:"));
            String phone = JOptionPane.showInputDialog(this, "Enter new Phone Number:");

            LibraryPatrons.updatePatronPhone(id, phone);
            JOptionPane.showMessageDialog(this, "Patron updated!");
            LibraryPatrons.printAllPatrons(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deletePatronDialog() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Patron ID to delete:"));

            LibraryPatrons.deletePatron(id);
            JOptionPane.showMessageDialog(this, "Patron deleted!");
            LibraryPatrons.printAllPatrons(outputArea);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
