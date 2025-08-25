/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import java.awt.*;

public class ImitadorApp extends JFrame {

    public ImitadorApp() {
        setTitle("Imitador - Espejo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2)); // Dos columnas: izquierda y derecha

        // ----- LADO IZQUIERDO (editable) -----
        JTextField txtIzq = new JTextField(15);
        JCheckBox chkIzq = new JCheckBox("Activado");
        JRadioButton rb1Izq = new JRadioButton("Opción A");
        JRadioButton rb2Izq = new JRadioButton("Opción B");
        ButtonGroup grupoIzq = new ButtonGroup();
        grupoIzq.add(rb1Izq); grupoIzq.add(rb2Izq);
        JSpinner spIzq = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        JTextArea areaIzq = new JTextArea(5, 15);

        JPanel panelIzq = new JPanel();
        panelIzq.setLayout(new BoxLayout(panelIzq, BoxLayout.Y_AXIS));
        panelIzq.setBorder(BorderFactory.createTitledBorder("Original"));
        panelIzq.add(new JLabel("Texto:"));
        panelIzq.add(txtIzq);
        panelIzq.add(chkIzq);
        panelIzq.add(rb1Izq);
        panelIzq.add(rb2Izq);
        panelIzq.add(new JLabel("Número:"));
        panelIzq.add(spIzq);
        panelIzq.add(new JScrollPane(areaIzq));

        // ----- LADO DERECHO (espejo, NO editable) -----
        JTextField txtDer = new JTextField(15);
        txtDer.setEditable(false);
        JCheckBox chkDer = new JCheckBox("Activado");
        chkDer.setEnabled(false);
        JRadioButton rb1Der = new JRadioButton("Opción A");
        JRadioButton rb2Der = new JRadioButton("Opción B");
        rb1Der.setEnabled(false);
        rb2Der.setEnabled(false);
        ButtonGroup grupoDer = new ButtonGroup();
        grupoDer.add(rb1Der); grupoDer.add(rb2Der);
        JSpinner spDer = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spDer.setEnabled(false);
        JTextArea areaDer = new JTextArea(5, 15);
        areaDer.setEditable(false);

        JPanel panelDer = new JPanel();
        panelDer.setLayout(new BoxLayout(panelDer, BoxLayout.Y_AXIS));
        panelDer.setBorder(BorderFactory.createTitledBorder("Espejo"));
        panelDer.add(new JLabel("Texto:"));
        panelDer.add(txtDer);
        panelDer.add(chkDer);
        panelDer.add(rb1Der);
        panelDer.add(rb2Der);
        panelDer.add(new JLabel("Número:"));
        panelDer.add(spDer);
        panelDer.add(new JScrollPane(areaDer));

        // ----- EVENTOS (del izquierdo hacia el derecho) -----
        txtIzq.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
        });

        chkIzq.addActionListener(e -> chkDer.setSelected(chkIzq.isSelected()));
        rb1Izq.addActionListener(e -> rb1Der.setSelected(true));
        rb2Izq.addActionListener(e -> rb2Der.setSelected(true));
        spIzq.addChangeListener(e -> spDer.setValue(spIzq.getValue()));
        areaIzq.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
        });

        // Añadir paneles al Frame
        add(panelIzq);
        add(panelDer);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ImitadorApp::new);
    }
}
