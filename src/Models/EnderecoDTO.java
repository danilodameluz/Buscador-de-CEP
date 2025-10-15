package Models;

public record EnderecoDTO(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        String ddd) {
}
