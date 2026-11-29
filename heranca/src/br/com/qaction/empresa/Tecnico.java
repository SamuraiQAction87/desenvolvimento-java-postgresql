package br.com.qaction.empresa;

public class Tecnico extends Funcionario {
    private String especialidade;


    // Getters e Setters:
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {

        this.especialidade = especialidade;
    }

    /**
    * Implementação do 'abstract method' 'calcularBonificacaoAnual()' da SuperClasse
    * 'Funcionario':
     * */
    @Override
    public double calcularBonificacaoAnual() {
        return super.getSalario() * 2;
    }
}
