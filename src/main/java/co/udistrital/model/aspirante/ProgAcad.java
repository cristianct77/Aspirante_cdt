package co.udistrital.model.aspirante;

import java.io.Serializable;
import java.util.Objects;

public class ProgAcad implements Serializable {

    private static final long serialVersionUID = 1L;

    private int cod;
    private String nombre_prog;

    public ProgAcad() {
        this.cod = -1;
        this.nombre_prog = "";
    }

    public ProgAcad(int cod, String nombre_prog) {
        this.cod = cod;
        this.nombre_prog = nombre_prog;
    }

    public int getCod() { return cod; }
    public void setCod(int cod) { this.cod = cod; }

    public String getNombre_prog() { return nombre_prog; }
    public void setNombre_prog(String nombre_prog) { this.nombre_prog = nombre_prog; }

    // ✅ Comparación por código para que JSF reconozca el objeto seleccionado
    @Override
    public int hashCode() { return Objects.hash(cod); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ProgAcad)) return false;
        ProgAcad other = (ProgAcad) obj;
        return cod == other.cod;
    }

    @Override
    public String toString() {
        return nombre_prog != null ? nombre_prog : "Sin programa";
    }
}


