/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lanchfuncjava;

/**
 *
 * @author 1jean
 */
import java.util.LinkedList;
import java.util.List;

public class GerenciadorDePedidos {
    // Em vez de 'No cabeca', agora temos uma LinkedList que guarda objetos 'Pedido'.
    private List<Pedido> pedidos;

    public GerenciadorDePedidos() {
        // Instanciamos a LinkedList do Java.
        this.pedidos = new LinkedList<>();
    }

    // --- Lógica Principal de Adição ---
    public void adicionarPedido(Pedido novoPedido) {
        // A lógica de negócio continua a mesma.
        if (idJaExiste(novoPedido.getId_pedido())) {
            System.out.println("-> ERRO: Pedido com ID " + novoPedido.getId_pedido() + " já existe. Pedido rejeitado.");
            return;
        }

        switch (novoPedido.getTipo()) {
            case URGENTE:
                novoPedido.setValor(novoPedido.getValor() * 1.20);
                // Nossa antiga 'inserirNoInicio()' vira 'pedidos.add(0, novoPedido)'
                // Ou, de forma mais semântica com LinkedList: ((LinkedList<Pedido>) pedidos).addFirst(novoPedido);
                pedidos.add(0, novoPedido);
                break;
            case PRIORITARIO:
                novoPedido.setValor(novoPedido.getValor() * 1.10);
                int posicaoMedia = pedidos.size() / 2;
                // Nossa antiga 'inserirNaPosicaoMedia()' vira 'pedidos.add(posicao, pedido)'
                pedidos.add(posicaoMedia, novoPedido);
                break;
            case NORMAL:
            default:
                // Nossa antiga 'inserirNoFim()' vira 'pedidos.add(pedido)'
                pedidos.add(novoPedido);
                break;
        }
    }

    // --- Métodos de Remoção ---
    public Pedido removerDoInicio() {
        if (pedidos.isEmpty()) {
            return null;
        }
        // Nossa antiga 'removerDoInicio()' vira 'pedidos.remove(0)'
        return pedidos.remove(0);
    }

    public Pedido removerDaPosicao(int k) {
        // A validação do índice é feita pela própria LinkedList (ela lançaria uma exceção)
        // mas é boa prática verificar antes para dar um feedback melhor.
        if (k < 0 || k >= pedidos.size()) {
            return null;
        }
        return pedidos.remove(k);
    }
    
    // --- Métodos de Busca e Visualização ---
    private boolean idJaExiste(int id) {
        // Usamos um "for-each" loop, uma forma moderna e limpa de iterar sobre coleções.
        for (Pedido p : pedidos) {
            if (p.getId_pedido() == id) {
                return true;
            }
        }
        return false;
    }

    public void imprimirLista() {
        if (pedidos.isEmpty()) {
            System.out.println("A lista de pedidos está vazia.");
            return;
        }
        System.out.println("--- FILA DE PEDIDOS ---");
        // Iteramos com um contador para mostrar a posição.
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println(i + ": " + pedidos.get(i));
        }
        System.out.println("-----------------------");
    }
    
    // --- Funções Utilitárias ---
    public boolean esta_vazia() {
        return pedidos.isEmpty();
    }
}
