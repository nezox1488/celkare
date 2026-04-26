package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/GeneralShapePair.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GeneralShapePair extends com.sun.javafx.geom.ShapePair {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.geom.Shape outer;
    private final com.sun.javafx.geom.Shape inner;
    private final int combinationType;

    // ========== МЕТОДЫ ==========

    public GeneralShapePair(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.Shape arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.ShapePair.<init>
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.inner, com.sun.javafx.geom.GeneralShapePair.combinationType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getCombinationType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.combinationType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.sun.javafx.geom.Shape getOuterShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.outer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.geom.Shape getInnerShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.inner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.Shape.copy, com.sun.javafx.geom.GeneralShapePair.<init>
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.inner, com.sun.javafx.geom.GeneralShapePair.combinationType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.geom.Shape.contains
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.combinationType, com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.inner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.geom.Shape.intersects, com.sun.javafx.geom.Shape.contains
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.combinationType, com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.inner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.geom.Shape.contains, com.sun.javafx.geom.Shape.intersects
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.combinationType, com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.inner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.Shape.getBounds, com.sun.javafx.geom.RectBounds.intersectWith
        // Доступ к полям: com.sun.javafx.geom.GeneralShapePair.outer, com.sun.javafx.geom.GeneralShapePair.combinationType, com.sun.javafx.geom.GeneralShapePair.inner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.GeneralShapePair.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
