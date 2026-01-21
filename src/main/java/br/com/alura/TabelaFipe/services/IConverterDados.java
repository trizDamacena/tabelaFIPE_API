package br.com.alura.TabelaFipe.services;

import java.util.List;

public interface IConverterDados {
    <T> T obterDados(String address, Class<T> classe);
    <T> List<T> obterLista(String address, Class<T> classe);
}
