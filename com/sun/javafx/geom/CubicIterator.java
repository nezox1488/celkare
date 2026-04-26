package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/CubicIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CubicIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    com.sun.javafx.geom.CubicCurve2D cubic;
    com.sun.javafx.geom.transform.BaseTransform transform;
    int index;

    // ========== МЕТОДЫ ==========

    CubicIterator(com.sun.javafx.geom.CubicCurve2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.CubicIterator.cubic, com.sun.javafx.geom.CubicIterator.transform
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
        // Доступ к полям: com.sun.javafx.geom.CubicIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.CubicIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "cubic iterator iterator out of..."
        // Вызовы методов: com.sun.javafx.geom.CubicIterator.isDone, java.util.NoSuchElementException.<init>, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicIterator.index, com.sun.javafx.geom.CubicIterator.cubic, com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
