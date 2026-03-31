package br.ulbra.Bonus;

import java.util.Scanner;

public class TestaNumero {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Numero numeros = new Numero();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar Número");
            System.out.println("2 - Listar Números");
            System.out.println("3 - Listar Pares");
            System.out.println("4 - Listar Ímpares");
            System.out.println("5 - Atualizar Número");
            System.out.println("6 - Deletar Número");
            System.out.println("7 - Buscar Número");
            System.out.println("8 - Exibir Média");
            System.out.println("9 - Exibir Máximo e Mínimo");
            System.out.println("10 - Ordenar Lista");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o número: ");
                    int num = sc.nextInt();
                    numeros.adicionar(num);
                    break;

                case 2:
                    numeros.listar();
                    break;

                case 3:
                    numeros.listarPares();
                    break;

                case 4:
                    numeros.listarImpares();
                    break;

                case 5:
                    System.out.print("Digite o índice: ");
                    int indiceAtualizar = sc.nextInt();
                    System.out.print("Digite o novo valor: ");
                    int novoValor = sc.nextInt();
                    numeros.atualizar(indiceAtualizar, novoValor);
                    break;

                case 6:
                    System.out.print("Digite o índice para remover: ");
                    int indiceRemover = sc.nextInt();
                    numeros.remover(indiceRemover);
                    break;

                case 7:
                    System.out.print("Digite o número para buscar: ");
                    int buscar = sc.nextInt();
                    numeros.buscar(buscar);
                    break;

                case 8:
                    numeros.media();
                    break;

                case 9:
                    numeros.maxMin();
                    break;

                case 10:
                    System.out.println("1 - Crescente");
                    System.out.println("2 - Decrescente");
                    int tipo = sc.nextInt();

                    if (tipo == 1) {
                        numeros.ordenarCrescente();
                        numeros.listar();
                    } else if (tipo == 2) {
                        numeros.ordenarDecrescente();
                        numeros.listar();

                    } else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 0:
                    System.out.println("Programa encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
