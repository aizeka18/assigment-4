public class ShelterDemo {
    public static void main(String[] args) {
        ShelterAnimal playfulDog = new Dog(new PlayfulBehavior());
        ShelterAnimal calmCat = new Cat(new CalmBehavior());

        playfulDog.showInfo();
        System.out.println();
        calmCat.showInfo();
    }
}