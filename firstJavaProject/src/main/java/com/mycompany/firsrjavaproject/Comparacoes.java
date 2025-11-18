package com.mycompany.firsrjavaproject;
import java.util.Scanner;

public class Comparacoes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1, number2;

        System.out.print("Digite o 1° numero: ");
        number1 = input.nextInt();

        System.out.print("Digite o 2° numero: ");
        number2 = input.nextInt();

        if (number1 > number2) {
            System.out.println("O 1° numero é maior que o 2° numero");
        }
        else if (number1 < number2) {
            System.out.println("O 1° numero é menor que o 2° numero");
        }
        else {
            System.out.println("Os numeros são iguais");
        }

        input.close();

        
    }
}
