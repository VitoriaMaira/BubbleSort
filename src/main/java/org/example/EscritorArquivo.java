package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;

/**
 * Classe responsável por escrever listas de empresas em arquivos TXT.
 * Cada registro é escrito no formato:
 * Nome Fantasia | Inscrição Estadual | Valor de Mercado
 *
 * Pode ser usada para gravar o resultado da ordenação em um novo arquivo.
 * Inclui tratamento de exceções para evitar falhas de gravação.
 *
 * @author Vitória Maira
 * @version 1.0
 */
public class EscritorArquivo {

    /**
     * Escreve a lista de empresas em um arquivo TXT.
     *
     * @param caminhoSaida Caminho completo do arquivo de saída.
     * @param empresas Lista de empresas a ser gravada.
     */
    public static void escreverEmpresas(String caminhoSaida, List<Empresa> empresas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoSaida))) {
            // Escreve cada empresa em uma linha
            for (Empresa empresa : empresas) {
                bw.write(empresa.toString());
                bw.newLine(); // nova linha
            }
        } catch (Exception e) {
            System.out.println("Erro ao escrever o arquivo: " + e.getMessage());
        }
    }
}

