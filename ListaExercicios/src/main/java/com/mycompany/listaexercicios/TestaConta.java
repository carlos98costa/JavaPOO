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
public class TestaConta {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Criando contas:");
        
        Conta contaCarlos = new Conta("001-C");
        Conta contaMarilia = new Conta("002-C");
        
        System.out.println("Saldo inicial do Carlos R$ "+ contaCarlos.getSaldo());
        System.out.println("Saldo inicial da Marilia R$ "+ contaMarilia.getSaldo());
        
        System.out.println("Depositando valores");
        System.out.println("Olá Carlos, informe o valor do deposito R$ ");
        double deposito = input.nextDouble();
        contaCarlos.depositar(deposito);
        System.out.println("Olá Marilia, informe o valor do deposito R$ ");
        double deposito1 = input.nextDouble();
        contaMarilia.depositar(deposito1);
        System.out.println("O novo saldo na conta do Carlos é R$"+ contaCarlos.getSaldo());
        System.out.println("O novo saldo na conta do Marilia é R$"+ contaMarilia.getSaldo());
        
        System.out.println("Informe o valor do rendimento ");
        double percRendimento = input.nextDouble();
        contaMarilia.aplicar_rendimento(percRendimento);
        
        System.out.println("O novo saldo na conta do Marilia é R$"+ contaMarilia.getSaldo());
    }
    
}
