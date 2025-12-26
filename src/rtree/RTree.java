package rtree;

import java.util.ArrayList;
import java.util.List;

/**
 * Обобщённая реализация R-дерева.
 * @param <T> тип хранимых данных
 */
public class RTree<T> {

    private final int maxEntries;
    private Node<T> root;

    public RTree(int maxEntries) {
        this.maxEntries = maxEntries;
        this.root = new Node<>(true);
    }

    /** Вставка элемента в дерево */
    public void insert(Rectangle rectangle, T value) {
        Entry<T> entry = new Entry<>(rectangle, value);
        insert(root, entry);

        if (root.entries.size() > maxEntries) {
            splitRoot();
        }
    }

    private void insert(Node<T> node, Entry<T> entry) {
        if (node.leaf) {
            node.entries.add(entry);
        } else {
            Node<T> best = node.children.get(0);

            for (Node<T> child : node.children) {
                double inc =
                        Rectangle.union(child.mbr, entry.rectangle).area()
                                - child.mbr.area();
                double bestInc =
                        Rectangle.union(best.mbr, entry.rectangle).area()
                                - best.mbr.area();

                if (inc < bestInc) {
                    best = child;
                }
            }
            insert(best, entry);
        }
        node.recalcMBR();
    }

    private void splitRoot() {
        Node<T> a = new Node<>(root.leaf);
        Node<T> b = new Node<>(root.leaf);

        Splitter.linearSplit(root, a, b);

        root = new Node<>(false);
        root.children.add(a);
        root.children.add(b);
        root.recalcMBR();
    }

    /** Поиск элементов, пересекающихся с областью */
    public List<Entry<T>> search(Rectangle area) {
        List<Entry<T>> result = new ArrayList<>();
        search(root, area, result);
        return result;
    }

    private void search(Node<T> node, Rectangle area, List<Entry<T>> out) {
        if (node.mbr == null || !node.mbr.intersects(area)) return;

        if (node.leaf) {
            for (Entry<T> e : node.entries) {
                if (e.rectangle.intersects(area)) {
                    out.add(e);
                }
            }
        } else {
            for (Node<T> child : node.children) {
                search(child, area, out);
            }
        }
    }
}
