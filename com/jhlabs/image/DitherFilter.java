package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DitherFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DitherFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    protected static final int[] ditherMagic2x2Matrix;
    protected static final int[] ditherMagic4x4Matrix;
    public static final int[] ditherOrdered4x4Matrix;
    public static final int[] ditherLines4x4Matrix;
    public static final int[] dither90Halftone6x6Matrix;
    public static final int[] ditherOrdered6x6Matrix;
    public static final int[] ditherOrdered8x8Matrix;
    public static final int[] ditherCluster3Matrix;
    public static final int[] ditherCluster4Matrix;
    public static final int[] ditherCluster8Matrix;
    private int[] matrix;
    private int rows;
    private int cols;
    private int levels;
    private int[] mod;
    private int[] div;
    private int[] map;
    private boolean colorDither;
    private boolean initialized;

    // ========== МЕТОДЫ ==========

    public DitherFilter() {
        // Байткод инструкций: 21
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.DitherFilter.initialized, com.jhlabs.image.DitherFilter.rows, com.jhlabs.image.DitherFilter.cols, com.jhlabs.image.DitherFilter.ditherMagic4x4Matrix, com.jhlabs.image.DitherFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMatrix(int[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DitherFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getMatrix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DitherFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevels(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DitherFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLevels() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DitherFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setColorDither(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DitherFilter.colorDither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getColorDither() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DitherFilter.colorDither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void initialize() {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // Доступ к полям: com.jhlabs.image.DitherFilter.matrix, com.jhlabs.image.DitherFilter.cols, com.jhlabs.image.DitherFilter.rows, com.jhlabs.image.DitherFilter.levels, com.jhlabs.image.DitherFilter.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 171
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.DitherFilter.initialize и другие...
        // Доступ к полям: com.jhlabs.image.DitherFilter.initialized, com.jhlabs.image.DitherFilter.cols, com.jhlabs.image.DitherFilter.rows, com.jhlabs.image.DitherFilter.matrix, com.jhlabs.image.DitherFilter.colorDither
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Dither..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
