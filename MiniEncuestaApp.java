/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;

public class MiniEncuestaApp extends JFrame {
    public MiniEncuestaApp() {
        setTitle("Mini Encuesta");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Radios
        JRadioButton win = new JRadioButton("Windows");
        JRadioButton linux = new JRadioButton("Linux");
        JRadioButton mac = new JRadioButton("Mac");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(win); grupo.add(linux); grupo.add(mac);

        // Checks
        JCheckBox prog = new JCheckBox("Programación");
        JCheckBox dis = new JCheckBox("Diseño gráfico");
        JCheckBox admin = new JCheckBox("Administración");

        // Slider
        JSlider slider = new JSlider(0, 10, 0);
        JLabel lblHoras = new JLabel("0");
        slider.addChangeListener(e -> lblHoras.setText("" + slider.getValue()));

        JButton boton = new JButton("Generar");
        boton.addActionListener(e -> {
            String so = win.isSelected() ? "Windows" :
                        linux.isSelected() ? "Linux" :
                        mac.isSelected() ? "Mac" : "Ninguno";
            String espec = "";
            if (prog.isSelected()) espec += "Programación ";
            if (dis.isSelected()) espec += "Diseño gráfico ";
            if (admin.isSelected()) espec += "Administración ";
            if (espec.isEmpty()) espec = "Ninguna";

            String mensaje = "Sistema operativo: " + so +
                             "\nEspecialidades: " + espec +
                             "\nHoras en PC: " + slider.getValue();
            JOptionPane.showMessageDialog(this, mensaje);
        });

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Elige un sistema operativo:"));
        panel.add(win); panel.add(linux); panel.add(mac);
        panel.add(new JLabel("Especialidades:"));
        panel.add(prog); panel.add(dis); panel.add(admin);
        panel.add(new JLabel("Horas en PC:"));
        panel.add(slider); panel.add(lblHoras);
        panel.add(boton);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MiniEncuestaApp::new);
    }
}
