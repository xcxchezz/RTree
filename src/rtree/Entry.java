package rtree;

/**
 * Запись R-дерева.
 * Связывает прямоугольник с пользовательскими данными.
 */
public class Entry<T> {

    public final Rectangle rectangle;
    public final T value;

    public Entry(Rectangle rectangle, T value) {
        this.rectangle = rectangle;
        this.value = value;
    }

    @Override
    public String toString() {
        return value + " " + rectangle;
    }
}
