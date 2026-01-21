package br.com.alura.TabelaFipe.functions;

import br.com.alura.TabelaFipe.model.Carro;
import br.com.alura.TabelaFipe.model.DadosGerais;
import br.com.alura.TabelaFipe.model.ListaDados;
import br.com.alura.TabelaFipe.services.ConsumoApi;
import br.com.alura.TabelaFipe.services.ConverterDados;

import java.util.List;

public class Get {
    public List<DadosGerais> puxandoDadosLista(ConsumoApi consumo, ConverterDados conversor, String address){

        var response = consumo.obterDados(address);
        List<DadosGerais> lista =  conversor.obterLista(response, DadosGerais.class);
        return lista;
    }

    public ListaDados puxandoDados(ConsumoApi consumo, ConverterDados conversor, String address){

        var response = consumo.obterDados(address);
        ListaDados dados =  conversor.obterDados(response, ListaDados.class);
        return dados;
    }

    public Carro puxandoCarro(ConsumoApi consumo, ConverterDados conversor, String address){
        var response = consumo.obterDados(address);
        Carro carro = conversor.obterDados(response, Carro.class);
        return carro;
    }




}
