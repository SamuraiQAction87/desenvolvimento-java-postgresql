package br.com.qaction.empresa;

public class GerenciaRH {
    /** Sobrecarga de métodos:
     *   Mesmo nome, mas com parâmetros diferentes.
     * */
    public void pagarBonificacaoAnual(Gerente gerente){
        double bonificacao = gerente.calcularBonificacaoAnual();
    }

    public void pagarBonificacaoAnual(Tecnico tecnico){

    }

}
