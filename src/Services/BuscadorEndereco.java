package Services;

import Models.Endereco;
import Models.EnderecoDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BuscadorEndereco {

    Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public Endereco buscaEndereco(String cep){

        String enderecoWeb = "http://viacep.com.br/ws/" + cep + "/json/";
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(enderecoWeb))
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());


            EnderecoDTO enderecoDTO = gson
                    .fromJson(response.body(), EnderecoDTO.class);

            Endereco endereco = new Endereco(enderecoDTO);
            System.out.println(endereco);

            return endereco;

        }catch (Exception e){
            System.out.println(e);
            System.out.println(e.getMessage());
        }

        return new Endereco("00000000","","","","",00);
    }
}
