abstract class ShelterAnimal {
    protected AnimalBehavior behavior;

    public ShelterAnimal(AnimalBehavior behavior) {
        this.behavior = behavior;
    }

    public abstract void showInfo();
}