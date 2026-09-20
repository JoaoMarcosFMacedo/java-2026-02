package Lista02;

public class Passaro extends Animal {

    public Passaro(long id, String nome, int idade, double peso) {

        super(id, nome, idade, peso);
        getHabilidades().add("voar");

    }

    @Override
    public String emitirSom() {
        return "piu piu";
    }
}