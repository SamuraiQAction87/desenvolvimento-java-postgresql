package br.com.qaction.empresa;

public class GerenciaRH {
    /** Atributo do tipo de referência 'ConexaoBancaria' que efetuará o pagamento:*/
    private ConexaoBancaria conexaoBancaria;

    // Construtor:
    public GerenciaRH(ConexaoBancaria conexaoBancaria) {
        this.conexaoBancaria = conexaoBancaria;
    }

    /** Sobrecarga de métodos:
     *   Mesmo nome, mas com parâmetros diferentes.
     * */
    public void pagarBonificacaoAnual(Gerente gerente){
        double bonificacao = gerente.calcularBonificacaoAnual();
    }

    public void pagarBonificacaoAnual(Tecnico tecnico){

    }

}
