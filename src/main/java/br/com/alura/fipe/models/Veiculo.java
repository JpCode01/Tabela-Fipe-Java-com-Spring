package br.com.alura.fipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Veiculo(
        @JsonAlias("code") String codigo,
        @JsonAlias("name")  String marca) {

    @Override
    public String toString() {
        return "\nCódigo: " + this.codigo
                + "\nMarca: " + this.marca;
    }
}
