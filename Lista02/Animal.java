package Lista02;

import java.util.ArrayList;

public class Animal {

    private long id;
    private String nome;
    private int idade;
    private double peso;
    private ArrayList <String> habilidades;

    Animal (long id, String nome, int idade, double peso){

        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.habilidades = new ArrayList<>();

    }
    public long getId(){
        return id;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public void setIdade(int idade){
        this.idade = idade;
    }
    public int getIdade(){
        return idade;
    }
    public void  setPeso(double peso){
        this.peso = peso;
    }
    public double getPeso(){
        return peso;
    }
    public ArrayList<String> getHabilidades(){
        return habilidades;
    }
    public String emitirSom() {
        return "som desconhecido";
    }

    public String realizarHabilidade(String habilidade) {

        if (habilidades.contains(habilidade)) {
            return nome + " consegue " + habilidade;
        } else {
            return nome + " não consegue " + habilidade;
        }
    }





}
