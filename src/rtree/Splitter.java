package rtree;

/**
 * Реализация линейного алгоритма разделения узла R-дерева.
 */
class Splitter {

    static <T> void linearSplit(Node<T> source, Node<T> a, Node<T> b) {

        a.entries.add(source.entries.get(0));
        b.entries.add(source.entries.get(1));

        a.recalcMBR();
        b.recalcMBR();

        for (int i = 2; i < source.entries.size(); i++) {
            Entry<T> e = source.entries.get(i);

            double incA =
                    Rectangle.union(a.mbr, e.rectangle).area() - a.mbr.area();
            double incB =
                    Rectangle.union(b.mbr, e.rectangle).area() - b.mbr.area();

            if (incA < incB) {
                a.entries.add(e);
                a.recalcMBR();
            } else {
                b.entries.add(e);
                b.recalcMBR();
            }
        }
    }
}
