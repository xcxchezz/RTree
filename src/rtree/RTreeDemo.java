package rtree;

import java.util.List;

/**
 * Демонстрация работы R-дерева.
 * Запускается как обычное Java-приложение.
 */
public class RTreeDemo {

    public static void main(String[] args) {

        System.out.println("=== RTree DEMO ===");

        RTree<String> tree = new RTree<>(2);

        tree.insert(new Rectangle(0, 0, 2, 2), "A");
        tree.insert(new Rectangle(3, 3, 5, 5), "B");
        tree.insert(new Rectangle(1, 1, 4, 4), "C");

        System.out.println("Вставлены элементы: A, B, C");

        Rectangle query = new Rectangle(1, 1, 3, 3);
        List<Entry<String>> found = tree.search(query);

        System.out.println("Поиск в области " + query);
        for (Entry<String> e : found) {
            System.out.println("Найдено: " + e);
        }

        // Простейшая проверка (как тест)
        if (found.size() != 2) {
            throw new AssertionError("Ожидалось 2 результата");
        }

        System.out.println("✔ Тест пройден успешно");
    }
}
