package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por ler arquivos TXT contendo registros de empresas
 * e transformá-los em uma lista de objetos Empresa.
 *
 * O arquivo deve ter o formato:
 * Nome Fantasia | Inscrição Estadual | Valor de Mercado
 *
 * Possui tratamento de exceção para caso o arquivo não exista ou esteja incorreto.
 *
 * @author Vitória Maira
 * @version 1.0
 */
public class LeitorArquivo {

    /**
     * Lê um arquivo TXT e retorna uma lista de empresas.
     *
     * @param caminhoArquivo Caminho completo do arquivo TXT de entrada.
     * @return Lista de objetos Empresa lidos do arquivo.
     */
    public static List<Empresa> lerEmpresas(String caminhoArquivo) {
        List<Empresa> empresas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;

            // Lê cada linha do arquivo até o final
            while ((linha = br.readLine()) != null) {
                // Divide a linha nos três campos usando " | " como separador
                String[] partes = linha.split("\\s*\\|\\s*");
                if (partes.length == 3) {
                    String nome = partes[0];
                    String inscricao = partes[1];
                    long valor = Long.parseLong(partes[2]);
                    empresas.add(new Empresa(nome, inscricao, valor));
                }
            }
        } catch (Exception e) {
            // Se houver erro, exibe no console
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return empresas;
    }
}

