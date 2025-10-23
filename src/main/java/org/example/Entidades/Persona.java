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
//@ToString
@Getter
//@SuperBuilder(toBuilder = true)
abstract class Persona {
    protected final String nombre;
    protected final String apellido;
    protected final String dni;
    protected final LocalDate fechaNacimiento;
    protected final TipoSangre tipoSangre;

//Metodo constructor
    protected Persona(String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre){
        this.nombre = validarString(nombre, "El nombre no puede ser nulo ni vacío");
        this.apellido = validarString(apellido, "El apellido no puede ser nulo ni vacío");
        this.dni = validarDni(dni);
        this.fechaNacimiento = Objects.requireNonNull(fechaNacimiento, "La fecha de nacimiento no puede ser nula");
        this.tipoSangre = Objects.requireNonNull(tipoSangre, "El tipo de sangre no puede ser nulo");
    }
    //Metodo para validar
    private static String validarString(String valor, String mensajeError){
        Objects.requireNonNull(valor, mensajeError);
        if(valor.trim().isEmpty()){
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }
    public int getEdad() {
        return LocalDate.now().getYear() - fechaNacimiento.getYear();
    }
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    //Metodo para validar dni
    private String validarDni(String dni) {
        Objects.requireNonNull(dni, "El DNI no puede ser nulo");
        if (!dni.matches("\\d{7,8}")) {
            throw new IllegalArgumentException("El DNI debe tener 7 u 8 dígitos");
        }
        return dni;
    }
}
