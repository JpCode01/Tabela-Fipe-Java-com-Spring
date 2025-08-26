package br.com.alura.fipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Modelos(@JsonAlias("code") String codigo,
                      @JsonAlias("name")  String modelo){

    @Override
    public String toString() {
        return "\nCódigo: " + this.codigo
                + "\nModelo: " + this.modelo;
    }
}
