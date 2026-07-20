import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) throws Exception {

        List<Apple> apples = List.of(

            new Apple(Color.GREEN, 120),
            new Apple(Color.RED, 170),
            new Apple(Color.GREEN, 150),
            new Apple(Color.RED, 110),
            new Apple(Color.GREEN, 89),
            new Apple(Color.RED, 75),
            new Apple(Color.GREEN, 180),
            new Apple(Color.RED, 115)

        );

        List<Apple> redApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.RED));

        List<Apple> greenApples = filterApples(apples, (Apple a) -> a.getColor().equals(Color.GREEN));

        List<Apple> lightApples = filterApples(apples, (Apple a) -> a.getWeight() < 150);

        List<Apple> heavyApples = filterApples(apples, (Apple a) -> a.getWeight() > 150);

        for (Apple apple : redApples) {
            System.out.println(apple.getColor());
        }

        for (Apple apple : greenApples) {
            System.out.println(apple.getColor());
        }

        for (Apple apple : lightApples) {
            System.out.println(apple.getWeight());
        }

        for (Apple apple : heavyApples) {
            System.out.println(apple.getWeight());
        }

    }

    public static List<Apple> filterApples(List<Apple> apples, Predicate<Apple> predicate) {

        List<Apple> result = new ArrayList<>();

        for (Apple apple : apples) {

            if (predicate.test(apple)) {
                result.add(apple);
            }

        }

        return result;
    }

}
