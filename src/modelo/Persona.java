package modelo;

public class Persona {

    private String nombre;
    private int    edad;
    private double peso;
    private double estatura;
    private double imc;
    private String estado;

    // ── Constructor ─────────────────────────────────────────
    public Persona(String nombre, int edad, double peso, double estatura) {
        this.nombre   = nombre;
        this.edad     = edad;
        this.peso     = peso;
        this.estatura = estatura;
    }

    // ── Getters ─────────────────────────────────────────────
    public String getNombre()   { return nombre;   }
    public int    getEdad()     { return edad;      }
    public double getPeso()     { return peso;      }
    public double getEstatura() { return estatura;  }
    public double getImc()      { return imc;       }
    public String getEstado()   { return estado;    }

    // ── Setters ─────────────────────────────────────────────
    public void setNombre(String nombre)     { this.nombre   = nombre;   }
    public void setEdad(int edad)            { this.edad     = edad;     }
    public void setPeso(double peso)         { this.peso     = peso;     }
    public void setEstatura(double estatura) { this.estatura = estatura; }
    public void setImc(double imc)           { this.imc      = imc;      }
    public void setEstado(String estado)     { this.estado   = estado;   }
}