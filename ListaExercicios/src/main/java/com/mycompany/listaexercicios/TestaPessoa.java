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
public class TestaPessoa {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Digite o nome: ");
        String nome = input.nextLine();
        System.out.println("Digite o sobrenome: ");
        String sobrenome = input.nextLine();
        System.out.println("Digite o cpf: ");
        String cpf = input.nextLine();
        System.out.println("Digite a idade: ");
        int idade = input.nextInt();
        
        Pessoa pessoa1 = new Pessoa(nome, sobrenome, idade, cpf);

        

        
        
        
        
        System.out.println("Aqui estão os dados do(a)"+ nome +":");
        System.out.println("Nome:"+ pessoa1.getNome());
        System.out.println("Sobrenome:"+ pessoa1.getSobrenome());
        System.out.println("Idade:"+ pessoa1.getIdade());
        System.out.println("CPF:"+ pessoa1.getCpf());
    }
    
}
