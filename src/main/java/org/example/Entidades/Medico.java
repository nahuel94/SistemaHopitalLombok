package org.example.Entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

//@ToString(callSuper = true,exclude = "departamento")
//@SuperBuilder(toBuilder = true)
@Getter
public class Medico extends Persona{
    //Ensale bidireccional con departamento
    private Departamento departamento;
    //Relación de composición con matrícula
    private Matricula matricula;
    //Relacion con especialidaMedica
    private EspecialidadMedica especialidad;
    //Clase asosiativoa medico y paciente
    private List<Cita> citas = new ArrayList<>();


    //Metodo constructor
    public Medico(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre,String numeroMatricula,EspecialidadMedica especialidad){
        super(nombre,apellido,dni,fechaNacimiento,tipoSangre);
        this.matricula = new Matricula(numeroMatricula);
        this.especialidad = Objects.requireNonNull(especialidad, "La especialidad medica no debe ser nula ni vacía");
    }
    //Metodo setDepartamento lo que hace es enlazar un médico con un departamento, este metodo es utilizado por departamento
    public void setDepartamento(Departamento departamento){
        if(this.departamento != departamento){
            this.departamento = departamento;
        }
    }
    //Metdo para agregar citas
    public void addCita(Cita cita){this.citas.add(cita);}
    //Metodo que devuelve las citas
    public List<Cita> getCitas(){
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }
}
