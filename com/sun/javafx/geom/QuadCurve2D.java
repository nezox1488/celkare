package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/QuadCurve2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class QuadCurve2D extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    public float field43;
    public float field44;
    public float ctrlx;
    public float ctrly;
    public float field93;
    public float field94;
    private static final int BELOW = -2;
    private static final int LOWEDGE = -1;
    private static final int INSIDE = 0;
    private static final int HIGHEDGE = 1;
    private static final int ABOVE = 2;

    // ========== МЕТОДЫ ==========

    public QuadCurve2D() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QuadCurve2D(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.QuadCurve2D.setCurve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.CubicCurve2D toCubic() {
        // Байткод инструкций: 48
        // Числовые константы: 3.0, 3.0, 3.0, 3.0
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.<init>
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurve(float[] arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.setCurve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1, com.sun.javafx.geom.Point2D arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.setCurve
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.Point2D[] arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.setCurve
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.QuadCurve2D arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.setCurve
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float getFlatnessSq(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDistSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatness(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDist
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatnessSq(float[] arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDistSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatness(float[] arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDist
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFlatnessSq() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDistSq
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.y2, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFlatness() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDist
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.y2, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void subdivide(com.sun.javafx.geom.QuadCurve2D arg0, com.sun.javafx.geom.QuadCurve2D arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.subdivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void subdivide(com.sun.javafx.geom.QuadCurve2D arg0, com.sun.javafx.geom.QuadCurve2D arg1, com.sun.javafx.geom.QuadCurve2D arg2) {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.setCurve и другие...
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void subdivide(float[] arg0, int arg1, float[] arg2, int arg3, float[] arg4, int arg5) {
        // Байткод инструкций: 157
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int solveQuadratic(float[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.solveQuadratic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int solveQuadratic(float[] arg0, float[] arg1) {
        // Байткод инструкций: 92
        // Числовые константы: 4.0, -2.0
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 168
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void fillEqn(float[] arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int evalQuadratic(float[] arg0, int arg1, boolean arg2, boolean arg3, float[] arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 88
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getTag(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean inwards(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 442
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.getTag, com.sun.javafx.geom.QuadCurve2D.inwards, com.sun.javafx.geom.QuadCurve2D.fillEqn, com.sun.javafx.geom.QuadCurve2D.solveQuadratic, com.sun.javafx.geom.QuadCurve2D.evalQuadratic и другие...
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.y2, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.QuadIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.QuadCurve2D copy() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.<init>
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.ctrlx, com.sun.javafx.geom.QuadCurve2D.ctrly, com.sun.javafx.geom.QuadCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.y2, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Доступ к полям: com.sun.javafx.geom.QuadCurve2D.x1, com.sun.javafx.geom.QuadCurve2D.y1, com.sun.javafx.geom.QuadCurve2D.x2, com.sun.javafx.geom.QuadCurve2D.y2, com.sun.javafx.geom.QuadCurve2D.ctrlx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
