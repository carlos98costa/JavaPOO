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

public class TestaCalculadora{ 
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Criando uma nova calculadora");
            Calculadora calc = new Calculadora();
            
            System.out.println("Digite o 1° valor:");
            int a = input.nextInt();
            System.out.println("Digite o 2° valor:");
            int b = input.nextInt();
            
            int resultadoSoma = calc.somar(a, b);
            int resultadoSubtracao = calc.subtrair(a, b);
            int resultadoMultiplicacao = calc.multiplicar(a, b);
            int resultadoDivisao = calc.dividir(a, b);
            
            System.out.println("A soma de:"+ a +"+"+ b +" é:"+ resultadoSoma);
            System.out.println("A subtração de:"+ a +"-"+ b +" é:"+ resultadoSubtracao);
            System.out.println("A multiplicação de:"+ a +"*"+ b +" é:"+ resultadoMultiplicacao);
            System.out.println("A divisão de:"+ a +"/"+ b +" é:"+ resultadoDivisao);
        }
    
}
