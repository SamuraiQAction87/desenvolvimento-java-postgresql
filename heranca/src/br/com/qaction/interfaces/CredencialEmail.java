package br.com.qaction.interfaces;

public class CredencialEmail implements Autenticacao {

    // Metodos obrigatórios da interface implementada:
    @Override
    public String getIdentificacao() {
        return "";
    }

    @Override
    public String getSenha() {
        return "";
    }

    @Override
    public boolean isUsaSenha() {
        return false;
    }
}
