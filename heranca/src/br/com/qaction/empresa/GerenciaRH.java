package br.com.qaction.empresa;

public class GerenciaRH {
    /** Atributo do tipo de referência 'ConexaoBancaria' que efetuará o pagamento:*/
    private final ConexaoBancaria conexaoBancaria;

    // Construtor:
    public GerenciaRH(ConexaoBancaria conexaoBancaria) {
        this.conexaoBancaria = conexaoBancaria;
    }

    /** Sobrecarga de métodos:
     *   Mesmo nome, mas com parâmetros diferentes.
     * */
    public void pagarBonificacaoAnual(Gerente gerente){
        // Calculando a bonificação anual:
        double bonificacao = gerente.calcularBonificacaoAnual();
        // Efetuando o pagamento, usando a variável 'bonificacao':
        conexaoBancaria.enviarPagamento(gerente.getCpf(), bonificacao);
    }

    public void pagarBonificacaoAnual(Tecnico tecnico){
        // Calculando a bonificação anual:
        double bonificacao = tecnico.calcularBonificacaoAnual();
        // Efetuando o pagamento, usando a variável 'bonificacao':
        conexaoBancaria.enviarPagamento(tecnico.getCpf(), bonificacao);

    }
}
