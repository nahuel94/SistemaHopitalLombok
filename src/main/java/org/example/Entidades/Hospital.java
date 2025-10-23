package org.example.Entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
//@Builder(toBuilder = true)
@ToString(exclude = "departamentos")
@Getter
public class Hospital {
    private final String nombre;
    private final String direccion;
    private final String telefono;
    //Relacion de Aregacion con Departamento
   // @Builder.Default
    private List<Departamento> departamentos = new ArrayList<>();
    //Relacionde agregacion Hopital Paciente
    private List<Paciente> pacientes = new ArrayList<>();

    //Metodo constructorS
    public Hospital(String nombre, String direccion, String telefono)  {
         this.nombre = validarString(nombre,"El nombre del hospital no puede ser nulo ni vacio");
         this.direccion= validarString(direccion, "La direccion no puede ser nula ni vacia");
         this.telefono= validarString(telefono, "El telefono no puede ser nulo ni vacio");
         //this.departamentos = departamentos;

    }
    // Builder personalizado que usa el constructor anterior
    //@Builder(toBuilder = true)
   // public static Hospital crearHospital(String nombre, String direccion, String telefono) {
    //    return new Hospital(nombre, direccion, telefono);
   // }
    //Metodo para agregar el departamento
    public void agregarDepartamento(Departamento departamento){
        if(departamento != null && !departamentos.contains(departamento)){
            departamentos.add(departamento);
            departamento.setHospital(this);
        }
    }
    public void agregarPaciente(Paciente paciente){
        if(paciente!=null && !pacientes.contains(paciente)){
            this.pacientes.add(paciente);
            paciente.setHospital(this);
        }
    }
    //Metodo que devuelve los departamentos que tiene hospital
    List<Departamento> getInternalDepartamento(){
        return departamentos;
    }
    //Metodo que devuelve los paciente que tiene hopital
    List<Paciente> getInternalPacientes(){
        return pacientes;
    };
    //Metodo para validar
    private static String validarString(String valor, String mensajeError)  {
        Objects.requireNonNull(valor, mensajeError);
        if(valor.trim().isEmpty()){
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }
}
