import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 1. Merge Unique Elements
        ArrayList<String> books1 = new ArrayList<>(List.of("di", "a", "na"));
        ArrayList<String> books2 = new ArrayList<>(List.of("dia", "na"));
        Set<String> mergedBooks = new HashSet<>(books1);
        mergedBooks.addAll(books2);
        System.out.println("1. " + mergedBooks);

        // 2. Find Maximum Element (longest string)
        ArrayList<String> movies = new ArrayList<>(List.of("Avatar", "dora", "bird"));
        String longestMovie = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longestMovie.length()) {
                longestMovie = movie;
            }
        }
        System.out.println("2. " + longestMovie);

        // 3. Count Occurrences
        ArrayList<String> foods = new ArrayList<>(List.of("Pizza", "Burger", "Pizza", "Pizza"));
        int pizzaCount = 0;
        for (String food : foods) {
            if (food.equals("Pizza")) {
                pizzaCount++;
            }
        }
        System.out.println("3. " + pizzaCount);

        // 4. Remove All Matching Elements
        ArrayList<String> fruits = new ArrayList<>(List.of("Apple", "Banana", "Orange", "Banana"));
        fruits.removeIf(fruit -> fruit.equals("Banana"));
        System.out.println("4. " + fruits);

        // 5. Replace All Elements
        ArrayList<String> colors = new ArrayList<>(List.of("pink", "Black", "Green"));
        Collections.fill(colors, "Black");
        System.out.println("5. " + colors);

        // 6. Check Sublist Presence
        ArrayList<String> sports = new ArrayList<>(List.of("Football", "Basketball", "Tennis"));
        ArrayList<String> subSports = new ArrayList<>(List.of("Football", "Tennis"));
        System.out.println("6. " + sports.containsAll(subSports));

        // 7. Find Index of Element
        ArrayList<String> flowers = new ArrayList<>(List.of("Rose", "Lily", "Rose", "Tulip"));
        System.out.println("7. First: " + flowers.indexOf("Rose") +
                ", Last: " + flowers.lastIndexOf("Rose"));

        // 8. Remove Duplicates
        ArrayList<String> animals = new ArrayList<>(List.of("Cat", "Dog", "Cat", "Bird"));
        ArrayList<String> uniqueAnimals = new ArrayList<>(new HashSet<>(animals));
        System.out.println("8. " + uniqueAnimals);

        // 9. Convert ArrayList to Array
        ArrayList<String> cities = new ArrayList<>(List.of("Paris", "London", "Tokyo"));
        String[] citiesArray = cities.toArray(new String[0]);
        System.out.println("9. " + Arrays.toString(citiesArray));

        // 10. Convert Array to ArrayList
        Integer[] numbers = {1, 2, 3, 4};
        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(numbers));
        System.out.println("10. " + numberList);
    }
}