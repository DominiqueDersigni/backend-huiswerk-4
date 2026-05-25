public class Water extends PokemonSuper {
    private int level;
    private String defence;

    public Water(String name, String sound, String attacks, int healthpoints, int level, String defence) {
        super(name, sound,  attacks,healthpoints);
        this.level = level;
        this.defence = defence;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getDefence() {
        return defence;
    }

    public void setDefence(String defence) {
        this.defence = defence;
    }

    @Override
    public void eats() {
        System.out.println(this.getName() + " eats rain");
    }

    @Override
    public void makesounds() {
        System.out.println(this.getName() + " says Squirtle!");
    }

    public void hydroCanon() {
        System.out.println(this.getName() + "needs level " + this.getLevel() + "to use hydro canon");
    }

    public void rainDance() {
        System.out.println(this.getName() + "needs level " + this.getLevel() + "to do rain dance");
    }
}