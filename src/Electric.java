public class Electric extends PokemonSuper{
    private int height;
    private String special;

    public Electric(String name, String sound, String attacks, int healthpoints, int height, String special) {
        super(name, sound, attacks, healthpoints);
        this.height = height;
        this.special = special;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getSpecial() {
        return special;
    }

    public void setSpecial(String special) {
        this.special = special;
    }

    @Override
    public void eats () {
        System.out.println(this.getName() + " eats lightning");
    }
    @Override
    public void makesounds() {
        System.out.println(this.getName() + " says Pika Pika!");
    }

    public void thunderPunch(){
        System.out.println(this.getName() + " " + this.getSpecial() + " a thunder punch");
    }

    public void electroBall() {
        System.out.println(this.getName() + " " + this.getSpecial() + " an electro ball");
    }
}
