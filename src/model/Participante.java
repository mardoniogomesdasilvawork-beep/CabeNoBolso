package model;

import java.io.Serializable;

public class Participante implements Serializable  {

    private static final long serialVersionUID = 1L;
    private int codigo;
    private String nome;
    private double orcamento;

    public Participante(int codigo, String nome, double orcamento) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }

        if (!Double.isFinite(orcamento) || orcamento < 0) {
            throw new IllegalArgumentException(
                    "O orçamento deve ser um número válido e não pode ser negativo."
            );
        }

        this.codigo = codigo;
        this.nome = nome;
        this.orcamento = orcamento;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }

        this.nome = nome;
    }

    public void setOrcamento(double orcamento) {
        if (!Double.isFinite(orcamento) || orcamento < 0) {
            throw new IllegalArgumentException(
                    "O orçamento deve ser um número válido e não pode ser negativo."
            );
        }

        this.orcamento = orcamento;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getOrcamento() {
        return orcamento;
    }
}