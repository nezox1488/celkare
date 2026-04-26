package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ErodeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ErodeFilter extends com.jhlabs.image.BinaryFilter {

    // ========== ПОЛЯ ==========
    private int threshold;

    // ========== МЕТОДЫ ==========

    public ErodeFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.BinaryFilter.<init>
        // Доступ к полям: com.jhlabs.image.ErodeFilter.threshold, com.jhlabs.image.ErodeFilter.newColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ErodeFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ErodeFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 148
        // Вызовы методов: com.jhlabs.math.BinaryFunction.isBlack, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.ErodeFilter.blackFunction, com.jhlabs.image.ErodeFilter.threshold, com.jhlabs.image.ErodeFilter.colormap, com.jhlabs.image.ErodeFilter.iterations, com.jhlabs.image.ErodeFilter.newColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Binary/Erode..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
