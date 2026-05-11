package com.mycompany.jsandwich1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwich1 extends JFrame {

    private JLabel titleLabel, ingredientLabel, breadLabel, priceLabel, resultLabel;
    private JList<String> ingredientList, breadList;
    private JScrollPane ingredientScroll, breadScroll;
    private JButton priceButton;

    public JSandwich1() {
        initComponents();
    }

    private void initComponents() {

        // === Frame Setup ===
        setTitle("Sublime Sandwich Shop");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // === Title ===
        titleLabel = new JLabel("Sublime Sandwich Shop");
        titleLabel.setBounds(120, 15, 250, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // === Ingredient Label ===
        ingredientLabel = new JLabel("Choose Ingredient:");
        ingredientLabel.setBounds(30, 60, 150, 25);
        add(ingredientLabel);

        // === Ingredient List ===
        String[] ingredients = {
            "Chicken - R65.00",
            "Beef - R80.00",
            "Vegetables - R35.00"
        };
        ingredientList = new JList<>(ingredients);
        ingredientList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ingredientScroll = new JScrollPane(ingredientList);
        ingredientScroll.setBounds(30, 90, 180, 80);
        add(ingredientScroll);

        // === Bread Label ===
        breadLabel = new JLabel("Choose Bread:");
        breadLabel.setBounds(250, 60, 150, 25);
        add(breadLabel);

        // === Bread List ===
        String[] breads = {
            "Rye - R10.00",
            "White - R20.00",
            "Whole Wheat - R27.00",
            "Sourdough - R28.00"
        };
        breadList = new JList<>(breads);
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadScroll = new JScrollPane(breadList);
        breadScroll.setBounds(240, 90, 180, 80);
        add(breadScroll);

        // === Price Label (static) ===
        priceLabel = new JLabel("Total Price:");
        priceLabel.setBounds(30, 210, 100, 25);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(priceLabel);

        // === Result Label (shows price) ===
        resultLabel = new JLabel("R0.00");
        resultLabel.setBounds(140, 210, 200, 25);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setForeground(Color.BLUE);
        add(resultLabel);

        // === Get Price Button ===
        priceButton = new JButton("Get Price");
        priceButton.setBounds(160, 270, 120, 35);
        add(priceButton);

        // === Button Action ===
        priceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculatePrice();
            }
        });
    }

    private void calculatePrice() {

        // Check ingredient selected
        if (ingredientList.isSelectionEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Please select an ingredient!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check bread selected
        if (breadList.isSelectionEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Please select a bread type!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Ingredient prices
        double ingredientPrice = 0;
        int ingredientIndex = ingredientList.getSelectedIndex();
        if (ingredientIndex == 0) ingredientPrice = 65.00;
        else if (ingredientIndex == 1) ingredientPrice = 80.00;
        else if (ingredientIndex == 2) ingredientPrice = 35.00;

        // Bread prices
        double breadPrice = 0;
        int breadIndex = breadList.getSelectedIndex();
        if (breadIndex == 0) breadPrice = 10.00;
        else if (breadIndex == 1) breadPrice = 20.00;
        else if (breadIndex == 2) breadPrice = 27.00;
        else if (breadIndex == 3) breadPrice = 28.00;

        // Total
        double total = ingredientPrice + breadPrice;
        resultLabel.setText(String.format("R%.2f", total));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new JSandwich1().setVisible(true);
            }
        });
    }
}