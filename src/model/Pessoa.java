package model;

public class Pessoa {
    //atributos
    String cpf;
    String nome;
    int idade;
    
    //métodos
    //Construtor
    //método que tem o mesmo nome da classe
    public Pessoa(String cpf, String nome, int idade) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
    }


    //Getters and Setters
    //Nome
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    //Idade
    public void setIdade(int idade){
        this.idade = idade;
    }

    public int getIdade(){
        return this.idade;
    }

    @Override
    public String toString() {
        return "Nome: " + this.nome + " | Idade: " + this.idade + " | CPF: " + this.cpf;
    }
}