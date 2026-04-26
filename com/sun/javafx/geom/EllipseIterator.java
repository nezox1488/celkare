package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/EllipseIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class EllipseIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    double x;
    double y;
    double field54;
    double field105;
    com.sun.javafx.geom.transform.BaseTransform transform;
    int index;
    public static final double CtrlVal = 0.5522847498307933;
    private static final double pcv = 0.7761423749153966;
    private static final double ncv = 0.22385762508460333;
    private static final double[][] ctrlpts;

    // ========== МЕТОДЫ ==========

    EllipseIterator(com.sun.javafx.geom.Ellipse2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.Ellipse2D.x, com.sun.javafx.geom.EllipseIterator.x, com.sun.javafx.geom.Ellipse2D.y, com.sun.javafx.geom.EllipseIterator.y, com.sun.javafx.geom.Ellipse2D.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindingRule() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isDone() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.geom.EllipseIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.EllipseIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 163
        // Строковые константы: "ellipse iterator out of bounds"
        // Вызовы методов: com.sun.javafx.geom.EllipseIterator.isDone, java.util.NoSuchElementException.<init>, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.EllipseIterator.index, com.sun.javafx.geom.EllipseIterator.ctrlpts, com.sun.javafx.geom.EllipseIterator.x, com.sun.javafx.geom.EllipseIterator.w, com.sun.javafx.geom.EllipseIterator.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
