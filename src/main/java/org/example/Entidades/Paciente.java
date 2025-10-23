package org.example.Entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
@ToString(exclude = "hospital")
//@SuperBuilder(toBuilder = true)
@Getter
public class Paciente extends Persona{
    private String telefono;
    private String direccion;
    //Realacion con HistoriaClinica
    private HistoriaClinica historiaClinica;
    //Clase asosiativa entre paciente y medico
    private final List<Cita> citas = new ArrayList<>();
    //Relacion con enum estadocita
    private EstadoCita estado;
    //Bidireccionalidad Hospital Paciente
    private Hospital hospital;
    //Metodo constructor
    public Paciente(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String telefono, String direccion){
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.telefono = validarString(telefono,"El telefono no puede ser nulo ni vacio");
        this.direccion = validarString(direccion,"La direcion no puede ser nula ni vacia");
       //Cuando se crea un paciente se genera automaticamente la historia clinica
        this.historiaClinica = new HistoriaClinica(this);
        //Cuando la cita se crea esta esta en programada
        this.estado = EstadoCita.PROGRAMADA;
    }
    //Builder personalizado
    //@Builder(toBuilder = true)
    //public static Paciente crearPaciente(String nombre, String apellido, String dni,
    //                                     LocalDate fechaNacimiento, TipoSangre tipoSangre,
    //                                     String telefono, String direccion) {
//
      //   return new Paciente(nombre, apellido, dni, fechaNacimiento, tipoSangre, telefono, direccion);
   // }
    //Metodo para agregar ictas
    public void addCita(Cita cita){this.citas.add(cita);}

    //Metodo que devuelve las citas
    //en este caso devuelve una copia de las citas, en donde unmodifiableList retorna una excepcion UnsupportedOperationException
    //cuando se quiere modificar algun elemento de la lista
    public List<Cita> getCitas() {
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }
    //Metodo set para agregar cita
    public void setEstado(EstadoCita cita){
        this.estado = Objects.requireNonNull(estado, "El estado no puede ser nulo");
    }
    //Metodo que devuelve historia clinica
    public HistoriaClinica getHistoriaClinica(){
        return historiaClinica;
    }
    public void setHospital(Hospital hospital){
        if (this.hospital != hospital) {
            if (this.hospital != null) {
                this.hospital.getInternalPacientes().remove(this);
            }
            this.hospital = hospital;
            if (hospital != null) {
                hospital.getInternalPacientes().add(this);
            }
        }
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
