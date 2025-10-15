package Exceptions;

public class ErroNumeroDigitosExcedido extends Exception{
    private String mensagem;

    public ErroNumeroDigitosExcedido(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
