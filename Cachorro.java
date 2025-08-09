package daniele.OrientacaoObjetos.AnimalControleTecla;

// Subclasse que representa um cachorro
public class Cachorro extends Animal {

    public Cachorro(String raca, int idade) {
        super(raca, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("O " + getRaca() + " está latindo: Au au!");
    }
}
