import Services.BuscadorEndereco;
import Services.GeradorArquivoJson;
import Services.ValidadorCep;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o CEP: ");

        String cepDigitado = leitor.nextLine();

        ValidadorCep cep = new ValidadorCep();
        if (cep.validaCep(cepDigitado)){
            BuscadorEndereco novoEndereco = new BuscadorEndereco();
            GeradorArquivoJson arquivoJson = new GeradorArquivoJson();
            arquivoJson.geraArquivoJson(novoEndereco.buscaEndereco(cep.getCep()));
        };
    }
}