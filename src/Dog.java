class Dog extends ShelterAnimal {
    public Dog(AnimalBehavior behavior) {
        super(behavior);
    }

    @Override
    public void showInfo() {
        System.out.println("Animal: Dog");
        behavior.describeBehavior();
    }
}