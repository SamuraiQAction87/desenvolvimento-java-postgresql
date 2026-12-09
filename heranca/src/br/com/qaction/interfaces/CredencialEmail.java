package br.com.qaction.interfaces;
/**
 * Classe concreta que implementa a 'interface Autenticacao' e seus métodos.*/
public class CredencialEmail implements Autenticacao {
    // Atributos:
    private String email;
    private String senha;

    // Construtor:
    public CredencialEmail(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }
    // ================================================
    // Metodos obrigatórios da interface implementada:
    /** Metodo get que recupera o email para autenticar a credencial. */
    @Override
    public String getIdentificacao() {
        return this.email;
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
