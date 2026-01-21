package br.com.alura.TabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosGerais(@JsonAlias("codigo") String codigo,
                          @JsonAlias("nome") String nome) {

    @Override
    public String toString(){
        return "Código: " + codigo + " Marca: " + nome;
    }
}
