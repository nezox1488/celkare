package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Shape.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Shape {

    // ========== ПОЛЯ ==========
    public static final int RECT_INTERSECTS = -2147483648;
    public static final int OUT_LEFT = 1;
    public static final int OUT_TOP = 2;
    public static final int OUT_RIGHT = 4;
    public static final int OUT_BOTTOM = 8;

    // ========== МЕТОДЫ ==========

    public Shape() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.javafx.geom.RectBounds getBounds();

    public abstract boolean contains(float arg0, float arg1);

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Shape.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean intersects(float arg0, float arg1, float arg2, float arg3);

    public boolean intersects(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getMaxX, com.sun.javafx.geom.RectBounds.getMaxY, com.sun.javafx.geom.Shape.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean contains(float arg0, float arg1, float arg2, float arg3);

    public boolean contains(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getMaxX, com.sun.javafx.geom.RectBounds.getMaxY, com.sun.javafx.geom.Shape.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1);

    public abstract com.sun.javafx.geom.Shape copy();

    public static int pointCrossingsForPath(com.sun.javafx.geom.PathIterator arg0, float arg1, float arg2) {
        // Байткод инструкций: 206
        // Строковые константы: "missing initial moveto in path..."
        // Вызовы методов: com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.IllegalPathStateException.<init>, com.sun.javafx.geom.PathIterator.next, com.sun.javafx.geom.Shape.pointCrossingsForLine и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pointCrossingsForLine(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 83
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pointCrossingsForQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, int arg8) {
        // Байткод инструкций: 162
        // Вызовы методов: com.sun.javafx.geom.Shape.pointCrossingsForLine, java.lang.Float.isNaN, com.sun.javafx.geom.Shape.pointCrossingsForQuad и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int pointCrossingsForCubic(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, int arg10) {
        // Байткод инструкций: 218
        // Вызовы методов: com.sun.javafx.geom.Shape.pointCrossingsForLine, java.lang.Float.isNaN, com.sun.javafx.geom.Shape.pointCrossingsForCubic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int rectCrossingsForPath(com.sun.javafx.geom.PathIterator arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 245
        // Строковые константы: "missing initial moveto in path..."
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.IllegalPathStateException.<init>, com.sun.javafx.geom.PathIterator.next, com.sun.javafx.geom.Shape.rectCrossingsForLine и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int rectCrossingsForLine(int arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 253
        // Числовые константы: -2147483648, -2147483648
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int rectCrossingsForQuad(int arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, int arg11) {
        // Байткод инструкций: 245
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: com.sun.javafx.geom.Shape.rectCrossingsForLine, java.lang.Float.isNaN, com.sun.javafx.geom.Shape.rectCrossingsForQuad и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int rectCrossingsForCubic(int arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, int arg13) {
        // Байткод инструкций: 301
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: com.sun.javafx.geom.Shape.rectCrossingsForLine, java.lang.Float.isNaN, com.sun.javafx.geom.Shape.rectCrossingsForCubic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean intersectsLine(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.javafx.geom.Shape.outcode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int outcode(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 72
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void accumulate(float[] arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 354
        // Вызовы методов: com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.Shape.accumulateQuad, com.sun.javafx.geom.Shape.accumulateCubic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void accumulateQuad(float[] arg0, int arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 77
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void accumulateCubic(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 104
        // Числовые константы: 4.0, -2.0
        // Вызовы методов: com.sun.javafx.geom.Shape.accumulateCubic, java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void accumulateCubic(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 75
        // Числовые константы: 3.0, 3.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
