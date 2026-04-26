package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/LevelsFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LevelsFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private int[][] lut;
    private float lowLevel;
    private float highLevel;
    private float lowOutputLevel;
    private float highOutputLevel;

    // ========== МЕТОДЫ ==========

    public LevelsFilter() {
        // Байткод инструкций: 15
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lowLevel, com.jhlabs.image.LevelsFilter.highLevel, com.jhlabs.image.LevelsFilter.lowOutputLevel, com.jhlabs.image.LevelsFilter.highOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLowLevel(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lowLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLowLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lowLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHighLevel(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LevelsFilter.highLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHighLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LevelsFilter.highLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLowOutputLevel(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lowOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLowOutputLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lowOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHighOutputLevel(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LevelsFilter.highOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHighOutputLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LevelsFilter.highOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 129
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: com.jhlabs.image.Histogram.<init>, com.jhlabs.image.Histogram.getNumSamples, com.jhlabs.image.PixelUtils.clamp, com.jhlabs.image.LevelsFilter.filterRGB и другие...
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lut, com.jhlabs.image.LevelsFilter.lowLevel, com.jhlabs.image.LevelsFilter.highLevel, com.jhlabs.image.LevelsFilter.lowOutputLevel, com.jhlabs.image.LevelsFilter.highOutputLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // Числовые константы: -16777216
        // Доступ к полям: com.jhlabs.image.LevelsFilter.lut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Levels..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
