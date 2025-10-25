import java.util.Random;

public class StoryGenerator {
    public static void main(String[] args) {
        String[] names = {"Alex", "Sam", "Jamie", "Taylor", "Jordan"};
        String[] places = {"forest", "city", "castle", "space station", "desert"};
        String[] actions = {"found a mysterious key", "fought a dragon", "discovered a portal", "made a robot", "saved a cat"};
        String[] endings = {"and became a hero.", "but lost their memory.", "and vanished mysteriously.", "and wrote a book about it.", "and met an alien."};

        Random rand = new Random();
        String story = names[rand.nextInt(names.length)] + " went to the " +
                       places[rand.nextInt(places.length)] + " and " +
                       actions[rand.nextInt(actions.length)] + " " +
                       endings[rand.nextInt(endings.length)];

        System.out.println("📖 Your Random Story:\n" + story);
    }
}
