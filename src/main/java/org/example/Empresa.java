package org.example;

/**
 * Representa uma empresa com nome fantasia, inscrição estadual e valor de mercado.
 * Cada instância desta classe armazena informações de uma única empresa.
 *
 * @author Vitória Maira
 * @version 1.0
 */
public class Empresa {

    /** Nome fantasia da empresa */
    private String nome;

    /** Inscrição estadual da empresa */
    private String inscricaoEstadual;

    /** Valor de mercado da empresa em reais */
    private long valorMercado;

    /**
     * Construtor da classe Empresa.
     *
     * @param nome Nome fantasia da empresa.
     * @param inscricaoEstadual Inscrição estadual da empresa.
     * @param valorMercado Valor de mercado da empresa em reais.
     */
    public Empresa(String nome, String inscricaoEstadual, long valorMercado) {
        this.nome = nome;
        this.inscricaoEstadual = inscricaoEstadual;
        this.valorMercado = valorMercado;
    }

    /** @return o nome da empresa */
    public String getNome() { return nome; }

    /** @return a inscrição estadual da empresa */
    public String getInscricaoEstadual() { return inscricaoEstadual; }

    /** @return o valor de mercado da empresa */
    public long getValorMercado() { return valorMercado; }

    /**
     * Retorna uma representação em String do objeto Empresa,
     * no formato usado no arquivo TXT.
     *
     * @return String formatada com nome, inscrição e valor.
     */
    @Override
    public String toString() {
        return nome + " | " + inscricaoEstadual + " | " + valorMercado;
    }
}

