package co.udistrital.controller.CDT;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.udistrital.model.aspirante.Persona;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("cdt")
@ViewScoped
public class CDTBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // Variables 
    private Double inversion;
    private Double interes;
    private Double plazo;

    private Double ganancia;
    private Double gananciaNeta;
    private Double valorFuturo;
    private Double impuesto;

    // Constantes
    private static final double ANIO = 360.0;
    private static final double TASA_IMPUESTO = 0.04;

    // Titular 
    private Persona titular = new Persona();

    // Lista de personas
    private List<Persona> personas = new ArrayList<>();

    
    private String nombreCompleto;
    private String telefonoTitular;
    private String correoTitular;

    public CDTBean() {
    }

    // Método para calcular CDT
    public void calcular() {

        if (inversion != null && interes != null && plazo != null) {


            ganancia = inversion *
                    ((interes / 100.0) * (plazo / ANIO));

            // Impuesto del 4%
            impuesto = ganancia * TASA_IMPUESTO;

            // Ganancia neta
            gananciaNeta = ganancia - impuesto;

            // Valor final
            valorFuturo = inversion + gananciaNeta;

            // Datos del titular
            nombreCompleto = titular.getNombres() + " " + titular.getApellidos();

            telefonoTitular = titular.getTelefono();

            correoTitular = titular.getCorreo();

            // Guardar persona en lista
            personas.add(new Persona(
                    titular.getId_p(),
                    titular.getNombres(),
                    titular.getApellidos(),
                    titular.getTelefono(),
                    titular.getCorreo()
            ));
        }

        // Limpiar formulario
        inversion = null;
        interes = null;
        plazo = null;

        titular = new Persona();
    }



    public Double getInversion() {
        return inversion;
    }

    public void setInversion(Double inversion) {
        this.inversion = inversion;
    }

    public Double getInteres() {
        return interes;
    }

    public void setInteres(Double interes) {
        this.interes = interes;
    }

    public Double getPlazo() {
        return plazo;
    }

    public void setPlazo(Double plazo) {
        this.plazo = plazo;
    }

    public Double getGanancia() {
        return ganancia;
    }

    public Double getGananciaNeta() {
        return gananciaNeta;
    }

    public Double getValorFuturo() {
        return valorFuturo;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefonoTitular() {
        return telefonoTitular;
    }

    public String getCorreoTitular() {
        return correoTitular;
    }
}
