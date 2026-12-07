package br.com.qaction.empresa;

public class GerenciaRH {
    /** Atributo do tipo de referência 'ConexaoBancaria' que efetuará o pagamento:*/
    private final ConexaoBancaria conexaoBancaria;

    // Construtor:
    public GerenciaRH(ConexaoBancaria conexaoBancaria) {
        this.conexaoBancaria = conexaoBancaria;
    }

    /**
     * Calcula e envia o pagamento da bonificação anual aplicando polimorfismo.
     * <p>
     * O parâmetro do tipo {@link Funcionario} permite receber como argumento na chamada
     * qualquer subclasse concreta (como {@code Gerente} ou {@code Tecnico}), executando
     * em tempo de execução a regra específica de {@code calcularBonificacaoAnual()}
     * do objeto real informado.
     *
     * @param funcionario referência de uma subclasse concreta de {@link Funcionario}
     *                    passada como argumento para cálculo e pagamento da bonificação.
     */
    public void pagarBonificacaoAnual(Funcionario funcionario){
        // Calculando a bonificação anual:
        double bonificacao = funcionario.calcularBonificacaoAnual();
        // Efetuando o pagamento, usando a variável 'bonificacao':
        conexaoBancaria.enviarPagamento(funcionario.getCpf(), bonificacao);
        enviarEmail();
    }

    private void enviarEmail() {
        System.out.println("Email enviado!");
    }
}
