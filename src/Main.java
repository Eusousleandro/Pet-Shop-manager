import entities.Machine;
import entities.Pet;

import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private final static Machine machine = new Machine();

    public static void main(String[] args) {
        var options = -1;

        do {
            System.out.println("====Escolha uma das opçoes====");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar a água da máquina");
            System.out.println("5 - Verificar o shampoo  da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar o pet na máquina");
            System.out.println("8 - Retirar o pet na máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");
            options = scanner.nextInt();

            switch (options) {
                case 1 -> machine.takeAShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> ckeckIfHashMachine();
                case 7 -> setPetInMachine();
                case 8 -> machine.removePet();
                case 9 -> machine.mash();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção Inválida");
            }
        } while (options != 0);
    }

    public static void setWater() {
        System.out.println("Tentando colocar a água na máquina");
        machine.addWater();
    }

    public static void setShampoo() {
        System.out.println("Tentando colocar o shampoo na máquina");
        machine.addShampoo();
    }

    public static void verifyWater() {
        var amount = machine.getWater();
        System.out.println("A máquina está no momento com " + amount + " litro(s) de shampoo");
    }
    public static void verifyShampoo() {
        var amount = machine.getShampoo();
        System.out.println("A máquina está no momento com " + amount + " litro(s) de shampoo");
    }

    public static void ckeckIfHashMachine() {
        var hasPet = machine.hasPet();
        System.out.println(hasPet ? "Não tem pet na máquina" : "Tem pet na máquina");
    }

    public static void setPetInMachine() {
        var name = "";
        while (name.isEmpty()) {
            System.out.println("Informe o nome do pet:");
            name = scanner.next();
        }
        var pet = new Pet(name);
        machine.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi adicionado com sucesso na máquina!");
    }
}
