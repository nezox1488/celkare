package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Path2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Path2D extends com.sun.javafx.geom.Shape implements com.sun.javafx.geom.PathConsumer2D {

    // ========== ПОЛЯ ==========
    static final int[] curvecoords;
    public static final int WIND_EVEN_ODD = 0;
    public static final int WIND_NON_ZERO = 1;
    private static final byte SEG_MOVETO = 0;
    private static final byte SEG_LINETO = 1;
    private static final byte SEG_QUADTO = 2;
    private static final byte SEG_CUBICTO = 3;
    private static final byte SEG_CLOSE = 4;
    byte[] pointTypes;
    int numTypes;
    int numCoords;
    int windingRule;
    static final int INIT_SIZE = 20;
    static final int EXPAND_MAX = 500;
    static final int EXPAND_MAX_COORDS = 1000;
    float[] floatCoords;
    float moveX;
    float moveY;
    float prevX;
    float prevY;
    float currX;
    float currY;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Path2D() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path2D(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path2D(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.Path2D.setWindingRule
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path2D(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path2D(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 229
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.Path2D.setWindingRule, java.util.Arrays.copyOf, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path2D(int arg0, byte[] arg1, int arg2, float[] arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.Point2D getPoint(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean close(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkAndGetIntRect(com.sun.javafx.geom.Rectangle arg0, float arg1) {
        // Байткод инструкций: 363
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.5 и еще 3
        // Вызовы методов: com.sun.javafx.geom.Path2D.close, com.sun.javafx.geom.Rectangle.setBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void needRoom(boolean arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "missing initial moveto in path..."
        // Вызовы методов: com.sun.javafx.geom.IllegalPathStateException.<init>, com.sun.javafx.geom.Path2D.expandPointTypes, com.sun.javafx.geom.Path2D.expandCoords и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static byte[] expandPointTypes(byte[] arg0, int arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "pointTypes exceeds maximum cap..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.Math.max, java.lang.AssertionError.<init>, java.util.Arrays.copyOf и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float[] expandCoords(float[] arg0, int arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "coords exceeds maximum capacit..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.Math.max, java.lang.AssertionError.<init>, java.util.Arrays.copyOf и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void moveTo(float arg0, float arg1) {
        // Байткод инструкций: 104
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void moveToRel(float arg0, float arg1) {
        // Байткод инструкций: 116
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lineTo(float arg0, float arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lineToRel(float arg0, float arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void quadTo(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.prevX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void quadToRel(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void quadToSmooth(float arg0, float arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void quadToSmoothRel(float arg0, float arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void curveTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.prevX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void curveToRel(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 112
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void curveToSmooth(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 106
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void curveToSmoothRel(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 118
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void ovalQuadrantTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 24
        // Строковые константы: "missing initial moveto in path..."
        // Вызовы методов: com.sun.javafx.geom.IllegalPathStateException.<init>, com.sun.javafx.geom.Path2D.appendOvalQuadrant
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.currY, com.sun.javafx.geom.Path2D$CornerPrefix.CORNER_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void appendOvalQuadrant(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, com.sun.javafx.geom.Path2D$CornerPrefix arg8) {
        // Байткод инструкций: 358
        // Строковые константы: "0 <= tfrom <= tto <= 1 require..."
        // Числовые константы: 0.5522847498307933, 0.5522847498307933, 0.5522847498307933, 0.5522847498307933
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.curveTo и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D$CornerPrefix.MOVE_THEN_CORNER, com.sun.javafx.geom.Path2D$CornerPrefix.LINE_THEN_CORNER, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.currY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void arcTo(float arg0, float arg1, float arg2, boolean arg3, boolean arg4, float arg5, float arg6) {
        // Байткод инструкций: 427
        // Строковые константы: "missing initial moveto in path..."
        // Числовые константы: 2.0, 2.0, 1.5707963267948966
        // Вызовы методов: com.sun.javafx.geom.IllegalPathStateException.<init>, java.lang.Math.abs, com.sun.javafx.geom.Path2D.lineTo, java.lang.Math.cos, java.lang.Math.sin и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.currY, com.sun.javafx.geom.Path2D$CornerPrefix.CORNER_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void arcToRel(float arg0, float arg1, float arg2, boolean arg3, boolean arg4, float arg5, float arg6) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.Path2D.arcTo
        // Доступ к полям: com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.currY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int pointCrossings(float arg0, float arg1) {
        // Байткод инструкций: 207
        // Вызовы методов: com.sun.javafx.geom.Shape.pointCrossingsForLine, com.sun.javafx.geom.Shape.pointCrossingsForQuad, com.sun.javafx.geom.Shape.pointCrossingsForCubic и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int rectCrossings(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 234
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: com.sun.javafx.geom.Shape.rectCrossingsForLine, com.sun.javafx.geom.Shape.rectCrossingsForQuad, com.sun.javafx.geom.Shape.rectCrossingsForCubic и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void append(com.sun.javafx.geom.PathIterator arg0, boolean arg1) {
        // Байткод инструкций: 126
        // Вызовы методов: com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.lineTo, com.sun.javafx.geom.Path2D.quadTo и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 132
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.moveX, com.sun.javafx.geom.Path2D.moveY, com.sun.javafx.geom.Path2D.prevX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getNumCommands() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final byte[] getCommandsNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Path2D.pointTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final float[] getFloatCoordsNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.Path2D$CopyIterator.<init>, com.sun.javafx.geom.Path2D$TxIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void closePath() {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.geom.Path2D.needRoom
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.moveX, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.prevX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void append(com.sun.javafx.geom.Shape arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.geom.Path2D.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void appendSVGPath(java.lang.String arg0) {
        // Байткод инструкций: 313
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.<init>, com.sun.javafx.geom.Path2D$SVGParser.isDone, com.sun.javafx.geom.Path2D$SVGParser.getChar, com.sun.javafx.geom.Path2D$SVGParser.f, com.sun.javafx.geom.Path2D.moveTo и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.allowcomma, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currY, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D$SVGParser.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getWindingRule() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setWindingRule(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "winding rule must be WIND_EVEN..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.Point2D getCurrentPoint() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.currY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final float getCurrentX() {
        // Байткод инструкций: 13
        // Строковые константы: "no current point in empty path"
        // Вызовы методов: com.sun.javafx.geom.IllegalPathStateException.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getCurrentY() {
        // Байткод инструкций: 13
        // Строковые константы: "no current point in empty path"
        // Вызовы методов: com.sun.javafx.geom.IllegalPathStateException.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final void reset() {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.currY, com.sun.javafx.geom.Path2D.currX, com.sun.javafx.geom.Path2D.prevY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.Shape createTransformedShape(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Path2D copy() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 77
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.windingRule, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.windingRule, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(com.sun.javafx.geom.PathIterator arg0, float arg1, float arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.geom.PathIterator.getWindingRule, com.sun.javafx.geom.Shape.pointCrossingsForPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contains(com.sun.javafx.geom.PathIterator arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Path2D.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.geom.Path2D.pointCrossings
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Path2D.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contains(com.sun.javafx.geom.PathIterator arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 60
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Float.isNaN, com.sun.javafx.geom.PathIterator.getWindingRule, com.sun.javafx.geom.Shape.rectCrossingsForPath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 60
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Float.isNaN, com.sun.javafx.geom.Path2D.rectCrossings и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean intersects(com.sun.javafx.geom.PathIterator arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 61
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Float.isNaN, com.sun.javafx.geom.PathIterator.getWindingRule, com.sun.javafx.geom.Shape.rectCrossingsForPath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 61
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Float.isNaN, com.sun.javafx.geom.Path2D.rectCrossings и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Path2D.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTo(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D.numTypes, com.sun.javafx.geom.Path2D.numCoords, com.sun.javafx.geom.Path2D.pointTypes, com.sun.javafx.geom.Path2D.floatCoords, com.sun.javafx.geom.Path2D.windingRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Path2D.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
