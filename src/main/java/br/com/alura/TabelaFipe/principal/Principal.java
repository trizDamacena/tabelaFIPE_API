package br.com.alura.TabelaFipe.principal;

import br.com.alura.TabelaFipe.functions.Get;
import br.com.alura.TabelaFipe.model.Carro;
import br.com.alura.TabelaFipe.model.DadosGerais;
import br.com.alura.TabelaFipe.model.ListaDados;
import br.com.alura.TabelaFipe.services.ConsumoApi;
import br.com.alura.TabelaFipe.services.ConverterDados;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public void menu(){
        Scanner scanner = new Scanner(System.in);
        ConsumoApi consumo = new ConsumoApi();
        ConverterDados conversor = new ConverterDados();
        Interacoes interacoes = new Interacoes();
        Get gets = new Get();

        List<DadosGerais> todosModelos;
        String address;

        interacoes.opcoesTipos();
        String opcao = scanner.nextLine();

        System.out.println("\nPuxando marcas: ");
        if(opcao.equalsIgnoreCase("1")){
            address = "https://parallelum.com.br/fipe/api/v1/carros/marcas";
        }else if(opcao.equalsIgnoreCase("2")){
            address = "https://parallelum.com.br/fipe/api/v1/motos/marcas";
        }else{
            address = "https://parallelum.com.br/fipe/api/v1/caminhoes/marcas";
        }

        todosModelos = gets.puxandoDadosLista(consumo, conversor, address);
        todosModelos.forEach(System.out::println);

        interacoes.opcoesMarcas();
        address = address.concat("/" + scanner.nextLine() + "/modelos");

        ListaDados modelo = gets.puxandoDados(consumo, conversor, address);
        List<DadosGerais> todosOsModelos = new ArrayList<>();
        modelo.modelos().forEach(m -> todosOsModelos.add(m));
        todosOsModelos.forEach(System.out::println);

        interacoes.opcoesModelos(todosOsModelos);

        System.out.println("Digite o código do modelo: ");
        String codigoModelo = scanner.nextLine();
        address = address.concat("/" + codigoModelo + "/anos");
        var todosOsAnos = gets.puxandoDadosLista(consumo, conversor, address);


        for(int i = 0; i < todosOsAnos.size(); i++){
            Carro carro = gets.puxandoCarro(consumo, conversor, address+"/"+todosOsAnos.get(i).codigo());
            System.out.println(carro);
        }

    }
}
