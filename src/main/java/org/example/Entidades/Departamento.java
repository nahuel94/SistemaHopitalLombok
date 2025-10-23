package org.example.Entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@ToString
@Getter
public class Departamento {
    private final String nombre;
    //Relacion con Hospital
    private Hospital hospital;
    //Relacion con EspecialidadMedica
    private EspecialidadMedica especialidad;
    //Relacion Agregacion con medico
    private final List<Medico> medicos = new ArrayList<>();
    //Relacion con sala
    private final List<Sala> salas = new ArrayList<>();

    //Metodo constructor
    @Builder(toBuilder = true)
    private Departamento(String nombre, EspecialidadMedica especialidad){
        this.nombre = validarString(nombre, "El nombre del departamento no puede ser nulo no vacio");
        this.especialidad = Objects.requireNonNull(especialidad, "La especialidad medica no debe ser nula ni vacia");
    }
    //Metodo setHospital
    /**
     Un hospital puede tener varios departamentos, pero una instancia departamento no puede pertenecer a distintas
     instancias de hospital
     **/
    public void setHospital(Hospital hospital){
        if(this.hospital != hospital){
            if(this.hospital != null){
                this.hospital.getInternalDepartamento().remove(this);
            }
            this.hospital = hospital;
            if (hospital != null){
                hospital.getInternalDepartamento().add(this);
            }
        }
    }
    //Metodo agregar medicos
    public void agregarMedico(Medico medico){
        if(medico != null && !medicos.contains(medico)){
            medicos.add(medico);
            medico.setDepartamento(this);
        }
    }
    //Metodo crear sala
    public Sala crearSala(String numero, String tipo) {
        Sala sala = new Sala(numero, tipo, this);
        salas.add(sala);
        return sala;
    }
    //Metodo para validar
    public String validarString(String valor, String mensajeError){
        Objects.requireNonNull(valor, mensajeError);
        if(valor.trim().isEmpty()){
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }
}
