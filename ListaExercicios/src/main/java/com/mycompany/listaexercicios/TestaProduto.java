/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listaexercicios;

/**
 *
 * @author carlo
 */
import java.util.Scanner;
public class TestaProduto {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Cadastro de produtos");
        System.out.println("Nome do produto:");
        String nome = input.nextLine();
        System.out.println("Descrição do produto:");
        String descricao = input.nextLine();
        System.out.println("Preço do produto:");
        Double preco = input.nextDouble();
        System.out.println("Quantidade do produto:");
        int quantidade = input.nextInt();
        
        Produto produto = new Produto(nome, descricao, preco, quantidade);
        
        System.out.println("Produto cadastrado");
        System.out.println("Nome do produto:"+ produto.getNome());
        System.out.println("Descrição do produto:"+ produto.getDescricao());
        System.out.println("Preço do produto:"+ produto.getPreco());
        System.out.println("Quantidade de produtos:"+ produto.getQuantidade());
    }
}
