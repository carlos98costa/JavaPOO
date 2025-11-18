/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoescolar;

/**
 *
 * @author carlo
 */


public class Aluno extends Pessoa {

    private String matricula;
    
    public Aluno(String matricula, String nome, String dataNascimento, String endereco) {
        super(nome, dataNascimento, endereco);
        
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    @Override
    public String seApresentar() {
        // 'super.seApresentar()' chama o método ORIGINAL da classe Pessoa
        // String apresentacaoDaPessoa = super.seApresentar(); 
        
        // Ou podemos criar uma nova apresentação
        return "Olá, eu sou um ALUNO. Meu nome é " + this.getNome() + 
               " e minha matrícula é " + this.getMatricula() + ".";
    }
    
}
