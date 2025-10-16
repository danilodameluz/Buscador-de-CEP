package Services;

import Models.Endereco;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorArquivoJson {
    Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public void geraArquivoJson ( Endereco endereco) throws IOException {
        FileWriter arquivo = new FileWriter(endereco.getCep() + ".json");
        arquivo.write(gson.toJson(endereco));
        arquivo.close();
    }
}
