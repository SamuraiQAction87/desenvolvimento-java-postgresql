package br.com.qaction.interfaces;

public class Main {
    public static void main(String[] args) {
        Autenticador autenticador = new Autenticador();

        Autenticacao email = new CredencialEmail("devqaops01@email.com", "369");
        boolean isAutenticado = autenticador.autenticar(email);

        Autenticacao usuario = new CredencialLogin("Jacó", "369");
        boolean isUsuarioAutenticado = autenticador.autenticar(usuario);

        Autenticacao biometrica = new CredencialBiometrica(new byte[] {});
        boolean isBiometriaAutenticada = autenticador.autenticar(biometrica);
    }
}


















