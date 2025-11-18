/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestaoescolar;

/**
 *
 * @author carlo
 */
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int contadorAluno = 0;
        int contadorProfessor = 0;
        ArrayList<Aluno> listaAlunos = new ArrayList<>();
        ArrayList<Professor> listaProfessor = new ArrayList<>();
        while(true) {
            System.out.println("[1] Cadastrar Aluno");
            System.out.println("[2] Cadastrar Professor");
            System.out.println("[Outro] Finalizar");
            int escolha = input.nextInt();
            
            input.nextLine();
            if(escolha == 1){
                contadorAluno += 1;
                System.out.println("Digite a matricula do "+ contadorAluno +"° aluno: ");
                String matricula = input.nextLine();
                System.out.println("Digite o nome do "+ contadorAluno +"° aluno: ");
                String nome = input.nextLine();
                System.out.println("Digite a data de nascimento do "+ contadorAluno +"° aluno: ");
                String dataNascimento = input.nextLine();
                System.out.println("Digite o endereço do "+ contadorAluno +"° aluno: ");
                String endereco = input.nextLine();
                

                
                Aluno aluno = new Aluno(matricula, nome, dataNascimento, endereco);
                listaAlunos.add(aluno);
      
            }
            else if(escolha == 2){
                contadorProfessor += 1;
                System.out.println("Digite o registro do "+ contadorProfessor +"° professor: ");
                String registro = input.nextLine();
                System.out.println("Digite o nome do "+ contadorProfessor +"° professor: ");
                String nome = input.nextLine();
                System.out.println("Digite a data de nascimento do "+ contadorProfessor +"° professor: ");
                String dataNascimento = input.nextLine();
                System.out.println("Digite o endereço do "+ contadorProfessor +"° professor: ");
                String endereco = input.nextLine();
               
                Professor professor = new Professor(registro, nome, dataNascimento, endereco);
                listaProfessor.add(professor);                
            }
            else{
                break;
            }
        }
        
        if(contadorAluno > 0) {
            for (Aluno aluno : listaAlunos) {
                System.out.println("Matricula: " + aluno.getMatricula());
                System.out.println("Nome: " + aluno.getNome());
                System.out.println("Data de nascimento: " + aluno.getDataNascimento());
                System.out.println("Endereço: " + aluno.getEndereco());
                System.out.println("--------------------");
            }
        }
        else{
            System.out.println("Nenhum aluno cadastrado!");
        }
        
        if(contadorProfessor > 0) {
            for (Professor professor : listaProfessor) {
                System.out.println("Registro: " + professor.getRegistro());
                System.out.println("Nome: " + professor.getNome());
                System.out.println("Data de nascimento: " + professor.getDataNascimento());
                System.out.println("Endereço: " + professor.getEndereco());
                System.out.println("--------------------");
            }
        }
        else{
            System.out.println("Nenhum professor cadastrado!");
        }
        
    }
    
}
