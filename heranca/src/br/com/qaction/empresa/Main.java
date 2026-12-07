package br.com.qaction.empresa;

public class Main {
    public static void main(String[] args) {

        // Instanciando 1º objeto 'tecnico' do tipo 'Tecnico', filho da classe Funcionario:
        Tecnico tecnico = new Tecnico();
        tecnico.setNome("Fulano");
        tecnico.setSalario(1500);
        tecnico.setCpf("01234567890");

        // Output do financeiro do Fulano:
        System.out.println("=======================================");
        System.out.println("Remuneração do Fulano (Técnico): ");
        // Metodo com retorno 'void' não poder estar contido em 'println':
        tecnico.imprimirRemuneracao();
        System.out.println("Bonus anual do Fulano: " + tecnico.calcularBonificacaoAnual());


        // Instanciando 1º objeto 'gerente' do tipo 'Gerente', filho da classe Funcionario:
        Gerente gerente = new Gerente();
        gerente.setNome("Gerente01");
        gerente.setSalario(3000);
        gerente.setCpf("00123456789");

        // Output do financeiro do Gerente01:
        System.out.println("=======================================");
        System.out.println("Remuneração do Gerente01: ");
        // Metodo com retorno 'void' não poder estar contido em 'println':
        gerente.imprimirRemuneracao();
        System.out.println("Bonus anual do Gerente01: " + gerente.calcularBonificacaoAnual());

        // Output do financeiro do tecnico:
        System.out.println("=======================================");
        System.out.println("Remuneração do técnico: ");
        // Metodo com retorno 'void' não poder estar contido em 'println':
        tecnico.imprimirRemuneracao();
        System.out.println("Bonus anual do técnico: " + tecnico.calcularBonificacaoAnual());

        // Instanciando a conexão bancária e o RH que a recebe:
        ConexaoBancaria conexaoBancaria = new ConexaoBancaria();
        GerenciaRH gerenciaRH = new GerenciaRH(conexaoBancaria);

        /**
         * Implementação do pagamento da bonificação anual usando a instância de RH como objeto
         * de modo a ter acesso ao metodo 'pagarBonificacaoAnual'. recebendo como argumento
         * o gerente e o tecnico*/
        System.out.println("=======================================");
        System.out.println("Bonificação Anual do gerente: ");
        gerenciaRH.pagarBonificacaoAnual(gerente);
        System.out.println("=======================================");
        System.out.println("Bonificação Anual do técnico: ");
        gerenciaRH.pagarBonificacaoAnual(tecnico);


    }
}