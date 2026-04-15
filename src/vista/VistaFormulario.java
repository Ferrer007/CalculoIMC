package vista;

import controlador.Controlador;
import modelo.Persona;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VistaFormulario extends JFrame {

	private Controlador controlador;

	private JTextField campNombre;
	private JTextField campEdad;
	private JTextField campPeso;
	private JTextField campEstatura;

	public VistaFormulario() {
		construirVentana();
	}

	public void setControlador(Controlador controlador) {
		this.controlador = controlador;
	}

	private void construirVentana() {

		setTitle("IMC - Registro de datos");
		setSize(400, 420);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);

		JLabel titulo = new JLabel("Calculadora de IMC", SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 16));

		JPanel panel = new JPanel(new GridLayout(7, 2, 10, 12));
		panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

		campNombre = new JTextField();
		campEdad = new JTextField();
		campPeso = new JTextField();
		campEstatura = new JTextField();

		JButton btnGuardar = new JButton("Calcular y Guardar");
		JButton btnConsulta = new JButton("Ver Consulta");
		JButton btnLimpiar = new JButton("Limpiar");
		JButton btnAcerca = new JButton("Acerca de");

		panel.add(new JLabel("Nombre:"));
		panel.add(campNombre);
		panel.add(new JLabel("Edad:"));
		panel.add(campEdad);
		panel.add(new JLabel("Peso (kg):"));
		panel.add(campPeso);
		panel.add(new JLabel("Estatura (m):"));
		panel.add(campEstatura);
		panel.add(btnGuardar);
		panel.add(btnConsulta);
		panel.add(btnLimpiar);
		panel.add(new JLabel());

		JPanel panelAcerca = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelAcerca.add(btnAcerca);

		add(titulo, BorderLayout.NORTH);
		add(panel, BorderLayout.CENTER);
		add(panelAcerca, BorderLayout.SOUTH);

		// ── Botón Guardar: valida aquí en la vista ──────────
		btnGuardar.addActionListener((ActionEvent e) -> {

			// Validar nombre
			String nombre = campNombre.getText().trim();
			if (nombre.isEmpty()) {
				JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.", "Error",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// Validar edad
			int edad;
			try {
				edad = Integer.parseInt(campEdad.getText().trim());
				if (edad <= 0)
					throw new NumberFormatException();
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "La edad debe ser un número entero mayor que 0.", "Error",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// Validar peso
			double peso;
			try {
				peso = Double.parseDouble(campPeso.getText().trim());
				if (peso <= 0)
					throw new NumberFormatException();
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "El peso debe ser un número mayor que 0 (ej: 70.5).", "Error",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// Validar estatura
			double estatura;
			try {
				estatura = Double.parseDouble(campEstatura.getText().trim());
				if (estatura <= 0)
					throw new NumberFormatException();
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "La estatura debe ser un número mayor que 0 (ej: 1.75).", "Error",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// Todo válido: crear persona y pasarla al controlador
			Persona persona = new Persona(nombre, edad, peso, estatura);
			double imc = controlador.calcularIMC(peso, estatura);
			String estado = controlador.clasificarIMC(imc);
			persona.setImc(imc);
			persona.setEstado(estado);
			controlador.registrarPersona(persona);

			// Mostrar resultado con los datos que el controlador ya calculó
			Persona registrada = persona;
			;
			JOptionPane.showMessageDialog(
					this, "Persona creada con exito", "Aviso", JOptionPane.INFORMATION_MESSAGE);
		});

		btnConsulta.addActionListener((ActionEvent e) -> {
			
			controlador.mostrarVistaConsulta();
		});

		btnLimpiar.addActionListener((ActionEvent e) -> limpiarFormulario());

		btnAcerca.addActionListener((ActionEvent e) -> controlador.mostrarVistaAcercaDe());
	}

	public void limpiarFormulario() {
		campNombre.setText("");
		campEdad.setText("");
		campPeso.setText("");
		campEstatura.setText("");
		campNombre.requestFocus();
	}
}