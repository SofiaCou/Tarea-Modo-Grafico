/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;

public class PeliculasApp extends JFrame {
    public PeliculasApp() {
        setTitle("Películas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JComboBox<String> combo = new JComboBox<>();
        JTextField campo = new JTextField(15);
        JButton boton = new JButton("Añadir");

        boton.addActionListener(e -> {
            String titulo = campo.getText().trim();
            if (!titulo.isEmpty()) {
                combo.addItem(titulo);
                campo.setText("");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Películas:"));
        panel.add(combo);
        panel.add(campo);
        panel.add(boton);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PeliculasApp::new);
    }
}
