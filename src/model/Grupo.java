package model;

import java.io.Serializable;
import java.util.ArrayList;

public class Grupo implements Serializable  {

    private static final long serialVersionUID = 1L;
    private ArrayList<Participante> participantes;
    private ArrayList<Despesa> despesas;

    public Grupo()  {
        participantes = new ArrayList<>();
        despesas = new ArrayList<>();
    }

    public void adicionarParticipante(Participante participante) {

        if (participante == null) {
            throw new IllegalArgumentException("Participante inválido.");
        }

        for (Participante existente : participantes) {
            if (existente.getCodigo() == participante.getCodigo()) {
                throw new IllegalArgumentException(
                        "Já existe um participante com esse código."
                );
            }
        }

        participantes.add(participante);
    }

    public void atualizarParticipante(int codigo, String novoNome, double novoOrcamento) {

        if (novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }

        if (!Double.isFinite(novoOrcamento) || novoOrcamento < 0) {
            throw new IllegalArgumentException(
                    "O orçamento deve ser um número válido e não pode ser negativo."
            );
        }

        for (Participante participante : participantes) {

            if (participante.getCodigo() == codigo) {
                participante.setNome(novoNome);
                participante.setOrcamento(novoOrcamento);
                return;
            }
        }

        throw new IllegalArgumentException("Participante não encontrado.");
    }

    public void adcionarDespesa(Despesa despesa) {
        if (despesa == null) {
            throw new IllegalArgumentException("A despesa não pode ser nula.");
        }

        if (despesa.getQuantidadeParticipantes() == 0) {
            throw new IllegalArgumentException("A despesa precisa ter pelo menos um participante.");
        }

        despesas.add(despesa);
    }

    public boolean removerDespesa(Despesa despesa) {
        return despesas.remove(despesa);

    }

    public boolean removerParticipante(Participante participante) {

        if (participante == null) {
            throw new IllegalArgumentException("Participante inválido.");
        }

        for (Despesa despesa : despesas) {
            if (despesa.possuiParticipante(participante)) {
                throw new IllegalArgumentException(
                        "Não é possível excluir este participante, pois ele possui despesas vinculadas."
                );
            }
        }

        return participantes.remove(participante);
    }

    public void atualizarDespesa(Despesa antiga, Despesa atualizada) {

        if (antiga == null || atualizada == null) {
            throw new IllegalArgumentException("Despesa inválida.");
        }

        if (atualizada.getQuantidadeParticipantes() == 0) {
            throw new IllegalArgumentException(
                    "A despesa precisa ter pelo menos um participante."
            );
        }

        int indice = despesas.indexOf(antiga);

        if (indice == -1) {
            throw new IllegalArgumentException(
                    "Despesa não encontrada."
            );
        }

        despesas.set(indice, atualizada);
    }

    public ArrayList<Participante> getParticipantes() {
        return new ArrayList<>(participantes);
    }

    public ArrayList<Despesa> getDespesas() {
        return new ArrayList<>(despesas);
    }

    public double calcularTotalDespesas() {

        double total = 0;
        for (Despesa despesa : despesas) {
            total += despesa.calcularCustoTotal();

        }

        return total;
    }

    public double calcularTotalDoParticipante(Participante participante) {
        double total = 0;

        for (Despesa despesa : despesas) {

            if (despesa.possuiParticipante(participante)) {

                total = total + despesa.calcularValorPorPessoa(participante);
            }

        }

        return total;

        }

        public String verificarSituacaoOrcamento(Participante participante) {

        double total = calcularTotalDoParticipante(participante);
        double orcamento = participante.getOrcamento();

        if (total > orcamento) {
            double excesso = total - orcamento;
            return "Acima do orçamento em R$ "
                    + String.format("%.2f", excesso);
        }

        return "Dentro do orçamento";

        }
}
