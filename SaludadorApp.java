
import javax.swing.*;

public class SaludadorApp extends JFrame {
    public SaludadorApp() {
        setTitle("Saludador");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel label = new JLabel("Escribe un nombre:");
        JTextField campo = new JTextField(20);
        JButton boton = new JButton("¡Saludar!");

        boton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "¡Hola " + campo.getText() + "!")
        );

        JPanel panel = new JPanel();
        panel.add(label);
        panel.add(campo);
        panel.add(boton);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SaludadorApp::new);
    }
}
