package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/RGBAdjustFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RGBAdjustFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    public float rFactor;
    public float gFactor;
    public float bFactor;

    // ========== МЕТОДЫ ==========

    public RGBAdjustFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.RGBAdjustFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RGBAdjustFilter(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.rFactor, com.jhlabs.image.RGBAdjustFilter.gFactor, com.jhlabs.image.RGBAdjustFilter.bFactor, com.jhlabs.image.RGBAdjustFilter.canFilterIndexColorModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRFactor(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.rFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRFactor() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.rFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGFactor(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.gFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGFactor() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.gFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBFactor(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBFactor() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int[] getLUT() {
        // Байткод инструкций: 34
        // Вызовы методов: com.jhlabs.image.RGBAdjustFilter.filterRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 56
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.RGBAdjustFilter.rFactor, com.jhlabs.image.RGBAdjustFilter.gFactor, com.jhlabs.image.RGBAdjustFilter.bFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Adjust RGB..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
