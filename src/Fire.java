public class Fire extends PokemonSuper {
    private int weight;
    private String attack;

    public Fire(String name, String sound, int healthpoints, String attacks, int weight, String attack) {
        super(name, sound,  attacks, healthpoints);
        this.weight = weight;
        this.attack = attack;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getAttack() {
        return attack;
    }

    public void setAttack(String attack) {
        this.attack = attack;
    }

    @Override
    public void eats () {
        System.out.println(this.getName() + " eats lava");
    }

    @Override
    public void makesounds() {
        System.out.println(this.getName() + " says Char!");
    }

    public void inferno(){
        System.out.println(this.getName() + " " + this.getAttack() + " inferno");
    }

    public void fireLash() {
        System.out.println(this.getName() + " " + this.getAttack() + " fireLash");
    }
}
