package rtree;

/**
 * Минимальный ограничивающий прямоугольник (MBR).
 * Используется для пространственного индексирования.
 */
public class Rectangle {

    public final double minX, minY, maxX, maxY;

    public Rectangle(double minX, double minY, double maxX, double maxY) {
        if (minX > maxX || minY > maxY) {
            throw new IllegalArgumentException("Некорректные координаты прямоугольника");
        }
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    /** Проверка пересечения двух прямоугольников */
    public boolean intersects(Rectangle other) {
        return !(other.minX > maxX ||
                other.maxX < minX ||
                other.minY > maxY ||
                other.maxY < minY);
    }

    /** Площадь прямоугольника */
    public double area() {
        return (maxX - minX) * (maxY - minY);
    }

    /** Минимальный прямоугольник, покрывающий два */
    public static Rectangle union(Rectangle a, Rectangle b) {
        return new Rectangle(
                Math.min(a.minX, b.minX),
                Math.min(a.minY, b.minY),
                Math.max(a.maxX, b.maxX),
                Math.max(a.maxY, b.maxY)
        );
    }

    @Override
    public String toString() {
        return "[" + minX + "," + minY + " → " + maxX + "," + maxY + "]";
    }
}
