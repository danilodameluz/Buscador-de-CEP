package Services;

import Exceptions.ErroNumeroDigitosExcedido;


public class ValidadorCep {
    String cep;

    public Boolean validaCep (String cep){
        String cepFormatado = cep.replace(" ","").replace("-", "");
        try{
            validaTamanho(cepFormatado);
            validaNumeros(cepFormatado);

            this.cep = cepFormatado;
            return true;

        }catch(ErroNumeroDigitosExcedido | NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        return false;

    }

    public void validaTamanho(String cep) throws ErroNumeroDigitosExcedido {
        if (cep.length() != 8){
            throw new ErroNumeroDigitosExcedido("Formato inválido. CEP deve conter 8 dígitos");
        }
    }

    public void validaNumeros(String cep){
        if (!cep.matches("\\d+")){
            throw new NumberFormatException("Formato inválido. CEP deve conter apenas números");
        }
    }

    public String getCep() {
        return cep;
    }
}
