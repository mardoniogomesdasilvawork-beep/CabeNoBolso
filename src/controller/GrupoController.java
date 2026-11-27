package controller;

import model.Despesa;
import model.Grupo;
import model.Participante;
import java.util.ArrayList;

public class GrupoController {

    private Grupo grupo;

    public GrupoController(Grupo grupo) {
        this.grupo = grupo;
    }

    public void adicionarParticipante(Participante participante) {
            grupo.adicionarParticipante(participante);

    }

    public void atualizarParticipante(int codigo, String novoNome, double novoOrcamento) {
        grupo.atualizarParticipante(codigo, novoNome, novoOrcamento);

    }

    public void adicionarDespesa(Despesa despesa) {
        grupo.adcionarDespesa(despesa);

    }

    public boolean removerDespesa(Despesa despesa) {

        return grupo.removerDespesa(despesa);
    }

    public boolean removerParticipante(Participante participante) {
        return grupo.removerParticipante(participante);
    }

    public void atualizarDespesa(Despesa antiga, Despesa atualizada) {
        grupo.atualizarDespesa(antiga, atualizada);
    }

    public double calcularTotalDespesas() {

        return grupo.calcularTotalDespesas();
    }

    public double calcularTotalDoParticipante(Participante participante) {
        return grupo.calcularTotalDoParticipante(participante);
    }

    public String verificarSituacaoOrcamento(Participante participante) {
        return grupo.verificarSituacaoOrcamento(participante);
    }

    public ArrayList<Participante> getParticipantes() {
        return grupo.getParticipantes();

    }

    public ArrayList<Despesa> getDespesas() {
        return grupo.getDespesas();

    }

    public void definirGrupo(Grupo novoGrupo) {
        if (novoGrupo == null) {
            throw new IllegalArgumentException("O grupo não pode ser nulo.");
        }

        this.grupo = novoGrupo;
    }

    public Grupo getGrupo() {
        return grupo;
    }
}
