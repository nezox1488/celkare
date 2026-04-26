package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WarpGrid.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WarpGrid {

    // ========== ПОЛЯ ==========
    public float[] xGrid;
    public float[] yGrid;
    public int rows;
    public int cols;
    private static final float m00 = -0.5;
    private static final float m01 = 1.5;
    private static final float m02 = -1.5;
    private static final float m03 = 0.5;
    private static final float m10 = 1.0;
    private static final float m11 = -2.5;
    private static final float m12 = 2.0;
    private static final float m13 = -0.5;
    private static final float m20 = -0.5;
    private static final float m22 = 0.5;
    private static final float m31 = 1.0;

    // ========== МЕТОДЫ ==========

    public WarpGrid(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid, com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addRow(int arg0) {
        // Байткод инструкций: 123
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addCol(int arg0) {
        // Байткод инструкций: 105
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeRow(int arg0) {
        // Байткод инструкций: 94
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeCol(int arg0) {
        // Байткод инструкций: 82
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lerp(float arg0, com.jhlabs.image.WarpGrid arg1, com.jhlabs.image.WarpGrid arg2) {
        // Байткод инструкций: 86
        // Строковые константы: "source and destination are dif...", "source and intermediate are di..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.jhlabs.image.ImageMath.lerp и другие...
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warp(int[] arg0, int arg1, int arg2, com.jhlabs.image.WarpGrid arg3, com.jhlabs.image.WarpGrid arg4, int[] arg5) {
        // Байткод инструкций: 376
        // Строковые константы: "source and destination grids a..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Math.max, com.jhlabs.image.WarpGrid.<init>, com.jhlabs.image.WarpGrid.interpolateSpline, com.jhlabs.image.ImageMath.resample и другие...
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols, com.jhlabs.image.WarpGrid.xGrid, com.jhlabs.image.WarpGrid.yGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolateSpline(float[] arg0, float[] arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6) {
        // Байткод инструкций: 156
        // Числовые константы: -0.5, 1.5, -1.5, 0.5, -2.5 и еще 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void interpolateSpline2(float[] arg0, float[] arg1, int arg2, float[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 78
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
