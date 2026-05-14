package Model;

public class Endereco {

    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String estado;
    private int numero;


    public Endereco (String cep, String logradouro, String complemento,
                     String bairro
            , String localidade, String estado, int numero) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.complemento = complemento;
        this.bairro = bairro;
        this.localidade = localidade;
        this.estado = estado;
        this.numero = numero;

    }
    public String getCep() {
        return cep;
    }
    public String getLogradouro() {
        return logradouro;
    }
    public String getComplemento() {
        return complemento;
    }
    public String getBairro(){
        return bairro;
    }
    public String getLocalidade(){
        return localidade;
    }
    public String getEstado(){
        return estado;
    }
    public int getNumero(){
        return numero;
    }

    @Override
    public String toString() {
        return "O CEP: " + cep +
                "\n o logradouro é: " + logradouro +
                "\n complemento: " + complemento +
                " \n bairro: " + bairro +
                " \n a cidade: " + localidade +
                "\n estado: " + estado;
    }
}
