package Principal;

import Model.Endereco;
import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao Busca CEP: ");
        System.out.println("Por favor, digite o CEP: ");
        String cep = sc.nextLine();
        cep = cep.replaceAll("\\D", "");
        if (cep.length() != 8){
            System.out.println("CEP inválido");
            return;
        }
        String endereco = "https://viacep.com.br/ws/" + cep + "/json/";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();

        if (json.contains("erro")) {
            System.out.println("CEP não encontrado!");
            return;
        }
         Gson gson = new Gson();
        Endereco enderecoMeu = gson.fromJson(json, Endereco.class);
        System.out.println(enderecoMeu.toString());

        FileWriter escrita = new FileWriter("Ceps-buscados.txt", true);
        escrita.write(enderecoMeu.toString());
        escrita.write("\n");
        escrita.close();








        sc.close();
    }
}
