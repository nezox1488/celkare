package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/ArcIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ArcIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    double x;
    double y;
    double field54;
    double field105;
    double angStRad;
    double increment;
    double field132;
    com.sun.javafx.geom.transform.BaseTransform transform;
    int index;
    int arcSegs;
    int lineSegs;

    // ========== МЕТОДЫ ==========

    ArcIterator(com.sun.javafx.geom.Arc2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 148
        // Числовые константы: 360.0, -360.0, 1.5707963267948966, 0.5522847498307933, 90.0
        // Вызовы методов: java.lang.Object.<init>, java.lang.Math.toRadians, java.lang.Math.abs, java.lang.Math.ceil, com.sun.javafx.geom.ArcIterator.btan и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.ArcIterator.w, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.ArcIterator.h, com.sun.javafx.geom.Arc2D.x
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
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.javafx.geom.ArcIterator.index, com.sun.javafx.geom.ArcIterator.arcSegs, com.sun.javafx.geom.ArcIterator.lineSegs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.ArcIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double btan(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2.0, 1.3333333333333333
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 225
        // Строковые константы: "arc iterator out of bounds"
        // Вызовы методов: com.sun.javafx.geom.ArcIterator.isDone, java.util.NoSuchElementException.<init>, java.lang.Math.cos, java.lang.Math.sin, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.ArcIterator.angStRad, com.sun.javafx.geom.ArcIterator.index, com.sun.javafx.geom.ArcIterator.x, com.sun.javafx.geom.ArcIterator.w, com.sun.javafx.geom.ArcIterator.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
