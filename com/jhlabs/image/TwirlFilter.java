package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TwirlFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TwirlFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float angle;
    private float centreX;
    private float centreY;
    private float radius;
    private float radius2;
    private float icentreX;
    private float icentreY;

    // ========== МЕТОДЫ ==========

    public TwirlFilter() {
        // Байткод инструкций: 21
        // Числовые константы: 0.5, 0.5, 100.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.TwirlFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.TwirlFilter.angle, com.jhlabs.image.TwirlFilter.centreX, com.jhlabs.image.TwirlFilter.centreY, com.jhlabs.image.TwirlFilter.radius, com.jhlabs.image.TwirlFilter.radius2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TwirlFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TwirlFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreX, com.jhlabs.image.TwirlFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreX, com.jhlabs.image.TwirlFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TwirlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TwirlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.min, com.jhlabs.image.TransformFilter.filter
        // Доступ к полям: com.jhlabs.image.TwirlFilter.centreX, com.jhlabs.image.TwirlFilter.icentreX, com.jhlabs.image.TwirlFilter.centreY, com.jhlabs.image.TwirlFilter.icentreY, com.jhlabs.image.TwirlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.atan2, java.lang.Math.cos, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.TwirlFilter.icentreX, com.jhlabs.image.TwirlFilter.icentreY, com.jhlabs.image.TwirlFilter.radius2, com.jhlabs.image.TwirlFilter.angle, com.jhlabs.image.TwirlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Twirl..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
