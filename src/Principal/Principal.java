package Principal;

import Model.Arquivo;
import Model.ConsultaCEP;
import Model.Endereco;
import com.google.gson.Gson;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao NexusCEP");
        System.out.println("Digite o CEP! ");
        String cep = sc.nextLine(); // armazena o dados colhidos
        cep =  cep.replaceAll("\\D", ""); //serve para limpar pontos e traços
        ConsultaCEP consultaCEP = new ConsultaCEP(); // instanciando uma classe
        try {
          Endereco novoEndereco = consultaCEP.buscaEndereco(cep); // aqui a gente instancia a classe para buscar o CEP
            System.out.println(novoEndereco);
            Arquivo arquivo = new  Arquivo();
            arquivo.GeraJson(novoEndereco);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando ");

        }


        }
    }
