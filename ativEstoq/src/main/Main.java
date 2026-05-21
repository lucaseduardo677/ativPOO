package main;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc = 1;

        while (opc != 0) {
            try {

                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();

                System.out.print("Preço unitário: ");
                double preco = sc.nextDouble();

                System.out.print("Quantidade em estoque: ");
                long qtd = sc.nextLong();

                Prod p = new Prod(nome, preco, qtd);

                System.out.println("\n[DADOS ATUAIS]");
                p.info();

                System.out.print("\nQuantidade para entrada: ");
                long in = sc.nextLong();
                p.add(in);

                System.out.println("\n[DADOS APÓS ENTRADA]");
                p.info();

                boolean ok = false;
                while (!ok) {
                    try {
                        System.out.print("\nQuantidade para saída: ");
                        long out = sc.nextLong();

                        if (!p.sub(out)) {
                            System.out.println("Limite excedido.");
                        } else {
                            ok = true;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada inválida.");
                        sc.nextLine();
                    }
                }

                System.out.println("\n[DADOS FINAIS]");
                p.info();

                System.out.println("\n--- Digite 0 para sair ou 1 para novo produto ---");
                System.out.print("Opção: ");
                opc = sc.nextInt();
                sc.nextLine();
                System.out.println();

            } catch (InputMismatchException e) {
                System.out.println("\nEntrada inválida.\n");
                sc.nextLine();
            }
        }
        sc.close();
    }
}