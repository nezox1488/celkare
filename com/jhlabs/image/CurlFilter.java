package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CurlFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CurlFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float angle;
    private float transition;
    private float width;
    private float height;
    private float radius;

    // ========== МЕТОДЫ ==========

    public CurlFilter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.CurlFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.CurlFilter.angle, com.jhlabs.image.CurlFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransition(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CurlFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTransition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CurlFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CurlFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CurlFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CurlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CurlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 360
        // Числовые константы: -16777216
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.Rectangle.<init>, com.jhlabs.image.CurlFilter.transformSpace и другие...
        // Доступ к полям: com.jhlabs.image.CurlFilter.width, com.jhlabs.image.CurlFilter.height, com.jhlabs.image.CurlFilter.originalSpace, com.jhlabs.image.CurlFilter.transformedSpace, java.awt.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final int getPixel(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.clamp и другие...
        // Доступ к полям: com.jhlabs.image.CurlFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 262
        // Числовые константы: 1.9, -1.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, java.lang.Math.sqrt, java.lang.Math.exp и другие...
        // Доступ к полям: com.jhlabs.image.CurlFilter.transition, com.jhlabs.image.CurlFilter.angle, com.jhlabs.image.CurlFilter.width, com.jhlabs.image.CurlFilter.height, com.jhlabs.image.CurlFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Curl..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
