package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/StampFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StampFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float threshold;
    private float softness;
    private float radius;
    private float lowerThreshold3;
    private float upperThreshold3;
    private int white;
    private int black;

    // ========== МЕТОДЫ ==========

    public StampFilter() {
        // Байткод инструкций: 4
        // Числовые константы: 0.5
        // Вызовы методов: com.jhlabs.image.StampFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StampFilter(float arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 5.0, -16777216
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.StampFilter.setThreshold
        // Доступ к полям: com.jhlabs.image.StampFilter.softness, com.jhlabs.image.StampFilter.radius, com.jhlabs.image.StampFilter.white, com.jhlabs.image.StampFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.StampFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.StampFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setThreshold(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.StampFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.StampFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.StampFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.StampFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWhite(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.StampFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWhite() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.StampFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlack(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.StampFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBlack() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.StampFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 38
        // Числовые константы: 765.0, 0.5, 765.0, 0.5
        // Вызовы методов: com.jhlabs.image.GaussianFilter.<init>, com.jhlabs.image.GaussianFilter.filter, com.jhlabs.image.PointFilter.filter
        // Доступ к полям: com.jhlabs.image.StampFilter.radius, com.jhlabs.image.StampFilter.threshold, com.jhlabs.image.StampFilter.softness, com.jhlabs.image.StampFilter.lowerThreshold3, com.jhlabs.image.StampFilter.upperThreshold3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 41
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.ImageMath.mixColors
        // Доступ к полям: com.jhlabs.image.StampFilter.lowerThreshold3, com.jhlabs.image.StampFilter.upperThreshold3, com.jhlabs.image.StampFilter.black, com.jhlabs.image.StampFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Stamp..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
