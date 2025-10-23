package org.example.Entidades;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
//@Builder(toBuilder = true)
@Getter
@ToString(exclude = "departamento")
public class Sala {
    private String numero;
    private String tipo;
    //Bidireccionalida con departamento
    private Departamento departamento;
    //Clase asosiativa entre sala y medico
    //@Builder.Default
    private List<Cita> citas = new ArrayList<>();

    //Metodo constructor
    public Sala(String numero, String tipo,Departamento departamento){
        this.numero = validarString(numero,"El numero no debe ser nulo ni vacio");
        this.tipo = validarString(tipo,"El tipo no debe ser nulo ni vacio");
        this.departamento = departamento;
    }
    //Metodo agregar citas
    public void addCita(Cita cita){
        this.citas.add(cita);
    }
    //Metodo que devuelve las citas
    public List<Cita> getCitas(){
        return Collections.unmodifiableList(new ArrayList<>(citas));
    }
    private String validarString(String valor, String mensajeError){
        Objects.requireNonNull(valor,mensajeError);
        if (valor.trim().isEmpty()){
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }
}
