package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/QuadIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class QuadIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    com.sun.javafx.geom.QuadCurve2D quad;
    com.sun.javafx.geom.transform.BaseTransform transform;
    int index;

    // ========== МЕТОДЫ ==========

    QuadIterator(com.sun.javafx.geom.QuadCurve2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.QuadIterator.quad, com.sun.javafx.geom.QuadIterator.transform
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
        // Доступ к полям: com.sun.javafx.geom.QuadIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.QuadIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "quad iterator iterator out of ..."
        // Вызовы методов: com.sun.javafx.geom.QuadIterator.isDone, java.util.NoSuchElementException.<init>, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.QuadIterator.index, com.sun.javafx.geom.QuadIterator.quad, com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
