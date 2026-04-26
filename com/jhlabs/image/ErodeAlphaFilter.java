package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ErodeAlphaFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ErodeAlphaFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float threshold;
    private float softness;
    protected float radius;
    private float lowerThreshold;
    private float upperThreshold;

    // ========== МЕТОДЫ ==========

    public ErodeAlphaFilter() {
        // Байткод инструкций: 6
        // Числовые константы: 3.0, 0.75
        // Вызовы методов: com.jhlabs.image.ErodeAlphaFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ErodeAlphaFilter(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 5.0
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.softness, com.jhlabs.image.ErodeAlphaFilter.radius, com.jhlabs.image.ErodeAlphaFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setThreshold(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 38
        // Числовые константы: 255.0, 0.5, 255.0, 0.5
        // Вызовы методов: com.jhlabs.image.GaussianFilter.<init>, com.jhlabs.image.GaussianFilter.filter, com.jhlabs.image.PointFilter.filter
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.radius, com.jhlabs.image.ErodeAlphaFilter.threshold, com.jhlabs.image.ErodeAlphaFilter.softness, com.jhlabs.image.ErodeAlphaFilter.lowerThreshold, com.jhlabs.image.ErodeAlphaFilter.upperThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 59
        // Числовые константы: 255.0, 16777215
        // Вызовы методов: com.jhlabs.image.ImageMath.smoothStep и другие...
        // Доступ к полям: com.jhlabs.image.ErodeAlphaFilter.lowerThreshold, com.jhlabs.image.ErodeAlphaFilter.upperThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Alpha/Erode..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
