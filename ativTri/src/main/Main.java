package main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int sair = 1;

        while (sair != 0) {
            System.out.println("Triângulo X");
            System.out.print("Lado 1: ");
            double x1 = scan.nextDouble();
            System.out.print("Lado 2: ");
            double x2 = scan.nextDouble();
            System.out.print("Lado 3: ");
            double x3 = scan.nextDouble();

            Trian tx = new Trian(x1, x2, x3);

            System.out.println("\nTriângulo Y");
            System.out.print("Lado 1: ");
            double y1 = scan.nextDouble();
            System.out.print("Lado 2: ");
            double y2 = scan.nextDouble();
            System.out.print("Lado 3: ");
            double y3 = scan.nextDouble();

            Trian ty = new Trian(y1, y2, y3);

            System.out.printf("Área X: %.4f\n", tx.getA());
            System.out.printf("Área Y: %.4f\n", ty.getA());

            if (tx.getA() > ty.getA()) {
                System.out.println("\nO Triângulo X possui a maior área.");
            } else if (ty.getA() > tx.getA()) {
                System.out.println("\nO Triângulo Y possui a maior área.");
            } else {
                System.out.println("\nOs dois triângulos possuem áreas iguais.");
            }

            System.out.println("\n--- Digite 0 para sair ou 1 para fazer um novo cálculo ---");
            sair = scan.nextInt();
        }

        scan.close();
    }
}