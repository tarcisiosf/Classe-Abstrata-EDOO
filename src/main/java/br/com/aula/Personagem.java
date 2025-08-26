package br.com.aula;

public abstract class Personagem {
    protected String nome;

    public Personagem(String nome) {
        this.nome = nome;
    }

    public void dizerNome() {
        System.out.println("Eu sou " + nome + "!");
    }

    public abstract void atacar();
}
