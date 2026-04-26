package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/AreaIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class AreaIterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.transform.BaseTransform transform;
    private java.util.Vector curves;
    private int index;
    private com.sun.javafx.geom.Curve prevcurve;
    private com.sun.javafx.geom.Curve thiscurve;

    // ========== МЕТОДЫ ==========

    public AreaIterator(java.util.Vector arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.Vector.size, java.util.Vector.get
        // Доступ к полям: com.sun.javafx.geom.AreaIterator.curves, com.sun.javafx.geom.AreaIterator.transform, com.sun.javafx.geom.AreaIterator.thiscurve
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
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.geom.AreaIterator.prevcurve, com.sun.javafx.geom.AreaIterator.thiscurve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 62
        // Вызовы методов: java.util.Vector.size, java.util.Vector.get, com.sun.javafx.geom.Curve.getOrder, com.sun.javafx.geom.Curve.getX1, com.sun.javafx.geom.Curve.getX0 и другие...
        // Доступ к полям: com.sun.javafx.geom.AreaIterator.prevcurve, com.sun.javafx.geom.AreaIterator.thiscurve, com.sun.javafx.geom.AreaIterator.index, com.sun.javafx.geom.AreaIterator.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "area iterator out of bounds"
        // Вызовы методов: com.sun.javafx.geom.Curve.getOrder, com.sun.javafx.geom.Curve.getX0, com.sun.javafx.geom.Curve.getY0, java.util.NoSuchElementException.<init>, com.sun.javafx.geom.Curve.getSegment и другие...
        // Доступ к полям: com.sun.javafx.geom.AreaIterator.prevcurve, com.sun.javafx.geom.AreaIterator.thiscurve, com.sun.javafx.geom.AreaIterator.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
