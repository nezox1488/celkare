package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/QuantizeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QuantizeFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    protected static final int[] matrix;
    private int sum;
    private boolean dither;
    private int numColors;
    private boolean serpentine;

    // ========== МЕТОДЫ ==========

    public QuantizeFilter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.sum, com.jhlabs.image.QuantizeFilter.numColors, com.jhlabs.image.QuantizeFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumColors(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.numColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumColors() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.numColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDither(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.dither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getDither() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.dither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSerpentine(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getSerpentine() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void quantize(int[] arg0, int[] arg1, int arg2, int arg3, int arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 303
        // Вызовы методов: com.jhlabs.image.OctTreeQuantizer.<init>, com.jhlabs.image.Quantizer.setup, com.jhlabs.image.Quantizer.addPixels, com.jhlabs.image.Quantizer.buildColorTable, com.jhlabs.image.Quantizer.getIndexForColor и другие...
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.matrix, com.jhlabs.image.QuantizeFilter.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.jhlabs.image.QuantizeFilter.quantize
        // Доступ к полям: com.jhlabs.image.QuantizeFilter.numColors, com.jhlabs.image.QuantizeFilter.dither, com.jhlabs.image.QuantizeFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Quantize..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
