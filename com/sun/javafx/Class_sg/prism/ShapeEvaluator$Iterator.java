package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/ShapeEvaluator$Iterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ShapeEvaluator$Iterator implements com.sun.javafx.geom.PathIterator {

    // ========== ПОЛЯ ==========
    com.sun.javafx.geom.transform.BaseTransform field139;
    com.sun.javafx.sg.prism.ShapeEvaluator$Geometry field140;
    com.sun.javafx.sg.prism.ShapeEvaluator$Geometry field117;
    float field64;
    int cindex;

    // ========== МЕТОДЫ ==========

    public ShapeEvaluator$Iterator(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry arg1, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry arg2, float arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.at, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g0, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g1, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindingRule() {
        // Байткод инструкций: 16
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.getWindingRule
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.t, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g0, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isDone() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.getNumCoords
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.cindex, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void next() {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.cindex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentSegment(float[] arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.getNumCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.getCoord, com.sun.javafx.sg.prism.ShapeEvaluator.interp, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.cindex, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g0, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.g1, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.t, com.sun.javafx.sg.prism.ShapeEvaluator$Iterator.at
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
