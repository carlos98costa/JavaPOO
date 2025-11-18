/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestaoescolar;

/**
 *
 * @author carlo
 */
public class Pessoa {
    private String nome;
    private String dataNascimento;
    private String endereco;
    
    
    public Pessoa(String nome, String dataNascimento, String endereco){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String seApresentar() {
        return "Olá, meu nome é " + this.getNome() + " e moro em " + this.getEndereco() + ".";
    }
    
}
