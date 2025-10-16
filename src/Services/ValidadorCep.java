package Services;

import Exceptions.ErroNumeroDigitosExcedido;


public class ValidadorCep {
    String cep;

    public Boolean validaCep (String cep){
        String cepFormatado = cep.replace(" ","").replace("-", "");
        try{
            if (cepFormatado.length() != 8){
                throw new ErroNumeroDigitosExcedido("Formato inválido. CEP deve conter 8 dígitos");
            }else if (!cepFormatado.matches("^[0-9]+$")){
                throw new NumberFormatException("Formato inválido. CEP deve conter apenas números");
            }else{
                this.cep = cepFormatado;
                return true;
            }
        }catch(ErroNumeroDigitosExcedido | NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        return false;

    }

    public String getCep() {
        return cep;
    }
}
