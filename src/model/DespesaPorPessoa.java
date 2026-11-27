package model;

public class DespesaPorPessoa extends Despesa {

    private static final long serialVersionUID = 1L;
    public DespesaPorPessoa(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public double calcularValorPorPessoa(Participante participante) {

        if (participante == null || !possuiParticipante(participante)) {
            return 0;
        }

        return getValor();
    }

    @Override
    public double calcularCustoTotal() {
        return getValor() * getQuantidadeParticipantes();
    }
}
