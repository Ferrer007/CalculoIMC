package vista;

import javax.swing.*;
import java.awt.*;

public class VistaAcercaDe extends JFrame {

    public VistaAcercaDe() {
        construirVentana();
    }

    private void construirVentana() {

        setTitle("Acerca de");
        setSize(400, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel titulo = new JLabel("Información del Desarrollador", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 15));

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        panel.add(new JLabel("Desarrollador:"));
        panel.add(new JLabel("Juan David Ferrer Castillo"));
        panel.add(new JLabel("Programa:"));
        panel.add(new JLabel("ADSO"));
        panel.add(new JLabel("Fecha:"));
        panel.add(new JLabel("2026"));
        panel.add(new JLabel("Aplicación:"));
        panel.add(new JLabel("Calculadora de IMC"));
        panel.add(new JLabel("Descripción:"));
        panel.add(new JLabel("Sistema MVC + POO en Java"));

        JButton btnCerrar = new JButton("Cerrar");
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.add(btnCerrar);
        btnCerrar.addActionListener(e -> dispose());

        add(titulo,     BorderLayout.NORTH);
        add(panel,      BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }
}
