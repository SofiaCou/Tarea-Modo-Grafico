/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class SelectorFicheroApp extends JFrame {

    public SelectorFicheroApp() {
        setTitle("Selector de Ficheros .txt");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField campoRuta = new JTextField(25);
        campoRuta.setEditable(false); // Solo mostrar, no escribir
        JButton boton = new JButton("Buscar archivo");

        boton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            // Filtro: solo txt
            FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt");
            chooser.setFileFilter(filtro);

            int opcion = chooser.showOpenDialog(this);
            if (opcion == JFileChooser.APPROVE_OPTION) {
                File archivo = chooser.getSelectedFile();
                campoRuta.setText(archivo.getAbsolutePath());
            }
        });

        JPanel panel = new JPanel();
        panel.add(campoRuta);
        panel.add(boton);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SelectorFicheroApp::new);
    }
}
