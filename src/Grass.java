public class Grass extends PokemonSuper{
    private String food;
    private int xp;

    public Grass(String name, String sound, String attacks, int healthpoints, String food, int xp) {
        super(name, sound, attacks, healthpoints);
        this.food = food;
        this.xp = xp;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    @Override
    public void eats () {
        System.out.println(this.getName() + " eats leaves");
    }
    @Override
    public void makesounds() {
        System.out.println(this.getName() + " says Bulba!");
    }

    public void leafStorm(){
        System.out.println(this.getName() + "uses " + this.getXp() + "xp for a leaf storm");
    }

    public void leaveBlade() {
        System.out.println(this.getName() + "uses " + this.getXp() + "xp for leave blade");
    }
}
