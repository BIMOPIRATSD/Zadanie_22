package n3;
import java.util.Optional;

public class Practicum {
    public static void main(String[] args) {

        SearchService searchService = new SearchService();

        Optional<Candy> result = searchService.search("Африка");
        if (result.isPresent()) {
            Candy candy = result.get();
            System.out.println(String.format(
                    "Товар \"%s\" доступен в количестве %d кг по цене %.2f руб за кг",
                    candy.name, candy.amount, candy.price
            ));
        } else {
            System.out.println("Данный товар не найден.");
        }
    }
}