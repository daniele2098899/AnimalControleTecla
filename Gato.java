package daniele.OrientacaoObjetos.AnimalControleTecla;

// Classe que herda de Animal e implementa comportamento específico
public class Gato extends Animal {

    public Gato(String raca, int idade) {
        super(raca, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("O " + getRaca() + " está miando: Miau Miau!");
    }
}
// getRaca faz parte do encapsulamento