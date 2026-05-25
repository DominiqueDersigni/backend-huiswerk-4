public class Main {
    public static void main(String[] args) {
        Fire charmander = new Fire("Charmander", "Char!", 100, "inferno", 50, "flamethrower");
        Water squirtle = new Water("Squirtle", "Squirtle!", "hydrocanon", 100, 2, "strong");
        Electric pikachu = new Electric("Pikachu", "Pika pika!", "thunder", 100, 40, "special");
        Grass bulbasaur = new Grass("Bulbasaur", "Bulba!", "leafstorm", 100, "berries", 0);

        charmander.makesounds();
        pikachu.eats();
    }
}