package me.wellikson.calculadora.core;

import java.util.Scanner;

public class CalculadoraApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        int a = sc.nextInt();
        int b = sc.nextInt();
        int opcao = sc.nextInt();

        try {
            int resultado = 0;
            switch (opcao) {
                case 1 -> resultado = calc.somar(a, b);
                case 2 -> resultado = calc.subtrair(a, b);
                case 3 -> resultado = calc.multiplicar(a, b);
                case 4 -> resultado = calc.dividir(a, b);
                default -> System.out.println("Opção inválida.");
            }

            if (opcao >= 1 && opcao <= 4) {
                System.out.println("Resultado: " + resultado);
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}