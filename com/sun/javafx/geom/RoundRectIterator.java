package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/RoundRectIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class RoundRectIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    double x;
    double y;
    double field54;
    double field105;
    double field155;
    double field156;
    com.sun.javafx.geom.transform.BaseTransform transform;
    int index;
    private static final double angle = 0.7853981633974483;
    private static final double instance7;
    private static final double config6;
    private static final double field10;
    private static final double field132;
    private static final double acv;
    private static final double[][] ctrlpts;
    private static final int[] types;

    // ========== МЕТОДЫ ==========

    RoundRectIterator(com.sun.javafx.geom.RoundRectangle2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.<init>, java.lang.Math.abs, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.javafx.geom.RoundRectangle2D.x, com.sun.javafx.geom.RoundRectIterator.x, com.sun.javafx.geom.RoundRectangle2D.y, com.sun.javafx.geom.RoundRectIterator.y, com.sun.javafx.geom.RoundRectangle2D.width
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
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.geom.RoundRectIterator.index, com.sun.javafx.geom.RoundRectIterator.ctrlpts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 35
        // Доступ к полям: com.sun.javafx.geom.RoundRectIterator.index, com.sun.javafx.geom.RoundRectIterator.ctrlpts, com.sun.javafx.geom.RoundRectIterator.aw, com.sun.javafx.geom.RoundRectIterator.ah, com.sun.javafx.geom.RoundRectIterator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "roundrect iterator out of boun..."
        // Вызовы методов: com.sun.javafx.geom.RoundRectIterator.isDone, java.util.NoSuchElementException.<init>, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.RoundRectIterator.ctrlpts, com.sun.javafx.geom.RoundRectIterator.index, com.sun.javafx.geom.RoundRectIterator.x, com.sun.javafx.geom.RoundRectIterator.w, com.sun.javafx.geom.RoundRectIterator.aw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
