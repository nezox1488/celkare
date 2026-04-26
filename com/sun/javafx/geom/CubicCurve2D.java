package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/CubicCurve2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CubicCurve2D extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    public float field43;
    public float field44;
    public float ctrlx1;
    public float ctrly1;
    public float ctrlx2;
    public float ctrly2;
    public float field93;
    public float field94;
    private static final int BELOW = -2;
    private static final int LOWEDGE = -1;
    private static final int INSIDE = 0;
    private static final int HIGHEDGE = 1;
    private static final int ABOVE = 2;

    // ========== МЕТОДЫ ==========

    public CubicCurve2D() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CubicCurve2D(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.CubicCurve2D.setCurve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrlx2, com.sun.javafx.geom.CubicCurve2D.y1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D eval(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.CubicCurve2D.eval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void eval(float arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.calcX, com.sun.javafx.geom.CubicCurve2D.calcY, com.sun.javafx.geom.Point2D.setLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D evalDt(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.CubicCurve2D.evalDt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void evalDt(float arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 79
        // Числовые константы: 3.0, 3.0
        // Вызовы методов: com.sun.javafx.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.ctrlx2, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.ctrly1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(float[] arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.setCurve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1, com.sun.javafx.geom.Point2D arg2, com.sun.javafx.geom.Point2D arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.setCurve
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.Point2D[] arg0, int arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.setCurve и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurve(com.sun.javafx.geom.CubicCurve2D arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.setCurve
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float getFlatnessSq(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.Line2D.ptSegDistSq, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatness(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getFlatnessSq, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatnessSq(float[] arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getFlatnessSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getFlatness(float[] arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getFlatness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFlatnessSq() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getFlatnessSq
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFlatness() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getFlatness
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void subdivide(float arg0, com.sun.javafx.geom.CubicCurve2D arg1, com.sun.javafx.geom.CubicCurve2D arg2) {
        // Байткод инструкций: 165
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.calcX, com.sun.javafx.geom.CubicCurve2D.calcY, com.sun.javafx.geom.CubicCurve2D.setCurve и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void subdivide(com.sun.javafx.geom.CubicCurve2D arg0, com.sun.javafx.geom.CubicCurve2D arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.subdivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void subdivide(com.sun.javafx.geom.CubicCurve2D arg0, com.sun.javafx.geom.CubicCurve2D arg1, com.sun.javafx.geom.CubicCurve2D arg2) {
        // Байткод инструкций: 123
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.setCurve и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void subdivide(float[] arg0, int arg1, float[] arg2, int arg3, float[] arg4, int arg5) {
        // Байткод инструкций: 229
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int solveCubic(float[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.solveCubic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int solveCubic(float[] arg0, float[] arg1) {
        // Байткод инструкций: 228
        // Числовые константы: 3.0, 9.0, 9.0, 27.0, 54.0 и еще 8
        // Вызовы методов: com.sun.javafx.geom.QuadCurve2D.solveQuadratic, java.lang.Math.sqrt, java.lang.Math.acos, java.lang.System.arraycopy, java.lang.Math.cos и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void fixRoots(float[] arg0, float[] arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 1.0E-5, 1.0E-5
        // Вызовы методов: java.lang.Math.abs, com.sun.javafx.geom.CubicCurve2D.findZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static float solveEqn(float[] arg0, int arg1, float arg2) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float findZero(float arg0, float arg1, float[] arg2) {
        // Байткод инструкций: 153
        // Числовые константы: 3.0, 1.4E-45, 1.4E-45
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.solveEqn, com.sun.javafx.geom.CubicCurve2D.getTag и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.geom.Shape.pointCrossingsForLine, com.sun.javafx.geom.Shape.pointCrossingsForCubic и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.y2, com.sun.javafx.geom.CubicCurve2D.ctrlx1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void fillEqn(float[] arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 39
        // Числовые константы: 3.0, 3.0, 3.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int evalCubic(float[] arg0, int arg1, boolean arg2, boolean arg3, float[] arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 112
        // Числовые константы: 3.0, 3.0, 3.0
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
        // Байткод инструкций: 520
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getTag, com.sun.javafx.geom.CubicCurve2D.inwards, com.sun.javafx.geom.CubicCurve2D.fillEqn, com.sun.javafx.geom.CubicCurve2D.solveCubic, com.sun.javafx.geom.CubicCurve2D.evalCubic и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.y2, com.sun.javafx.geom.CubicCurve2D.ctrlx1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.contains, com.sun.javafx.geom.Shape.intersectsLine и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.CubicIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.CubicCurve2D copy() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.<init>
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrlx2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.y2, com.sun.javafx.geom.CubicCurve2D.ctrlx1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.x2, com.sun.javafx.geom.CubicCurve2D.y2, com.sun.javafx.geom.CubicCurve2D.ctrlx1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private float calcX(float arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 3.0
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.x1, com.sun.javafx.geom.CubicCurve2D.ctrlx1, com.sun.javafx.geom.CubicCurve2D.ctrlx2, com.sun.javafx.geom.CubicCurve2D.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float calcY(float arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 3.0
        // Доступ к полям: com.sun.javafx.geom.CubicCurve2D.y1, com.sun.javafx.geom.CubicCurve2D.ctrly1, com.sun.javafx.geom.CubicCurve2D.ctrly2, com.sun.javafx.geom.CubicCurve2D.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.CubicCurve2D.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
