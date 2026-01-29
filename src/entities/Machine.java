package entities;

public class Machine {
    private int water;
    private int shampoo;
    private boolean clean;
    private Pet pet;

    public void takeAShower() {
        if (pet == null) {
            System.out.println("Coloque o pet na máquina para iniciar o banho");
            return;
        }

        water -= 10;
        shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + "está limpo");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade da água já está no máximo.");
            return;
        }

        water += 2;
    }
    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("A capacidade de shampoo já está no máximo.");
            return;
        }

        shampoo += 2;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if (!clean) {
            System.out.println("A máquina está suja, para colocar o pet é necessário limpá-la");
        }

        if (hasPet()) {
            System.out.println("O pet " + pet.getName() + "está na máquina nesse momento");
        }

        pet = pet;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public void removePet() {
        clean = this.pet.isClean();
        System.out.println("O pet " + pet.getName() + "foi retirado com sucesso!");
        pet = null;
    }

    public void mash() {
        water -= 10;
        shampoo -= 2;
        clean = true;
        System.out.println("A máquina está limpa!");
    }

}
