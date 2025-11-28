package n3;

import java.util.Comparator;
import java.util.Optional;

public class SearchService {
    private final Warehouse warehouse = new Warehouse();

    public final SRM srm = new SRM();

    public Optional<Candy> search(String candyName) {

        Optional<Candy> localCandy = warehouse.search(candyName);
        if (localCandy.isPresent()) {
            return localCandy;
        }
        return supplierSearch(candyName);
    }

    private Optional<Candy> supplierSearch(String candyName) {

        return srm.listSuppliers().stream()
                .map(supplierName -> srm.getProduct(supplierName, candyName))
                .filter(java.util.Objects::nonNull)
                .min(Comparator.comparing(candy -> candy.price));
    }
}
