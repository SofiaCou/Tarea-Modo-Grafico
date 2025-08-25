/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class MenuFicheroApp extends JFrame {

    public MenuFicheroApp() {
        setTitle("Menú de Ficheros");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField campoRuta = new JTextField(25);
        campoRuta.setEditable(false);

        // ----- Menú -----
        JMenuBar barraMenu = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemAbrir = new JMenuItem("Abrir");
        JMenuItem itemSalir = new JMenuItem("Salir");

        // Acción Abrir
        itemAbrir.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt");
            chooser.setFileFilter(filtro);

            int opcion = chooser.showOpenDialog(this);
            if (opcion == JFileChooser.APPROVE_OPTION) {
                File archivo = chooser.getSelectedFile();
                campoRuta.setText(archivo.getAbsolutePath());
            }
        });

        // Acción Salir
        itemSalir.addActionListener(e -> System.exit(0));

        // Construcción del menú
        menuArchivo.add(itemAbrir);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);

        setJMenuBar(barraMenu);

        // Panel principal
        JPanel panel = new JPanel();
        panel.add(campoRuta);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuFicheroApp::new);
    }
}
