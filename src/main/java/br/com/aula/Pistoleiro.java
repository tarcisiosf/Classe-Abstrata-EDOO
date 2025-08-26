package br.com.aula;

public class Pistoleiro extends Personagem {

    public Pistoleiro(String nome) {
        super(nome);
    }

    public void atirar() {
        System.out.println(nome + " dispara o revólver! Bang! 💥");
    }

    @Override
    public void atacar() {
        System.out.println(nome + " ataca como Pistoleiro.");
        atirar();
    }
}
