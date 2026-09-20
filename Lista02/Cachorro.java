package Lista02;

public class Cachorro extends Animal {

    public Cachorro(long id, String nome, int idade, double peso) {

        super(id, nome, idade, peso);
        getHabilidades().add("comer e dormi");

    }

    @Override
    public String emitirSom() {
        return "auua aaauuuuuu";
    }
}