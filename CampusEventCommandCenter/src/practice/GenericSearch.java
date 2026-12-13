package practice;

import java.util.List;
import java.util.function.Function;

public class GenericSearch<T> {

    public T searchById(List<T> items, Function<T, Integer> getId, int id) {
        for (T item : items) {
            if (getId.apply(item) == id) {
                return item;
            }
        }
        return null;
    }
}
