/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lanchfuncjava;

/**
 *
 * @author 1jean
 */
public class Pedido {
    private int id_pedido;
    private String nome_cliente;
    private String item;
    private int quantidade;
    private double valor;
    private TipoPedido tipo;

    public Pedido(int id_pedido, String nome_cliente, String item, int quantidade, double valor, TipoPedido tipo) {
        this.id_pedido = id_pedido;
        this.nome_cliente = nome_cliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor = valor;
        this.tipo = tipo;
    }

    // --- Getters e Setters ---
    // Métodos para acessar os dados do pedido de forma segura

    public int getId_pedido() { return id_pedido; }
    public String getNome_cliente() { return nome_cliente; }
    public String getItem() { return item; } // Método que estava faltando
    public int getQuantidade() { return quantidade; }
    public double getValor() { return valor; }
    public TipoPedido getTipo() { return tipo; }

    // Método para permitir a atualização do valor (necessário para os acréscimos)
    public void setValor(double valor) { this.valor = valor; }

    // Sobrescrevendo o método toString para uma impressão amigável do objeto
    @Override
    public String toString() {
        // Usando String.format para um output bem alinhado e formatado
        return String.format(
            "Pedido #%d | Cliente: %-15s | Item: %-15s | Qtd: %d | Valor: R$ %.2f | Tipo: %s",
            id_pedido, nome_cliente, item, quantidade, valor, tipo
        );
    }
}
