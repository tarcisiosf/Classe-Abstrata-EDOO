package br.com.aula;


public class App {
    public static void main(String[] args) {
        Personagem p1 = new Pistoleiro("Tarcísio");
        Personagem p2 = new Sniper("Anna Luiza");

        p1.dizerNome();
        p1.atacar();

        System.out.println("-----");

        p2.dizerNome();
        p2.atacar();
    }
}
