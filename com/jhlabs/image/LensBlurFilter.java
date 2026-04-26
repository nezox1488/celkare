package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/LensBlurFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LensBlurFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float radius;
    private float bloom;
    private float bloomThreshold;
    private float angle;
    private int sides;

    // ========== МЕТОДЫ ==========

    public LensBlurFilter() {
        // Байткод инструкций: 18
        // Числовые константы: 10.0, 255.0
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.radius, com.jhlabs.image.LensBlurFilter.bloom, com.jhlabs.image.LensBlurFilter.bloomThreshold, com.jhlabs.image.LensBlurFilter.angle, com.jhlabs.image.LensBlurFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSides(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSides() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBloom(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.bloom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBloom() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.bloom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBloomThreshold(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.bloomThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBloomThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.bloomThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 923
        // Числовые константы: 3.141592653589793, 2.0
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.ceil, java.lang.Math.min, java.awt.image.BufferedImage.<init> и другие...
        // Доступ к полям: com.jhlabs.image.LensBlurFilter.radius, com.jhlabs.image.LensBlurFilter.sides, com.jhlabs.image.LensBlurFilter.angle, com.jhlabs.image.LensBlurFilter.bloomThreshold, com.jhlabs.image.LensBlurFilter.bloom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Lens Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
