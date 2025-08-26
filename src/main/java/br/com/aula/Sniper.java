package br.com.aula;

public class Sniper extends Pistoleiro {

    public Sniper(String nome) {
        super(nome);
    }

    public void mirar() {
        System.out.println(nome + " mira com precisão… 🎯");
    }

    @Override
    public void atacar() {
        System.out.println(nome + " ataca como Sniper.");
        mirar();
        atirar();
    }
}
