package org.example;
import java.util.List;

/**
 * Implementa o algoritmo Bubble Sort para ordenar listas de empresas
 * pelo valor de mercado, do maior para o menor.
 *
 * O algoritmo compara elementos consecutivos e troca de posição sempre
 * que o próximo elemento for maior que o atual, repetindo o processo
 * até que toda a lista esteja ordenada.
 *
 * Embora seja simples, não é eficiente para listas muito grandes, mas
 * atende ao objetivo didático da atividade.
 *
 * @author Vitória Maira
 * @version 1.0
 */
public class BubbleSortEmpresas {

    /**
     * Ordena a lista de empresas pelo valor de mercado do maior para o menor.
     *
     * @param empresas Lista de empresas a ser ordenada.
     */
    public static void ordenar(List<Empresa> empresas) {
        boolean trocou; // Flag para identificar se houve troca na iteração

        // Loop externo: percorre toda a lista
        for (int i = 0; i < empresas.size() - 1; i++) {
            trocou = false;

            // Loop interno: compara cada par de elementos consecutivos
            for (int j = 0; j < empresas.size() - 1 - i; j++) {
                // Se o valor de mercado do próximo for maior, faz a troca
                if (empresas.get(j).getValorMercado() < empresas.get(j + 1).getValorMercado()) {
                    Empresa temp = empresas.get(j);
                    empresas.set(j, empresas.get(j + 1));
                    empresas.set(j + 1, temp);
                    trocou = true; // marca que houve troca nesta rodada
                }
            }

            // Se nenhuma troca ocorreu, a lista já está ordenada
            if (!trocou) break;
        }
    }
}


