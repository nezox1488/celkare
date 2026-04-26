package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/KaleidoscopeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class KaleidoscopeFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float angle;
    private float angle2;
    private float centreX;
    private float centreY;
    private int sides;
    private float radius;
    private float icentreX;
    private float icentreY;

    // ========== МЕТОДЫ ==========

    public KaleidoscopeFilter() {
        // Байткод инструкций: 24
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.KaleidoscopeFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.angle, com.jhlabs.image.KaleidoscopeFilter.angle2, com.jhlabs.image.KaleidoscopeFilter.centreX, com.jhlabs.image.KaleidoscopeFilter.centreY, com.jhlabs.image.KaleidoscopeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSides(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSides() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle2(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.angle2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle2() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.angle2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreX, com.jhlabs.image.KaleidoscopeFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreX, com.jhlabs.image.KaleidoscopeFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.TransformFilter.filter
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.centreX, com.jhlabs.image.KaleidoscopeFilter.icentreX, com.jhlabs.image.KaleidoscopeFilter.centreY, com.jhlabs.image.KaleidoscopeFilter.icentreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 103
        // Числовые константы: 3.141592653589793, 0.5
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.atan2, com.jhlabs.image.ImageMath.triangle, java.lang.Math.cos, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.KaleidoscopeFilter.icentreX, com.jhlabs.image.KaleidoscopeFilter.icentreY, com.jhlabs.image.KaleidoscopeFilter.angle, com.jhlabs.image.KaleidoscopeFilter.angle2, com.jhlabs.image.KaleidoscopeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Kaleidoscope..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
