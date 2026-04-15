package controlador;

import modelo.Data;
import modelo.Procesos;
import vista.VistaAcercaDe;
import vista.VistaConsulta;
import vista.VistaFormulario;

public class Relaciones {

	public Relaciones() {

		// 1. Instanciar clases
		VistaFormulario vistaFormulario = new VistaFormulario();
		VistaConsulta vistaConsulta = new VistaConsulta();
		VistaAcercaDe vistaAcercaDe = new VistaAcercaDe();
		Procesos misProcesos = new Procesos();
		Controlador miControlador = new Controlador();
		Data data = new Data();
		// 2. Conectar vistas y modelo con el controlador
		vistaFormulario.setControlador(miControlador);
		vistaConsulta.setControlador(miControlador);
		misProcesos.setControlador(miControlador);

		// 3. Conectar el controlador con vistas y modelo
		miControlador.setVistaFormulario(vistaFormulario);
		miControlador.setVistaConsulta(vistaConsulta);
		miControlador.setVistaAcercaDe(vistaAcercaDe);
		miControlador.setProcesos(misProcesos);
		miControlador.setData(data);

		// 4. Mostrar ventana principal
		miControlador.mostrarVistaFormulario();
	}
}
