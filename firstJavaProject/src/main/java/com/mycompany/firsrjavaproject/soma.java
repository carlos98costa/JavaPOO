/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.firsrjavaproject;
import java.util.Scanner;
/**
 *
 * @author CarlosCosta
 */
public class soma {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        double number1, number2, sum;
        int number3, number4, sum2;
        
        System.out.printf("Digite o 1° numero(double): ");
        number1 = input.nextDouble();
        
        System.out.print("Digite o 2° numero(double): ");
        number2 = input.nextDouble();

        System.out.print("Digite o 3° numero(int): ");
        number3 = input.nextInt();

        System.out.print("Digite o 4° numero(int): ");
        number4 = input.nextInt();

        
        sum = number1 + number2;
        sum2 = number3 + number4;
        
        System.out.printf("O resultado da soma dos numeros %.2f + %.2f = %.2f\n", number1, number2, sum);
        System.out.printf("O resultado da soma dos numeros %d + %d = %d\n", number3, number4, sum2);
        
        input.close();
        
    }
}
