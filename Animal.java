package daniele.OrientacaoObjetos.AnimalControleTecla;

// Classe abstrata que representa um animal genérico
public abstract class Animal {
    private String raca;
    private int idade;

    public Animal(String raca, int idade) {
        this.raca = raca;
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    // Método abstrato para som (será diferente em cada animal)
    public abstract void emitirSom();

    // Métodos comuns para todos os animais
    public void comer() {
        System.out.println("O " + raca + " está comendo.");
    }

    public void brincar() {
        System.out.println("O " + raca + " está brincando.");
    }

    public void dormir() {
        System.out.println("O " + raca + " está dormindo.");
    }
}
