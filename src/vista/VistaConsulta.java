package vista;

import controlador.Controlador;
import modelo.Persona;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class VistaConsulta extends JFrame {

    private Controlador controlador;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VistaConsulta() {
        construirVentana();
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
    }

    private void construirVentana() {

        setTitle("IMC - Consulta de datos");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Título ───────────────────────────────────────────────────
        JLabel titulo = new JLabel("Personas Registradas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));

        // ── Modelo de tabla (columnas fijas, filas vacías al inicio) ──
        String[] columnas = {"Nombre", "Edad", "Peso (kg)", "Estatura (m)", "IMC", "Clasificación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla de solo lectura
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);

        // Centrar todas las columnas
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        // Renderer con color en columna "Clasificación" (índice 5)
        tabla.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {

                super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, col);
                setHorizontalAlignment(SwingConstants.CENTER);

                if (!isSelected) {
                    String clasificacion = value != null ? value.toString() : "";
                    switch (clasificacion) {
                        case "Bajo peso": setForeground(Color.BLUE);             break;
                        case "Normal":    setForeground(new Color(0, 128, 0));   break;
                        case "Sobrepeso": setForeground(Color.ORANGE);           break;
                        case "Obesidad":  setForeground(Color.RED);              break;
                        default:          setForeground(Color.BLACK);            break;
                    }
                } else {
                    setForeground(tabla.getSelectionForeground());
                }
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        // ── Botón cerrar ─────────────────────────────────────────────
        JButton btnCerrar = new JButton("Cerrar");
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        panelBoton.add(btnCerrar);
        btnCerrar.addActionListener(e -> dispose());

        add(titulo,     BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }

    // ── Llamado desde el controlador antes de mostrar la ventana ────
    public void actualizarDatos() {
        // Limpiar filas anteriores
        modeloTabla.setRowCount(0);

        ArrayList<Persona> lista = controlador.getListaPersonas();

        for (Persona p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getNombre(),
                p.getEdad() + " años",
                p.getPeso() + " kg",
                p.getEstatura() + " m",
                String.format("%.2f", p.getImc()),
                p.getEstado()
            });
        }
    }
}