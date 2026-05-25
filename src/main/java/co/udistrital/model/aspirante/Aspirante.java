package co.udistrital.model.aspirante;

import java.io.Serializable;
import java.time.LocalDate;

public class Aspirante extends Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idRegistro;
    private LocalDate fecha_reg;
    private String programaAcademico; 

    public Aspirante() {
        super();
        this.programaAcademico = "";
    }

    public Aspirante(Long id_p, String nombres, String apellidos,
                     String telefono, String correo,
                     LocalDate fecha_reg, String programaAcademico) {
        super(id_p, nombres, apellidos, telefono, correo);
        this.fecha_reg = fecha_reg;
        this.programaAcademico = programaAcademico;
    }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public LocalDate getFecha_reg() { return fecha_reg; }
    public void setFecha_reg(LocalDate fecha_reg) { this.fecha_reg = fecha_reg; }

    public String getProgramaAcademico() { return programaAcademico; }
    public void setProgramaAcademico(String programaAcademico) { this.programaAcademico = programaAcademico; }

    @Override
    public String toString() {
        return "Aspirante [registro=" + idRegistro +
               ", id=" + getId_p() +
               ", nombres=" + getNombres() +
               ", apellidos=" + getApellidos() +
               ", telefono=" + getTelefono() +
               ", correo=" + getCorreo() +
               ", fecha_reg=" + fecha_reg +
               ", programa=" + programaAcademico +
               "]";
    }
}

