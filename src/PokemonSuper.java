public abstract class PokemonSuper {
    private String name;
    private String sound;
    private String attacks;
    private int healthpoints;

    public PokemonSuper(String name, String sound, String attacks, int healthpoints) {
        this.name = name;
        this.sound = sound;
        this.attacks = attacks;
        this.healthpoints = healthpoints;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    public String getAttacks() {
        return attacks;
    }

    public void setAttacks(String attacks) {
        this.attacks = attacks;
    }

    public int getHealthpoints() {
        return healthpoints;
    }

    public void setHealthpoints(int healthpoints) {
        this.healthpoints = healthpoints;
    }

    public abstract void makesounds();

    public abstract void eats();

}
