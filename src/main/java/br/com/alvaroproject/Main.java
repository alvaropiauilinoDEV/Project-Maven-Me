package br.com.alvaroproject;

import com.google.gson.Gson;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        var pessoa = new Pessoa("Alvaro" , 18);
        var gson = new Gson();
        String json = gson.toJson(pessoa);

        System.out.println(json);
    }
}
class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    
        
    }



    
} 