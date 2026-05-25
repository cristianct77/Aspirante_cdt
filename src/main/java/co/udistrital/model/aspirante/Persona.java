package co.udistrital.model.aspirante;

import java.io.Serializable;
import java.util.Objects;

public class Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id_p;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;

    public Persona() {}

    public Persona(Long id_p, String nombres, String apellidos,
                   String telefono, String correo) {
        this.id_p = id_p;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
    }

    public Long getId_p() { return id_p; }
    public void setId_p(Long id_p) { this.id_p = id_p; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public int hashCode() { return Objects.hash(id_p); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Persona)) return false;
        Persona other = (Persona) obj;
        return Objects.equals(id_p, other.id_p);
    }

    @Override
    public String toString() {
        return "Persona [id=" + id_p + ", nombres=" + nombres +
               ", apellidos=" + apellidos + ", telefono=" + telefono +
               ", correo=" + correo + "]";
    }
}
