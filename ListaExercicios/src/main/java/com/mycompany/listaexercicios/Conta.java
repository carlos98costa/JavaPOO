/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listaexercicios;

/**
 *
 * @author carlo
 */
public class Conta {

    private String numero;
    private Double saldo;
    
    public Conta(String numero) {
        this.numero = numero;
        this.saldo = 0.0;
    }
    
    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
            System.out.println("[Conta" + this.numero +"]Deposito de R$" + valor +" realizado com sucesso!");
            System.out.println("Novo saldo agora é de R$"+ this.saldo);
        }
        else{
            System.out.println("[Conta" + this.numero +" Valor de deposito inválido!" );
        }
    }
    
    public void sacar(double valor){
        if(valor > 0 && valor <= this.saldo){
            this.saldo -= valor;
            System.out.println("[Conta" + this.numero +"]Saque do valor R$" + valor +" realizado com sucesso!");
            System.out.println("Novo saldo agora é de R$"+ this.saldo);
        }
        else{
            System.out.println("[Conta" + this.numero +" Valor de saque inválido!" );
        }

    }
    
    public void transferir(double valor, Conta contaDestino){
        if(valor > 0 && valor <= this.saldo){
            this.sacar(valor);
            contaDestino.depositar(valor);
            System.out.println("[Conta " + this.numero + "] Transferência de R$" + valor + " para a conta " + contaDestino.getNumero() + " realizada.");
        }
        else {
            System.out.println("[Conta " + this.numero + "] Saldo insuficiente para transferência.");
        }
    }
    
    public void aplicar_rendimento(double percentual){
        if(percentual > 0 && this.saldo > 0){
            this.saldo += (this.saldo * (percentual / 100));
            System.out.println("A conta obteve um rendimento de "+ percentual +"%");
            System.out.println("O novo saldo é de R$ "+ this.saldo);
        }
        else{}
    }

    public String getNumero() {
        return numero;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    
    
}
