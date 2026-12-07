package br.com.qaction.empresa;

public class ConexaoBancaria {
    public void enviarPagamento(String cpf, double valor) {
        System.out.println("Pagamento enviado para O CPF " + cpf + " no R$: " + valor);
    }

}
