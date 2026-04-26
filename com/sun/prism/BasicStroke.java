package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/BasicStroke.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class BasicStroke {

    // ========== ПОЛЯ ==========
    public static final int CAP_BUTT = 0;
    public static final int CAP_ROUND = 1;
    public static final int CAP_SQUARE = 2;
    public static final int JOIN_MITER = 0;
    public static final int JOIN_ROUND = 1;
    public static final int JOIN_BEVEL = 2;
    public static final int TYPE_CENTERED = 0;
    public static final int TYPE_INNER = 1;
    public static final int TYPE_OUTER = 2;
    float width;
    int type;
    int cap;
    int join;
    float miterLimit;
    float[] dash;
    float dashPhase;
    private static final int SAFE_ACCUMULATE_MASK = 91;
    private float[] tmpMiter;
    static final float SQRT_2;

    // ========== МЕТОДЫ ==========

    public BasicStroke() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(float arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(int arg0, float arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(float arg0, int arg1, int arg2, float arg3, float[] arg4, float arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(float arg0, int arg1, int arg2, float arg3, double[] arg4, float arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(int arg0, float arg1, int arg2, int arg3, float arg4, float[] arg5, float arg6) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicStroke(int arg0, float arg1, int arg2, int arg3, float arg4, double[] arg5, float arg6) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.BasicStroke.set
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0, float arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 78
        // Строковые константы: "illegal type", "negative width", "illegal end cap value" и еще 2
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.type, com.sun.prism.BasicStroke.width, com.sun.prism.BasicStroke.cap, com.sun.prism.BasicStroke.join, com.sun.prism.BasicStroke.miterLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(float[] arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "negative dash length", "dash lengths all zero"
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.dash, com.sun.prism.BasicStroke.dashPhase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(double[] arg0, float arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "negative dash length", "dash lengths all zero"
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.dash, com.sun.prism.BasicStroke.dashPhase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getLineWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getEndCap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.cap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLineJoin() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getMiterLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.miterLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isDashed() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.BasicStroke.dash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float[] getDashArray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.dash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getDashPhase() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.BasicStroke.dashPhase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.geom.Shape createStrokedShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.prism.BasicStroke.strokeRoundRectangle, com.sun.prism.BasicStroke.createCenteredStrokedShape, com.sun.prism.BasicStroke.makeIntersectedShape, com.sun.prism.BasicStroke.makeSubtractedShape
        // Доступ к полям: com.sun.prism.BasicStroke.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isCW(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void computeOffset(float arg0, float arg1, float arg2, float[] arg3, int arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeMiter(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float[] arg8, int arg9) {
        // Байткод инструкций: 58
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateQuad(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 85
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateCubic(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 83
        // Числовые константы: 3.0, 3.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateCubic(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 110
        // Числовые константы: 4.0, -2.0
        // Вызовы методов: com.sun.prism.BasicStroke.accumulateCubic, java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accumulateShapeBounds(float[] arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 729
        // Вызовы методов: com.sun.javafx.geom.Shape.accumulate, com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.prism.BasicStroke.createStrokedShape, com.sun.javafx.geom.Shape.getPathIterator, com.sun.prism.BasicStroke.getLineWidth и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulate(float arg0, float arg1, float arg2, float arg3, float[] arg4) {
        // Байткод инструкций: 99
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateOrdered(float arg0, float arg1, float arg2, float arg3, float[] arg4) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateJoin(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float[] arg10, float arg11) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.prism.BasicStroke.accumulateBevel, com.sun.prism.BasicStroke.accumulateMiter, com.sun.prism.BasicStroke.accumulateOrdered и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateCap(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float[] arg6, float arg7) {
        // Байткод инструкций: 66
        // Вызовы методов: com.sun.prism.BasicStroke.accumulate, com.sun.prism.BasicStroke.accumulateOrdered и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.cap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateMiter(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float[] arg10, float arg11) {
        // Байткод инструкций: 128
        // Вызовы методов: com.sun.prism.BasicStroke.accumulateBevel, com.sun.prism.BasicStroke.isCW, com.sun.prism.BasicStroke.computeMiter, com.sun.prism.BasicStroke.accumulateOrdered и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.tmpMiter, com.sun.prism.BasicStroke.miterLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void accumulateBevel(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float[] arg6) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.BasicStroke.accumulate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape createCenteredStrokedShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.shape.ShapeUtil.createCenteredStrokedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.Shape strokeRoundRectangle(com.sun.javafx.geom.RoundRectangle2D arg0) {
        // Байткод инструкций: 290
        // Строковые константы: "Unrecognized line join style"
        // Числовые константы: 0.9, 0.9
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.prism.BasicStroke.isDashed, com.sun.javafx.geom.RoundRectangle2D.<init>, com.sun.prism.BasicStroke.makeBeveledRect, java.lang.InternalError.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height, com.sun.javafx.geom.RoundRectangle2D.arcWidth, com.sun.javafx.geom.RoundRectangle2D.arcHeight, com.sun.prism.BasicStroke.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.Shape makeBeveledRect(float arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 68
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.closePath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.geom.Shape makeIntersectedShape(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.Shape arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.BasicStroke$CAGShapePair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.geom.Shape makeSubtractedShape(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.Shape arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.BasicStroke$CAGShapePair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.width, com.sun.prism.BasicStroke.join, com.sun.prism.BasicStroke.cap, com.sun.prism.BasicStroke.miterLimit, com.sun.prism.BasicStroke.dash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.util.Arrays.equals и другие...
        // Доступ к полям: com.sun.prism.BasicStroke.width, com.sun.prism.BasicStroke.join, com.sun.prism.BasicStroke.cap, com.sun.prism.BasicStroke.miterLimit, com.sun.prism.BasicStroke.dash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.BasicStroke copy() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.BasicStroke.<init>
        // Доступ к полям: com.sun.prism.BasicStroke.type, com.sun.prism.BasicStroke.width, com.sun.prism.BasicStroke.cap, com.sun.prism.BasicStroke.join, com.sun.prism.BasicStroke.miterLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
