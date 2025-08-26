package br.com.alura.fipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosVeiculo(@JsonAlias("brand") String marca,
                           @JsonAlias("model")  String modelo,
                           @JsonAlias("modelYear") String ano,
                           @JsonAlias("price") String preco) {

    @Override
    public String toString() {
        return "\nMarca: " + this.marca
                + "\nModelo: " + this.modelo
                + "\nAno: " + this.ano
                + "\nPreço: " + this.preco;
    }
}
