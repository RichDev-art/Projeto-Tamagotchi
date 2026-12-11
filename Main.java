import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<AnimalTamagotchi> animais = new ArrayList<>();
        animais.add(new Cachorro("Tonho da Bolinha"));
        animais.add(new Gato("Gertrudes"));
        animais.add(new Passaro("Valdisney"));

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== MENU TAMAGOTCHI ===");
            for (int i = 0; i < animais.size(); i++) {
                System.out.println("[" + (i + 1) + "] " + animais.get(i).getNome() + " (" + animais.get(i).getEspecie() + ")");
            }

            System.out.println("\n1 - Alimentar (comer)");
            System.out.println("2 - Brincar (brincar)");
            System.out.println("3 - Dormir (dormir)");
            System.out.println("4 - Ver status de todos");
            System.out.println("5 - Rodada geral (Polimorfismo em todos)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!sc.hasNextInt()) {
                System.out.println("Digite apenas números!");
                sc.next();
                continue;
            }
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 3) {
                System.out.print("Escolha o animal (1 a " + animais.size() + "): ");
                if (!sc.hasNextInt()) {
                    System.out.println("Digite apenas números!");
                    sc.next();
                    continue;
                }
                int indice = sc.nextInt() - 1;

                if (indice >= 0 && indice < animais.size()) {
                    AnimalTamagotchi escolhido = animais.get(indice);
                    executarComComparacao(escolhido, opcao);
                } else {
                    System.out.println("Animal inválido!");
                }
            } else if (opcao == 4) {
                System.out.println("\n=== STATUS ATUAL DE TODOS ===");
                for (AnimalTamagotchi animal : animais) {
                    animal.mostrar();
                    System.out.println("----------------------------------------");
                }
            } else if (opcao == 5) {
                System.out.println("\n=== RODADA GERAL (POLIMORFISMO) ===");
                for (AnimalTamagotchi animal : animais) {
                    executarComComparacao(animal, 1);
                    executarComComparacao(animal, 2);
                    executarComComparacao(animal, 3);
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }
        }

        System.out.println("Encerrando o Tamagotchi. Até mais!");
        sc.close();
    }

    private static void executarComComparacao(AnimalTamagotchi animal, int acao) {
        System.out.println("\n--- ANTES ---");
        animal.mostrar();

        if (acao == 1) {
            animal.comer();
        } else if (acao == 2) {
            animal.brincar();
        } else if (acao == 3) {
            animal.dormir();
        }

        System.out.println("--- DEPOIS ---");
        animal.mostrar();
        System.out.println("========================================");
    }
}