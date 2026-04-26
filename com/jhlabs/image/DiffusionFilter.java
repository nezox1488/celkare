package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DiffusionFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DiffusionFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private static final int[] diffusionMatrix;
    private int[] matrix;
    private int sum;
    private boolean serpentine;
    private boolean colorDither;
    private int levels;

    // ========== МЕТОДЫ ==========

    public DiffusionFilter() {
        // Байткод инструкций: 18
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.DiffusionFilter.setMatrix
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.sum, com.jhlabs.image.DiffusionFilter.serpentine, com.jhlabs.image.DiffusionFilter.colorDither, com.jhlabs.image.DiffusionFilter.levels, com.jhlabs.image.DiffusionFilter.diffusionMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSerpentine(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getSerpentine() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.serpentine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setColorDither(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.colorDither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getColorDither() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.colorDither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMatrix(int[] arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.matrix, com.jhlabs.image.DiffusionFilter.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getMatrix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevels(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLevels() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 347
        // Числовые константы: -16777216, -16777216
        // Вызовы методов: com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.DiffusionFilter.levels, com.jhlabs.image.DiffusionFilter.serpentine, com.jhlabs.image.DiffusionFilter.colorDither, com.jhlabs.image.DiffusionFilter.matrix, com.jhlabs.image.DiffusionFilter.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Diffusion Dither..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
