package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DilateFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DilateFilter extends com.jhlabs.image.BinaryFilter {

    // ========== ПОЛЯ ==========
    private int threshold;

    // ========== МЕТОДЫ ==========

    public DilateFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.BinaryFilter.<init>
        // Доступ к полям: com.jhlabs.image.DilateFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DilateFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DilateFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 148
        // Вызовы методов: com.jhlabs.math.BinaryFunction.isBlack, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.DilateFilter.blackFunction, com.jhlabs.image.DilateFilter.threshold, com.jhlabs.image.DilateFilter.colormap, com.jhlabs.image.DilateFilter.iterations, com.jhlabs.image.DilateFilter.newColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Binary/Dilate..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
