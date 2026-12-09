package br.com.qaction.interfaces;
/** Implementação da autenticação mediante biometria com foto do rosto.
 *  Ou seja, não usa senha. */
public class CredencialBiometrica implements Autenticacao {
    // Armazena foto do rosto:
    private byte[] fotoRosto;

    // Construtor:
    public CredencialBiometrica(byte[] fotoRosto) {
        this.fotoRosto = fotoRosto;
    }

    @Override
    public String getIdentificacao() {
        return new String(this.fotoRosto);
    }

    @Override
    public String getSenha() {
        return null;
    }

    @Override
    public boolean isUsaSenha() {
        return false;
    }
}
