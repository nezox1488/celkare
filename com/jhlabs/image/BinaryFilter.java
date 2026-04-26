package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/BinaryFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class BinaryFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    protected int newColor;
    protected com.jhlabs.math.BinaryFunction blackFunction;
    protected int iterations;
    protected com.jhlabs.image.Colormap colormap;

    // ========== МЕТОДЫ ==========

    public BinaryFilter() {
        // Байткод инструкций: 14
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.math.BlackFunction.<init>
        // Доступ к полям: com.jhlabs.image.BinaryFilter.newColor, com.jhlabs.image.BinaryFilter.blackFunction, com.jhlabs.image.BinaryFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIterations(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BinaryFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIterations() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BinaryFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BinaryFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BinaryFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNewColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BinaryFilter.newColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNewColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BinaryFilter.newColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlackFunction(com.jhlabs.math.BinaryFunction arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BinaryFilter.blackFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.BinaryFunction getBlackFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BinaryFilter.blackFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
