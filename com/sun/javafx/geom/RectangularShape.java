package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/RectangularShape.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class RectangularShape extends com.sun.javafx.geom.Shape {

    // ========== МЕТОДЫ ==========

    protected RectangularShape() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract float getX();

    public abstract float getY();

    public abstract float getWidth();

    public abstract float getHeight();

    public float getMinX() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMinY() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMaxX() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getX, com.sun.javafx.geom.RectangularShape.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMaxY() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getY, com.sun.javafx.geom.RectangularShape.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getCenterX() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getX, com.sun.javafx.geom.RectangularShape.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getCenterY() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getY, com.sun.javafx.geom.RectangularShape.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract boolean isEmpty();

    public abstract void setFrame(float arg0, float arg1, float arg2, float arg3);

    public void setFrame(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Dimension2D arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.setFrame
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.Dimension2D.width, com.sun.javafx.geom.Dimension2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrameFromDiagonal(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.setFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrameFromDiagonal(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.setFrameFromDiagonal
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrameFromCenter(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Math.abs, com.sun.javafx.geom.RectangularShape.setFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrameFromCenter(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.setFrameFromCenter
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getWidth, com.sun.javafx.geom.RectangularShape.getHeight, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.RectangularShape.getX, com.sun.javafx.geom.RectangularShape.getY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, com.sun.javafx.geom.RectangularShape.getX, com.sun.javafx.geom.RectangularShape.getY, com.sun.javafx.geom.RectangularShape.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
