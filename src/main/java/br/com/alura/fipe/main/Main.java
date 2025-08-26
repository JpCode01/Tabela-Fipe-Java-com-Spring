package br.com.alura.fipe.main;

import br.com.alura.fipe.models.Anos;
import br.com.alura.fipe.models.DadosVeiculo;
import br.com.alura.fipe.models.Modelos;
import br.com.alura.fipe.models.Veiculo;
import br.com.alura.fipe.service.ConsumoApi;
import br.com.alura.fipe.service.ConverteDados;


import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private final String ENDERECO = "https://fipe.parallelum.com.br/api/v2/";
    private ConverteDados conversor = new ConverteDados();

    // cars/brands
    public void exibeMenu(){

        System.out.println("""
                Opções:
                
                1 - Carros
                2 - Motos
                
                """);

        System.out.println("Digite a opção desejada: ");
        int opcao = scanner.nextInt();
        String codigoModelo = "";
        String codigoMarca = "";
        List<Anos> anos;
        List<Modelos> modelos;
        var json = "";



        if(opcao == 1) {

            scanner.nextLine();
            json = consumoApi.obterDados(ENDERECO + "cars/brands");
            List<Veiculo> carros = conversor.obterDados(json, Veiculo.class);
            carros.forEach(System.out::println);
            System.out.println("Digite a Marca a ser buscada: ");
            var trecho = scanner.nextLine();
            Optional<Veiculo> marcaBuscada = carros.stream()
                    .filter(e -> e.marca().toUpperCase().contains(trecho.toUpperCase()))
                    .findFirst();
            if (marcaBuscada.isPresent()) {
                System.out.println("Marca encontrada: ");
                System.out.println("Marca: " + marcaBuscada.get().marca() + "\nCódigo: " + marcaBuscada.get().codigo());
                codigoMarca = marcaBuscada.get().codigo();
                json = consumoApi.obterDados(ENDERECO + "cars/brands/" + codigoMarca + "/models");
                modelos = conversor.obterDados(json, Modelos.class);
                modelos.forEach(System.out::println);
                System.out.println("Digite o modelo a ser buscado: ");
                var trecho1 = scanner.nextLine();
                Optional<Modelos> modeloBuscado = modelos.stream()
                        .filter(e -> e.modelo().toUpperCase().contains(trecho1.toUpperCase()))
                        .findFirst();
                if (modeloBuscado.isPresent()) {
                    System.out.println("Modelo encontrado: ");
                    System.out.println("Modelo: " + modeloBuscado.get().modelo() + "\nCódigo: " + modeloBuscado.get().codigo());
                    modelos = conversor.obterDados(json, Modelos.class);
                    modelos.forEach(System.out::println);
                } else {
                    System.out.println("Modelo não encontrado!");
                }
                System.out.println("Digite o código referente ao modelo do carro: ");
                codigoModelo = scanner.nextLine();
                json = consumoApi.obterDados(ENDERECO + "cars/brands/" + codigoMarca + "/models/" + codigoModelo + "/years");
                anos = conversor.obterDados(json, Anos.class);
                anos.forEach(System.out::println);
            } else {
                System.out.println("Marca não encontrada!");
            }
            System.out.println("Digite o código do ano do carro: ");
            String ano = scanner.nextLine();
            json = consumoApi.obterDados(ENDERECO + "cars/brands/" + codigoMarca + "/models/" + codigoModelo + "/years/" + ano);
            DadosVeiculo carro = conversor.obterDados2(json, DadosVeiculo.class);
            System.out.println(carro);
        } else if (opcao == 2) {
            scanner.nextLine();
            json = consumoApi.obterDados(ENDERECO + "motorcycles/brands");
            List<Veiculo> motos = conversor.obterDados(json, Veiculo.class);
            motos.forEach(System.out::println);
            System.out.println("Digite a marca a ser buscado: ");
            var trecho = scanner.nextLine();
            Optional<Veiculo> marcaBuscada = motos.stream()
                    .filter(e -> e.marca().toUpperCase().contains(trecho.toUpperCase()))
                    .findFirst();
            if (marcaBuscada.isPresent()) {
                System.out.println("Marca encontrada: ");
                System.out.println("Marca: " + marcaBuscada.get().marca() + "\nCódigo: " + marcaBuscada.get().codigo());
                codigoMarca = marcaBuscada.get().codigo();
                json = consumoApi.obterDados(ENDERECO + "motorcycles/brands/" + codigoMarca + "/models");
                modelos = conversor.obterDados(json, Modelos.class);
                modelos.forEach(System.out::println);
                System.out.println("Digite o modelo a ser buscado: ");
                var trecho1 = scanner.nextLine();
                Optional<Modelos> modeloBuscado = modelos.stream()
                        .filter(e -> e.modelo().toUpperCase().contains(trecho1.toUpperCase()))
                        .findFirst();
                if (modeloBuscado.isPresent()) {
                    System.out.println("Modelo encontrado: ");
                    System.out.println("Modelo: " + modeloBuscado.get().modelo() + "\nCódigo: " + modeloBuscado.get().codigo());
                    modelos = conversor.obterDados(json, Modelos.class);
                    modelos.forEach(System.out::println);
                } else {
                    System.out.println("Modelo não encontrado!");
                }
                System.out.println("Digite o código referente ao modelo da moto: ");
                codigoModelo = scanner.nextLine();
                json = consumoApi.obterDados(ENDERECO + "motorcycles/brands/" + codigoMarca + "/models/" + codigoModelo + "/years");
                anos = conversor.obterDados(json, Anos.class);
                anos.forEach(System.out::println);
            } else {
                System.out.println("Marca não encontrada");
            }
            System.out.println("Digite o código do ano da moto: ");
            String ano = scanner.nextLine();
            json = consumoApi.obterDados(ENDERECO + "motorcycles/brands/" + codigoMarca + "/models/" + codigoModelo + "/years/" + ano);
            System.out.println(json);
            DadosVeiculo moto = conversor.obterDados2(json, DadosVeiculo.class);
            System.out.println(moto);


        } else {
            System.out.println("Opção inválida");
        }
    }
}
