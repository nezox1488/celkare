package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/HSBAdjustFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HSBAdjustFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    public float hFactor;
    public float sFactor;
    public float bFactor;
    private float[] hsb;

    // ========== МЕТОДЫ ==========

    public HSBAdjustFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.HSBAdjustFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HSBAdjustFilter(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.hsb, com.jhlabs.image.HSBAdjustFilter.hFactor, com.jhlabs.image.HSBAdjustFilter.sFactor, com.jhlabs.image.HSBAdjustFilter.bFactor, com.jhlabs.image.HSBAdjustFilter.canFilterIndexColorModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHFactor(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.hFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.hFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSFactor(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.sFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.sFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBFactor(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 150
        // Числовые константы: -16777216, 6.283185307179586, 16777215
        // Вызовы методов: java.awt.Color.RGBtoHSB, java.awt.Color.HSBtoRGB и другие...
        // Доступ к полям: com.jhlabs.image.HSBAdjustFilter.hsb, com.jhlabs.image.HSBAdjustFilter.hFactor, com.jhlabs.image.HSBAdjustFilter.sFactor, com.jhlabs.image.HSBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Adjust HSB..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
