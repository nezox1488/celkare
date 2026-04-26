package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/EqualizeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EqualizeFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private int[][] lut;

    // ========== МЕТОДЫ ==========

    public EqualizeFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 137
        // Числовые константы: 255.0
        // Вызовы методов: com.jhlabs.image.Histogram.<init>, com.jhlabs.image.Histogram.getNumSamples, com.jhlabs.image.Histogram.getFrequency, java.lang.Math.round, com.jhlabs.image.EqualizeFilter.filterRGB и другие...
        // Доступ к полям: com.jhlabs.image.EqualizeFilter.lut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // Числовые константы: -16777216
        // Доступ к полям: com.jhlabs.image.EqualizeFilter.lut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Equalize"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
