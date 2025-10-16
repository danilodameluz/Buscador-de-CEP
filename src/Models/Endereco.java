package Models;

public class Endereco {
    private String cep;
    private String logradouro;
    private String bairro;
    private String cidade;
    private String estado;
    private int ddd;

    public Endereco(String cep, String logradouro, String bairro, String cidade, String estado, int ddd) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.ddd = ddd;
    }

    public Endereco(EnderecoDTO enderecoDTO){
        this.cep = enderecoDTO.cep();
        this.logradouro = enderecoDTO.logradouro();
        this.bairro = enderecoDTO.bairro();
        this.cidade = enderecoDTO.localidade();
        this.estado = enderecoDTO.uf();
        this.ddd = Integer.parseInt(enderecoDTO.ddd());
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getDdd() {
        return ddd;
    }

    public void setDdd(int ddd) {
        this.ddd = ddd;
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "cep= " + cep +
                ", logradouro= " + logradouro +
                ", bairro= " + bairro +
                ", cidade= " + cidade +
                ", estado= " + estado +
                ", ddd= " + ddd +
                "}";
    }
}
