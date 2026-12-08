package br.com.qaction.interfaces;
/**
 * Interface que define o contrato de autenticação com as operações obrigatórias para identificar,
 * autenticar e verificar a exigência de senha (getIdentificacao(), getSenha() e isUsaSenha()).*/
public interface Autenticacao {
    String getIdentificacao();
    String getSenha();
    boolean isUsaSenha();
}
