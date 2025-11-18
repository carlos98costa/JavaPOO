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
public class TestaLivro {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Cadastrando um novo livro");
    System.out.println("Digite o titulo do livro:");
    String titulo = input.nextLine();
    System.out.println("Digite o autor do livro:");
    String autor = input.nextLine();
    System.out.println("Digite o ano de publicação do livro:");
    String anoPublicacao = input.nextLine();
    System.out.println("Digite o gênero do livro:");
    String genero = input.nextLine();
    System.out.println("Digite a editora do livro:");
    String editora = input.nextLine();
    
    Livro livro = new Livro(titulo, autor, anoPublicacao, genero, editora);
    
    System.out.println("Titulo do livro:"+ livro.getTitulo());
    System.out.println("Autor do livro:"+ livro.getAutor());
    System.out.println("Ano de publicação do livro:"+ livro.getAnoPublicacao());
    System.out.println("Gênero do livro:"+ livro.getGenero());
    System.out.println("Editora do livro:"+ livro.getEditora());
    }
    
}
