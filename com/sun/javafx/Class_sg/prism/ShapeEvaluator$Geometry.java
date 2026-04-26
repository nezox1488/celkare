package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/ShapeEvaluator$Geometry.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ShapeEvaluator$Geometry {

    // ========== ПОЛЯ ==========
    static final float THIRD = 0.33333334;
    static final float MIN_LEN = 0.001;
    float[] bezierCoords;
    int numCoords;
    int windingrule;
    float[] myTvals;

    // ========== МЕТОДЫ ==========

    public ShapeEvaluator$Geometry(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 499
        // Строковые константы: "missing initial moveto"
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.geom.PathIterator.getWindingRule, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.bezierCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.windingrule, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.numCoords, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendLineTo(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 21
        // Числовые константы: 0.33333334, 0.33333334, 0.33333334, 0.33333334
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator.interp, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.appendCubicTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendQuadTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 21
        // Числовые константы: 0.33333334, 0.33333334, 0.33333334, 0.33333334
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator.interp, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.appendCubicTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendCubicTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 99
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.numCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.bezierCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindingRule() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.windingrule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNumCoords() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.numCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getCoord(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.bezierCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float[] getTvals() {
        // Байткод инструкций: 235
        // Числовые константы: 0.001, 0.001
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.myTvals, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.numCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.bezierCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTvals(float[] arg0) {
        // Байткод инструкций: 264
        // Вызовы методов: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.getTvals, com.sun.javafx.sg.prism.ShapeEvaluator.interp и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.bezierCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.numCoords, com.sun.javafx.sg.prism.ShapeEvaluator$Geometry.myTvals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
