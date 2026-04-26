package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GammaFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GammaFilter extends com.jhlabs.image.TransferFilter {

    // ========== ПОЛЯ ==========
    private float rGamma;
    private float gGamma;
    private float bGamma;

    // ========== МЕТОДЫ ==========

    public GammaFilter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.image.GammaFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GammaFilter(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.GammaFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GammaFilter(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.jhlabs.image.TransferFilter.<init>, com.jhlabs.image.GammaFilter.setGamma
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGamma(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 13
        // Доступ к полям: com.jhlabs.image.GammaFilter.rGamma, com.jhlabs.image.GammaFilter.gGamma, com.jhlabs.image.GammaFilter.bGamma, com.jhlabs.image.GammaFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGamma(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.GammaFilter.setGamma
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGamma() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GammaFilter.rGamma
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void initialize() {
        // Байткод инструкций: 57
        // Вызовы методов: com.jhlabs.image.GammaFilter.makeTable и другие...
        // Доступ к полям: com.jhlabs.image.GammaFilter.rGamma, com.jhlabs.image.GammaFilter.rTable, com.jhlabs.image.GammaFilter.gGamma, com.jhlabs.image.GammaFilter.gTable, com.jhlabs.image.GammaFilter.bGamma
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] makeTable(float arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 255.0, 255.0, 0.5
        // Вызовы методов: java.lang.Math.pow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Gamma..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
