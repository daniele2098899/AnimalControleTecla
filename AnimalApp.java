package daniele.OrientacaoObjetos.AnimalControleTecla;

import java.util.Scanner;//scanner captura a entrada do usuario no teclado

// Classe principal que exibe o menu e interage com o usuário
public class AnimalApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Animal meuAnimal;

        // Escolha do tipo de animal
        System.out.println("Qual animal você quer criar?");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        String escolha = scanner.nextLine();

        if (escolha.equals("1")) {
            meuAnimal = new Cachorro("Labrador", 3);
        } else if (escolha.equals("2")) {
            meuAnimal = new Gato("Persa", 2);
        } else {
            System.out.println("Escolha inválida. Encerrando.");
            scanner.close();
            return;
        }

        // Menu de ações
        int opcao;
        do {
            System.out.println("\nEscolha uma ação:");
            System.out.println("1 - Emitir som");
            System.out.println("2 - Comer");
            System.out.println("3 - Brincar");
            System.out.println("4 - Dormir");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    meuAnimal.emitirSom();
                    break;
                case 2:
                    meuAnimal.comer();
                    break;
                case 3:
                    meuAnimal.brincar();
                    break;
                case 4:
                    meuAnimal.dormir();
                    break;
                case 0:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
