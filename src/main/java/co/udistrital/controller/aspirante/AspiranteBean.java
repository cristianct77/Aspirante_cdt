package co.udistrital.controller.aspirante;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import co.udistrital.model.aspirante.Aspirante;
import co.udistrital.model.aspirante.AspiranteDAO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("asp")
@RequestScoped
public class AspiranteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Aspirante dto = new Aspirante();
    private ArrayList<Aspirante> listaAs = AspiranteDAO.lista_A;
    private List<String> programas;

    public AspiranteBean() {
        programas = new ArrayList<>();
        programas.add("Ingeniería de Sistemas");
        programas.add("Ingeniería Industrial");
        programas.add("Ingeniería de Telemática");
    }

    public Aspirante getDto() { return dto; }
    public void setDto(Aspirante dto) { this.dto = dto; }

    public ArrayList<Aspirante> getListaAs() { return listaAs; }
    public List<String> getProgramas() { return programas; }

    public void registrar() {
        dto.setFecha_reg(LocalDate.now());

        boolean existe = listaAs.stream()
                .anyMatch(a -> a.getId_p().equals(dto.getId_p()));

        if (existe) {
            FacesContext.getCurrentInstance().addMessage("aspiranteForm:id_p",
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "El número de identificación ya está registrado."));
            return;
        }

        if (dto.getProgramaAcademico() == null || dto.getProgramaAcademico().isEmpty()) {
            FacesContext.getCurrentInstance().addMessage("aspiranteForm:prog",
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "Debe seleccionar un programa válido."));
            return;
        }

        // contador global del DAO
        AspiranteDAO.contadorGlobal++;
        dto.setIdRegistro(AspiranteDAO.contadorGlobal);

        listaAs.add(dto);

        System.out.println("Se registró: " + dto);

        dto = new Aspirante();
    }
}


