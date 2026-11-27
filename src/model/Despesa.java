package model;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class Despesa implements Serializable {

        private static final long serialVersionUID = 1L;
        private String descricao;
        private double valor;
        private ArrayList<Participante> participantes;


        public Despesa(String descricao, double valor) {

            if(descricao == null || descricao.isBlank()) {
                throw new IllegalArgumentException("A descrição da despesa não pode ficar vazia.");

            }

            if (!Double.isFinite(valor) || valor <= 0) {
                throw new IllegalArgumentException(
                        "O valor da despesa deve ser válido e maior que zero."
                );
            }

            this.descricao = descricao;
            this.valor = valor;
            this.participantes = new ArrayList<>();
        }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição da despesa não pode ficar vazia.");
        }

        this.descricao = descricao;
    }

    public void setValor(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException(
                    "O valor da despesa deve ser válido e maior que zero."
            );
        }

        this.valor = valor;
    }
    public void adicionarParticipante(Participante participante) {

        if (participante == null) {
            throw new IllegalArgumentException("O participante não pode ser nulo.");
        }

        for (Participante existente : participantes) {

            if (existente.getCodigo() == participante.getCodigo()) {
                throw new IllegalArgumentException(
                        "Este participante já está vinculado à despesa."
                );
            }
        }

        participantes.add(participante);
    }

    public void removerParticipante(Participante participante) {
        if (participante == null) {
            throw new IllegalArgumentException("O participante não pode ser nulo.");
        }

        participantes.remove(participante);
    }

        public int getQuantidadeParticipantes() {

            return participantes.size();
        }

        public boolean possuiParticipante(Participante participante) {

            return  participantes.contains(participante);

        }

        public int contarParticipantesComCodigoMenor(Participante participante) {
            int quantidade = 0;

            for(Participante p: participantes) {
                if (p.getCodigo() < participante.getCodigo()) {
                    quantidade++;
                }
            }

            return  quantidade;

        }

         public String getDescricao() {

            return descricao;

        }

          public double getValor() {

            return valor;

       }

        public ArrayList<Participante> getParticipantes() {
             return new ArrayList<>(participantes);

    }


        public abstract double  calcularValorPorPessoa(Participante participante);

        public  abstract double calcularCustoTotal();

            @Override
            public String toString() {
                return descricao;
            }

       }


