package com.clinica;

import com.clinica.model.Animal;
import com.clinica.model.Consulta;
import com.clinica.model.Tutor;
import com.clinica.repository.ConexaoBanco;
import com.clinica.service.AnimalService;
import com.clinica.service.ConsultaService;
import com.clinica.service.TutorService;

import java.util.List;
import java.util.Scanner;

// Classe principal com o menu interativo no console
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static TutorService tutorService = new TutorService();
    private static AnimalService animalService = new AnimalService();
    private static ConsultaService consultaService = new ConsultaService();

    public static void main(String[] args) {
        System.out.println("Iniciando sistema da Clinica Veterinaria...");

        // Inicializa o JPA (cria tabelas tutores e animais) e depois cria tabela consultas via JDBC
        ConexaoBanco.getEntityManager().close();
        ConexaoBanco.criarTabelaConsultas();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== CLINICA VETERINARIA ===");
            System.out.println("1 - Tutores (JPA)");
            System.out.println("2 - Animais (JPA / Heranca)");
            System.out.println("3 - Consultas (JDBC)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        menuTutores();
                        break;
                    case 2:
                        menuAnimais();
                        break;
                    case 3:
                        menuConsultas();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opcao invalida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        ConexaoBanco.fecharJpa();
        scanner.close();
    }

    private static void menuTutores() {
        System.out.println("\n--- MENU TUTORES ---");
        System.out.println("1 - Cadastrar tutor");
        System.out.println("2 - Listar tutores");
        System.out.println("3 - Atualizar tutor");
        System.out.println("4 - Excluir tutor");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int op = Integer.parseInt(scanner.nextLine());
        switch (op) {
            case 1:
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();
                tutorService.cadastrar(nome, cpf, telefone);
                System.out.println("Tutor cadastrado com sucesso!");
                break;

            case 2:
                List<Tutor> tutores = tutorService.listarTodos();
                if (tutores.isEmpty()) {
                    System.out.println("Nenhum tutor cadastrado.");
                } else {
                    for (Tutor t : tutores) {
                        System.out.println(t);
                    }
                }
                break;

            case 3:
                System.out.print("ID do tutor para atualizar: ");
                Long idAtualizar = Long.parseLong(scanner.nextLine());
                System.out.print("Novo nome (ou Enter para manter): ");
                String novoNome = scanner.nextLine();
                System.out.print("Novo CPF (ou Enter para manter): ");
                String novoCpf = scanner.nextLine();
                System.out.print("Novo telefone (ou Enter para manter): ");
                String novoTel = scanner.nextLine();
                tutorService.atualizar(idAtualizar, novoNome, novoCpf, novoTel);
                System.out.println("Tutor atualizado!");
                break;

            case 4:
                System.out.print("ID do tutor para excluir: ");
                Long idExcluir = Long.parseLong(scanner.nextLine());
                if (tutorService.deletar(idExcluir)) {
                    System.out.println("Tutor excluido!");
                } else {
                    System.out.println("Tutor nao encontrado.");
                }
                break;

            case 0:
                break;

            default:
                System.out.println("Opcao invalida!");
        }
    }

    private static void menuAnimais() {
        System.out.println("\n--- MENU ANIMAIS ---");
        System.out.println("1 - Cadastrar cachorro");
        System.out.println("2 - Cadastrar gato");
        System.out.println("3 - Listar animais");
        System.out.println("4 - Excluir animal");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int op = Integer.parseInt(scanner.nextLine());
        switch (op) {
            case 1:
                System.out.print("ID do tutor: ");
                Long tutorDog = Long.parseLong(scanner.nextLine());
                System.out.print("Nome do cachorro: ");
                String nomeDog = scanner.nextLine();
                System.out.print("Idade: ");
                int idadeDog = Integer.parseInt(scanner.nextLine());
                System.out.print("Raca: ");
                String raca = scanner.nextLine();
                animalService.cadastrarCachorro(tutorDog, nomeDog, idadeDog, raca);
                System.out.println("Cachorro cadastrado com sucesso!");
                break;

            case 2:
                System.out.print("ID do tutor: ");
                Long tutorGato = Long.parseLong(scanner.nextLine());
                System.out.print("Nome do gato: ");
                String nomeGato = scanner.nextLine();
                System.out.print("Idade: ");
                int idadeGato = Integer.parseInt(scanner.nextLine());
                System.out.print("Cor: ");
                String cor = scanner.nextLine();
                animalService.cadastrarGato(tutorGato, nomeGato, idadeGato, cor);
                System.out.println("Gato cadastrado com sucesso!");
                break;

            case 3:
                List<Animal> animais = animalService.listarTodos();
                if (animais.isEmpty()) {
                    System.out.println("Nenhum animal cadastrado.");
                } else {
                    for (Animal a : animais) {
                        System.out.println(a);
                    }
                }
                break;

            case 4:
                System.out.print("ID do animal para excluir: ");
                Long idAnimal = Long.parseLong(scanner.nextLine());
                if (animalService.deletar(idAnimal)) {
                    System.out.println("Animal excluido!");
                } else {
                    System.out.println("Animal nao encontrado.");
                }
                break;

            case 0:
                break;

            default:
                System.out.println("Opcao invalida!");
        }
    }

    private static void menuConsultas() {
        System.out.println("\n--- MENU CONSULTAS (JDBC) ---");
        System.out.println("1 - Agendar consulta");
        System.out.println("2 - Listar consultas");
        System.out.println("3 - Atualizar consulta");
        System.out.println("4 - Excluir consulta");
        System.out.println("0 - Voltar");
        System.out.print("Opcao: ");

        int op = Integer.parseInt(scanner.nextLine());
        switch (op) {
            case 1:
                System.out.print("ID do animal: ");
                Long animalId = Long.parseLong(scanner.nextLine());
                System.out.print("Data (ex: 05/12/2026): ");
                String data = scanner.nextLine();
                System.out.print("Motivo: ");
                String motivo = scanner.nextLine();
                Consulta salva = consultaService.agendar(animalId, data, motivo);
                System.out.println("Consulta agendada! Valor calculado: R$ " + salva.getValor());
                break;

            case 2:
                List<Consulta> consultas = consultaService.listarTodas();
                if (consultas.isEmpty()) {
                    System.out.println("Nenhuma consulta cadastrada.");
                } else {
                    for (Consulta c : consultas) {
                        System.out.println(c);
                    }
                }
                break;

            case 3:
                System.out.print("ID da consulta para atualizar: ");
                Long idConsulta = Long.parseLong(scanner.nextLine());
                System.out.print("Nova data (ou Enter para manter): ");
                String novaData = scanner.nextLine();
                System.out.print("Novo motivo (ou Enter para manter): ");
                String novoMotivo = scanner.nextLine();
                System.out.print("Novo valor (ou 0 para manter): ");
                double novoValor = Double.parseDouble(scanner.nextLine());
                consultaService.atualizar(idConsulta, novaData, novoMotivo, novoValor);
                System.out.println("Consulta atualizada!");
                break;

            case 4:
                System.out.print("ID da consulta para excluir: ");
                Long idExcluir = Long.parseLong(scanner.nextLine());
                if (consultaService.deletar(idExcluir)) {
                    System.out.println("Consulta excluida!");
                } else {
                    System.out.println("Consulta nao encontrada.");
                }
                break;

            case 0:
                break;

            default:
                System.out.println("Opcao invalida!");
        }
    }
}
