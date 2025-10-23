package org.example.Entidades;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
@ToString(exclude = {"paciente", "fechaCreacion"})
@Getter
public class HistoriaClinica {
    private final String numeroHistoria;
    private final LocalDateTime fechaCreacion;
    //Relacion con paciente
    private final Paciente paciente;
    private final List<String> diagnosticos = new ArrayList<>();
    private final List<String> tratamientos = new ArrayList<>();
    private final List<String> alergias = new ArrayList<>();

    //Metodo constructor
    public HistoriaClinica(Paciente paciente) {
        this.paciente = Objects.requireNonNull(paciente, "El paciente no puede ser nulo");
        this.fechaCreacion = LocalDateTime.now();
        this.numeroHistoria = generarNumeroHistoria();
    }
    public void agregarDiagnostico(String diagnostico){
        if(diagnostico != null && !diagnostico.trim().isEmpty()) {
            this.diagnosticos.add(diagnostico);
        }
    }
    public void agregarTratamiento(String diagnostico){
        if(diagnostico != null && !diagnostico.trim().isEmpty()) {
            this.diagnosticos.add(diagnostico);
        }
    }
    public void agregarAlergia(String diagnostico){
        if(diagnostico != null && !diagnostico.trim().isEmpty()) {
            this.diagnosticos.add(diagnostico);
        }
    }
    //Metodo que genera el numero de historia
    private String generarNumeroHistoria(){
        return "HC-" + paciente.getDni() + "-" + fechaCreacion.getYear();
    }
}
