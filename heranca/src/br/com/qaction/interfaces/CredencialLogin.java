package br.com.qaction.interfaces;
/**
 * Classe concreta que implementa a 'interface Autenticacao' e seus métodos.*/
public class CredencialLogin implements Autenticacao {
    // Atributos:
    private final String login;
    private final String senha;

    // Construtor:
    public CredencialLogin(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }
    // ================================================
    // Metodos obrigatórios da interface implementada:
    /** Metodo get que recupera o login para autenticar a credencial. */
    @Override
    public String getIdentificacao() {
        return this.login;
    }

    /** Retorna a senha. */
    @Override
    public String getSenha() {
        return this.senha;
    }

    /** Retorna se o objeto instanciado usa credencial que requer senha ou não.*/
    @Override
    public boolean isUsaSenha() {
        return true;
    }
}
