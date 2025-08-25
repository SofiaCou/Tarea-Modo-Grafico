/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;

public class GeneradorNumerosApp extends JFrame {
    public GeneradorNumerosApp() {
        setTitle("Generador de Números");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JSpinner spMin = new JSpinner(new SpinnerNumberModel(0, -9999, 9999, 1));
        JSpinner spMax = new JSpinner(new SpinnerNumberModel(10, -9999, 9999, 1));
        JTextField resultado = new JTextField(10);
        resultado.setEditable(false);
        JButton boton = new JButton("Generar");

        boton.addActionListener(e -> {
            int min = (int) spMin.getValue();
            int max = (int) spMax.getValue();
            if (min > max) {
                JOptionPane.showMessageDialog(this, "El mínimo no puede ser mayor que el máximo.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int num = min + (int)(Math.random() * (max - min + 1));
                resultado.setText(String.valueOf(num));
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Mínimo:"));
        panel.add(spMin);
        panel.add(new JLabel("Máximo:"));
        panel.add(spMax);
        panel.add(boton);
        panel.add(resultado);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GeneradorNumerosApp::new);
    }
}

