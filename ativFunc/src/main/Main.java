package main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int opc = 1;

        while (opc != 0) {
            Func f = new Func();

            System.out.print("Nome do funcionário: ");
            f.nome = in.nextLine();

            System.out.print("Salário: R$ ");
            f.sal = in.nextDouble();

            System.out.println("---------------------------------------");
            System.out.printf("Salário antigo de %s: R$ %.2f\n", f.nome, f.sal);
            System.out.printf("Salário atual de %s: R$ %.2f\n", f.nome, f.nsal());
            System.out.println("---------------------------------------");

            System.out.println("---Digite 0 para sair ou 1 para continuar---");
            opc = in.nextInt();
            in.nextLine();
            System.out.println();
        }

        in.close();
    }
}