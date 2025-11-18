/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoescolar;

/**
 *
 * @author carlo
 */
public class Professor extends Pessoa {
    
    private String registro;
    
    public Professor(String registro, String nome, String dataNascimento, String endereco) {
        super(nome, dataNascimento, endereco);
        
        this.registro = registro;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }
    
    @Override
    public String seApresentar() {
        return "Olá, eu sou um PROFESSOR. Meu nome é " + this.getNome() + 
               " e meu registro é " + this.getRegistro() + ".";
    }
}
