package model;

public class DespesaFixa extends Despesa {

    private static final long serialVersionUID = 1L;
    public DespesaFixa(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public double calcularValorPorPessoa(Participante participante) {

        if (participante == null || !possuiParticipante(participante)) {
            return 0;
        }

        int quantidade = getQuantidadeParticipantes();

        if (quantidade == 0) {
            return 0;
                }
        long valorCentavos = Math.round(getValor() * 100);

        long valorBase = valorCentavos / quantidade;

        long resto = valorCentavos % quantidade;

        int posicao = contarParticipantesComCodigoMenor(participante);

        if (posicao < resto) {
            valorBase++;
        }

        return valorBase / 100.0;

    }

    @Override
    public double  calcularCustoTotal() {
        return getValor();
    }

}