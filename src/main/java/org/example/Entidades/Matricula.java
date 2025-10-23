package org.example.Entidades;

import lombok.Getter;
import lombok.ToString;

import java.util.Objects;

@Getter
@ToString
public class Matricula {
    private String numero;

    //Metodo constructor
    public Matricula (String numero){
        this.numero = validarMatricula(numero);
    }

    private String validarMatricula(String numero){
        Objects.requireNonNull(numero, "El número de matrícula no puede ser nulo");
        //matches devuelve un valor booleano, que depende de la expresion regular
        //si encuentra una coincidencia devuelve un true y si no un false
        if (!numero.matches("MP-\\d{4,6}")) {
            throw new IllegalArgumentException("Formato de matrícula inválido. Debe ser como MP-12345");
        }
        return numero;
    }
}
