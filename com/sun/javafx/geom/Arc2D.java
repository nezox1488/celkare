package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Arc2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Arc2D extends com.sun.javafx.geom.RectangularShape {

    // ========== ПОЛЯ ==========
    public static final int OPEN = 0;
    public static final int CHORD = 1;
    public static final int PIE = 2;
    private int type;
    public float x;
    public float y;
    public float width;
    public float height;
    public float start;
    public float extent;

    // ========== МЕТОДЫ ==========

    public Arc2D() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.Arc2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Arc2D(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.<init>, com.sun.javafx.geom.Arc2D.setArcType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Arc2D(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.Arc2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Arc2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Arc2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 17
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setArc(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setArcType
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getArcType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Arc2D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.Point2D getStartPoint() {
        // Байткод инструкций: 44
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.sin, com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Arc2D.start, com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D getEndPoint() {
        // Байткод инструкций: 47
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.sin, com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Arc2D.start, com.sun.javafx.geom.Arc2D.extent, com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setArc(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Dimension2D arg1, float arg2, float arg3, int arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setArc
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.Dimension2D.width, com.sun.javafx.geom.Dimension2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArc(com.sun.javafx.geom.Arc2D arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setArc
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArcByCenter(float arg0, float arg1, float arg2, float arg3, float arg4, int arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setArc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArcByTangent(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1, com.sun.javafx.geom.Point2D arg2, float arg3) {
        // Байткод инструкций: 150
        // Числовые константы: 3.141592653589793, 6.283185307179586, -3.141592653589793, 6.283185307179586, 2.0 и еще 6
        // Вызовы методов: java.lang.Math.atan2, java.lang.Math.abs, java.lang.Math.sin, java.lang.Math.cos, java.lang.Math.toDegrees и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Arc2D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngleStart(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.Arc2D.getCenterX, com.sun.javafx.geom.Arc2D.getCenterY, java.lang.Math.atan2, java.lang.Math.toDegrees
        // Доступ к полям: com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngles(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 68
        // Числовые константы: 6.283185307179586
        // Вызовы методов: com.sun.javafx.geom.Arc2D.getCenterX, com.sun.javafx.geom.Arc2D.getCenterY, java.lang.Math.atan2, java.lang.Math.toDegrees и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start, com.sun.javafx.geom.Arc2D.extent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngles(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setAngles
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArcType(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.geom.Arc2D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrame(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Arc2D.setArc
        // Доступ к полям: com.sun.javafx.geom.Arc2D.start, com.sun.javafx.geom.Arc2D.extent, com.sun.javafx.geom.Arc2D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 181
        // Числовые константы: -1.0, 90.0, 0.5, 0.5, 0.5 и еще 5
        // Вызовы методов: com.sun.javafx.geom.Arc2D.isEmpty, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.Arc2D.getArcType, com.sun.javafx.geom.Arc2D.containsAngle, java.lang.Math.toRadians и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float normalizeDegrees(double arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 180.0, 540.0, 360.0, 360.0, -180.0 и еще 7
        // Вызовы методов: java.lang.Math.IEEEremainder и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsAngle(float arg0) {
        // Байткод инструкций: 70
        // Числовые константы: 360.0, 360.0
        // Вызовы методов: com.sun.javafx.geom.Arc2D.normalizeDegrees и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.extent, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 176
        // Числовые константы: 0.5, 0.5, 0.25, 360.0, 180.0 и еще 3
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.atan2, java.lang.Math.toDegrees, com.sun.javafx.geom.Arc2D.containsAngle, java.lang.Math.toRadians и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.extent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 350
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.5 и еще 7
        // Вызовы методов: com.sun.javafx.geom.Arc2D.getCenterX, com.sun.javafx.geom.Arc2D.getCenterY, java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.sin и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.extent, com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 154
        // Числовые константы: 180.0
        // Вызовы методов: com.sun.javafx.geom.Arc2D.contains, java.lang.Math.abs, com.sun.javafx.geom.Arc2D.getWidth, com.sun.javafx.geom.Arc2D.getHeight, java.lang.Math.toRadians и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.type, com.sun.javafx.geom.Arc2D.extent, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.ArcIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Arc2D copy() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.Arc2D.<init>
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Float.floatToIntBits, com.sun.javafx.geom.Arc2D.getArcType и другие...
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 62
        // Доступ к полям: com.sun.javafx.geom.Arc2D.x, com.sun.javafx.geom.Arc2D.y, com.sun.javafx.geom.Arc2D.width, com.sun.javafx.geom.Arc2D.height, com.sun.javafx.geom.Arc2D.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Arc2D.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
