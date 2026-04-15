package controlador;

import modelo.Data;
import modelo.Persona;
import modelo.Procesos;
import vista.VistaAcercaDe;
import vista.VistaConsulta;
import vista.VistaFormulario;

import java.util.ArrayList;

public class Controlador {

    private VistaFormulario vistaFormulario;
    private VistaConsulta   vistaConsulta;
    private VistaAcercaDe   vistaAcercaDe;
    private Procesos        procesos;
    private Data data;

    // Estructura de datos para guardar personas
    private ArrayList<Persona> listaPersonas = new ArrayList<>();

    // ── Setters ─────────────────────────────────────────────
    public void setVistaFormulario(VistaFormulario vistaFormulario) {
        this.vistaFormulario = vistaFormulario;
    }

    public void setVistaConsulta(VistaConsulta vistaConsulta) {
        this.vistaConsulta = vistaConsulta;
    }

    public void setVistaAcercaDe(VistaAcercaDe vistaAcercaDe) {
        this.vistaAcercaDe = vistaAcercaDe;
    }

    public void setProcesos(Procesos procesos) {
        this.procesos = procesos;
    }

    // ── Mostrar ventanas ────────────────────────────────────
    public void mostrarVistaFormulario() {
        vistaFormulario.setVisible(true);
    }

    public void mostrarVistaConsulta() {
        vistaConsulta.actualizarDatos();
        vistaConsulta.setVisible(true);
    }

    public void mostrarVistaAcercaDe() {
        vistaAcercaDe.setVisible(true);
    }

    // ── Recibe la persona desde la vista y la guarda ────────
    public void registrarPersona(Persona persona) {
        
        data.getListaPersonas().add(persona);
    }

    // ── Retorna la última persona registrada ────────────────
    public Persona getUltimaPersona() {
        if (listaPersonas.isEmpty()) return null;
        return listaPersonas.get(listaPersonas.size() - 1);
    }

    public boolean hayRegistro() {
        return !listaPersonas.isEmpty();
    }
    
    public double calcularIMC(double peso, double altura) {
    	return procesos.calcularIMC(peso, altura);
    }
    
    public String clasificarIMC(double imc) {
    	return procesos.clasificarIMC(imc);
    }

	public void setData(Data data) {
		// TODO Auto-generated method stub
		this.data = data;
	}
	
	public ArrayList<Persona> getListaPersonas() {
		return data.getListaPersonas();
	}
}
