package javafx.geometry;

// Декомпилировано с демаппингом из: javafx/geometry/Bounds.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Bounds {

    // ========== ПОЛЯ ==========
    private double minX;
    private double minY;
    private double minZ;
    private double width;
    private double height;
    private double depth;
    private double maxX;
    private double maxY;
    private double maxZ;

    // ========== МЕТОДЫ ==========

    public final double getMinX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getMinY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getMinZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getDepth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getMaxX() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.maxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getMaxY() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getMaxZ() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.geometry.Bounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getCenterX() {
        // Байткод инструкций: 8
        // Числовые константы: 0.5
        // Вызовы методов: javafx.geometry.Bounds.getMaxX, javafx.geometry.Bounds.getMinX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getCenterY() {
        // Байткод инструкций: 8
        // Числовые константы: 0.5
        // Вызовы методов: javafx.geometry.Bounds.getMaxY, javafx.geometry.Bounds.getMinY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getCenterZ() {
        // Байткод инструкций: 8
        // Числовые константы: 0.5
        // Вызовы методов: javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract boolean isEmpty();

    public abstract boolean contains(javafx.geometry.Point2D arg0);

    public abstract boolean contains(javafx.geometry.Point3D arg0);

    public abstract boolean contains(double arg0, double arg1);

    public abstract boolean contains(double arg0, double arg1, double arg2);

    public abstract boolean contains(javafx.geometry.Bounds arg0);

    public abstract boolean contains(double arg0, double arg1, double arg2, double arg3);

    public abstract boolean contains(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract boolean intersects(javafx.geometry.Bounds arg0);

    public abstract boolean intersects(double arg0, double arg1, double arg2, double arg3);

    public abstract boolean intersects(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    protected Bounds(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.geometry.Bounds.minX, javafx.geometry.Bounds.minY, javafx.geometry.Bounds.minZ, javafx.geometry.Bounds.width, javafx.geometry.Bounds.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
