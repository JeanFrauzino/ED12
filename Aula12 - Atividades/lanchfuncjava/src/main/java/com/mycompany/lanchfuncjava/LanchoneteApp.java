/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lanchfuncjava;

/**
 *
 * @author 1jean
 */
import java.util.InputMismatchException;
import java.util.Scanner;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LanchoneteApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // AQUI ESTÁ A MUDANÇA: Usamos o novo GerenciadorDePedidos
        GerenciadorDePedidos gerenciador = new GerenciadorDePedidos();
        int idCounter = 101;

        System.out.println("### Sistema de Gestão de Pedidos da Lanchonete (v2.0 - Java Collections) ###");

        while (true) {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Adicionar Novo Pedido");
            System.out.println("2. Atender Próximo Pedido");
            System.out.println("3. Cancelar um Pedido (por posição)");
            System.out.println("4. Mostrar Fila de Pedidos");
            System.out.println("0. Sair do Sistema");
            System.out.print("Escolha uma opção: ");

            try {
                int escolha = scanner.nextInt();
                scanner.nextLine(); 

                switch (escolha) {
                    case 1:
                        // As chamadas de método agora são para o objeto 'gerenciador'
                        idCounter = adicionarNovoPedido(scanner, gerenciador, idCounter);
                        break;
                    case 2:
                        atenderProximoPedido(gerenciador);
                        break;
                    case 3:
                        cancelarPedidoEspecifico(scanner, gerenciador);
                        break;
                    case 4:
                        gerenciador.imprimirLista();
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema. Até logo!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Opção inválida! Por favor, tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERRO: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }
    }

    // A assinatura do método muda para receber um GerenciadorDePedidos
    private static int adicionarNovoPedido(Scanner scanner, GerenciadorDePedidos gerenciador, int currentId) {
        System.out.println("\n--- Adicionando Novo Pedido ---");
        System.out.print("Nome do Cliente: ");
        String nome = scanner.nextLine();
        System.out.print("Item do Pedido: ");
        String item = scanner.nextLine();
        System.out.print("Quantidade: ");
        int qtd = scanner.nextInt();
        System.out.print("Valor (Ex: 25.50): ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tipo do Pedido (1-Normal, 2-Prioritário, 3-Urgente): ");
        int tipoNum = scanner.nextInt();
        scanner.nextLine();

        TipoPedido tipo;
        switch (tipoNum) {
            case 2: tipo = TipoPedido.PRIORITARIO; break;
            case 3: tipo = TipoPedido.URGENTE; break;
            default: tipo = TipoPedido.NORMAL; break;
        }

        Pedido novoPedido = new Pedido(currentId, nome, item, qtd, valor, tipo);
        // A chamada continua a mesma, mas agora usa a nova classe
        gerenciador.adicionarPedido(novoPedido);
        System.out.println("Pedido de " + nome + " adicionado com sucesso!");
        return currentId + 1;
    }
    
    private static void atenderProximoPedido(GerenciadorDePedidos gerenciador) {
        if (gerenciador.esta_vazia()) {
            System.out.println("Não há pedidos na fila para atender.");
            return;
        }
        Pedido pedidoAtendido = gerenciador.removerDoInicio();
        System.out.println("--- Pedido Atendido ---\n" + pedidoAtendido + "\n-----------------------");
    }

    private static void cancelarPedidoEspecifico(Scanner scanner, GerenciadorDePedidos gerenciador) {
        if (gerenciador.esta_vazia()) {
            System.out.println("Não há pedidos na fila para cancelar.");
            return;
        }
        
        System.out.print("Digite a posição do pedido a ser cancelado (começando em 0): ");
        int posicao = scanner.nextInt();
        scanner.nextLine();
        
        Pedido pedidoCancelado = gerenciador.removerDaPosicao(posicao);
        
        if (pedidoCancelado != null) {
            System.out.println("--- Pedido Cancelado ---\n" + pedidoCancelado + "\n------------------------");
        } else {
            System.out.println("Posição inválida. Nenhum pedido foi cancelado.");
        }
    }
}
