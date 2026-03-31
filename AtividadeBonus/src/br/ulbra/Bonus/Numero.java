package br.ulbra.Bonus;

import java.util.ArrayList;
import java.util.Collections;

public class Numero {

    private ArrayList<Integer> lista;

    public Numero() {
        lista = new ArrayList<>();
    }

    public void adicionar(int num) {
        lista.add(num);
    }

    public void listar() {
        System.out.println(lista);
    }

    public void listarPares() {
        for (int n : lista) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }

    public void listarImpares() {
        for (int n : lista) {
            if (n % 2 != 0) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }

    public void atualizar(int indice, int valor) {
        if (indice >= 0 && indice < lista.size()) {
            lista.set(indice, valor);
        }
    }

    public void remover(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
        }
    }

    public void buscar(int num) {
        if (lista.contains(num)) {
            System.out.println("Encontrado!");
        } else {
            System.out.println("Não encontrado!");
        }
    }

    public void media() {
        double soma = 0;
        for (int n : lista) {
            soma += n;
        }
        System.out.println("Média: " + (lista.size() > 0 ? soma / lista.size() : 0));
    }

    public void maxMin() {
        if (!lista.isEmpty()) {
            System.out.println("Maior: " + Collections.max(lista));
            System.out.println("Menor: " + Collections.min(lista));
        }
    }

    public void ordenarCrescente() {
        Collections.sort(lista);
    }

    public void ordenarDecrescente() {
        Collections.sort(lista, Collections.reverseOrder());
    }
}
