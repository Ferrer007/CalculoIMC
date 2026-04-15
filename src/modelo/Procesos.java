package modelo;

import controlador.Controlador;

public class Procesos {

    private Controlador controlador;

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
    }

    // ── Calcular IMC ────────────────────────────────────────
    public double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    // ── Clasificar IMC ──────────────────────────────────────
    public String clasificarIMC(double imc) {
        if (imc < 18.5)      return "Bajo peso";
        else if (imc < 25.0) return "Normal";
        else if (imc < 30.0) return "Sobrepeso";
        else                 return "Obesidad";
    }
}
