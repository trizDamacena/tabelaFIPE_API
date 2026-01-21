package br.com.alura.TabelaFipe.principal;

import br.com.alura.TabelaFipe.model.DadosGerais;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Interacoes {
    public void opcoesTipos(){
        System.out.println("Deseja visualizar marcas de: ");
        System.out.println("1 - Carro\n2 - Moto\n3 - Caminhão");
    }

    public void opcoesModelos(){
        System.out.println("Digite o código do modelo que deseja visualizar: ");
    }

    public void opcoesMarcas(){
        System.out.println("Digite o código da marca que corresponde ao que deseja: ");
    }

    public void opcoesModelos(List<DadosGerais> todosOsModelos){
        System.out.println("Digite o nome do carro que deseja consultar para realizar filtragem: ");
        Scanner scanner = new Scanner(System.in);
        String carro = scanner.nextLine();
        List<DadosGerais> modeloBusca = todosOsModelos.stream()
                .filter(m -> m.nome().toUpperCase().contains(carro.toUpperCase()))
                .collect(Collectors.toList());


        if(modeloBusca.size() != 0){
            modeloBusca.stream().forEach(t -> System.out.println("Código: "+ t.codigo() + " Modelo: " + t.nome()));
        }else{
            System.out.println("não localizado");
        }
    }

}
