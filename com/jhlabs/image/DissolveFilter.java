package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DissolveFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DissolveFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float density;
    private float softness;
    private float minDensity;
    private float maxDensity;
    private java.util.Random randomNumbers;

    // ========== МЕТОДЫ ==========

    public DissolveFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.DissolveFilter.density, com.jhlabs.image.DissolveFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDensity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DissolveFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDensity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DissolveFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DissolveFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DissolveFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Random.<init>, com.jhlabs.image.PointFilter.filter
        // Доступ к полям: com.jhlabs.image.DissolveFilter.density, com.jhlabs.image.DissolveFilter.softness, com.jhlabs.image.DissolveFilter.minDensity, com.jhlabs.image.DissolveFilter.maxDensity, com.jhlabs.image.DissolveFilter.randomNumbers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Числовые константы: 16777215
        // Вызовы методов: java.util.Random.nextFloat, com.jhlabs.image.ImageMath.smoothStep
        // Доступ к полям: com.jhlabs.image.DissolveFilter.randomNumbers, com.jhlabs.image.DissolveFilter.minDensity, com.jhlabs.image.DissolveFilter.maxDensity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Dissolve..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
