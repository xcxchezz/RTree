package rtree;

import java.util.ArrayList;
import java.util.List;

/**
 * Узел R-дерева.
 * Может быть листом или внутренним узлом.
 */
class Node<T> {

    final boolean leaf;
    final List<Entry<T>> entries = new ArrayList<>();
    final List<Node<T>> children = new ArrayList<>();
    Rectangle mbr;

    Node(boolean leaf) {
        this.leaf = leaf;
    }

    /** Пересчёт минимального ограничивающего прямоугольника узла */
    void recalcMBR() {
        Rectangle r = null;

        for (Entry<T> e : entries) {
            r = (r == null) ? e.rectangle : Rectangle.union(r, e.rectangle);
        }
        for (Node<T> c : children) {
            r = (r == null) ? c.mbr : Rectangle.union(r, c.mbr);
        }

        mbr = r;
    }
}
