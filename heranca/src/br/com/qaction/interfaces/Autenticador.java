package br.com.qaction.interfaces;

public class Autenticador {
    public boolean autenticar(Autenticacao autenticacao) {
        String identificacao = autenticacao.getIdentificacao();

        if (autenticacao.isUsaSenha()) {
            String senha = autenticacao.getSenha();
            // 1º Pegar a senha do user na base por meio de 'identificacao'.
            // 2º Verificar se a senha da base é igual à senha informada.
            return true;
        } else {
            // 1º Buscar user no BD por meio de 'identificacao'.
            return false;
        }

    }














}
