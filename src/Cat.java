class Cat extends ShelterAnimal {
    public Cat(AnimalBehavior behavior) {
        super(behavior);
    }

    @Override
    public void showInfo() {
        System.out.println("Animal: Cat");
        behavior.describeBehavior();
    }
}
