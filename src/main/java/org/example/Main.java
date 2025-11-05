package org.example;

import java.util.List;

/**
 * Classe principal que orquestra a execução do programa:
 * 1. Lê o arquivo de empresas.
 * 2. Ordena pelo valor de mercado usando Bubble Sort.
 * 3. Escreve o arquivo de saída com os registros ordenados.
 *
 * Exibe informações de progresso no console.
 * Pode ser customizado alterando os caminhos dos arquivos de entrada e saída.
 *
 * Também mede o tempo de execução do algoritmo para referência.
 *
 * @author Vitória Maira
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {

        // Caminhos dos arquivos (alterar conforme necessário)
        String entrada = "src/main/resources/Empresas_BubbleSort.txt";

        String saida = "src/main/resources/Empresas_Ordenadas.txt";

        // Lê os dados do arquivo
        System.out.println("Lendo dados do arquivo...");
        List<Empresa> empresas = LeitorArquivo.lerEmpresas(entrada);

        // Ordena os dados usando Bubble Sort
        System.out.println("Ordenando com Bubble Sort...");
        long inicio = System.currentTimeMillis();
        BubbleSortEmpresas.ordenar(empresas);
        long fim = System.currentTimeMillis();

        System.out.println("Ordenação finalizada em " + (fim - inicio) + " ms");

        // Escreve os dados ordenados em um novo arquivo
        System.out.println("Gravando no arquivo de saída...");
        EscritorArquivo.escreverEmpresas(saida, empresas);

        System.out.println("Processo concluído com sucesso!");
    }
}

