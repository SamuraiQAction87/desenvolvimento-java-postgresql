package br.com.qaction.interfaces;
/**
 * A interface 'Autenticacao' é um molde parcial - para uma classe concreta 'Autenticador' - com os seguintes métodos:
 *  * getIdentificacao: permite identificar a pessoa que está se autenticando.
 *  * getSenha: para autenticar a pessoa identificada.
 *  * isUsaSenha: booleano que verifica se o tipo de autenticação pede senha.*/
public interface Autenticacao {
    String getIdentificacao();
    String getSenha();
    boolean isUsaSenha();
}
