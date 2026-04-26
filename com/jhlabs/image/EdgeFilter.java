package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/EdgeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EdgeFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public static final float R2;
    public static final float[] ROBERTS_V;
    public static final float[] ROBERTS_H;
    public static final float[] PREWITT_V;
    public static final float[] PREWITT_H;
    public static final float[] SOBEL_V;
    public static float[] SOBEL_H;
    public static final float[] FREI_CHEN_V;
    public static float[] FREI_CHEN_H;
    protected float[] vEdgeMatrix;
    protected float[] hEdgeMatrix;

    // ========== МЕТОДЫ ==========

    public EdgeFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.EdgeFilter.SOBEL_V, com.jhlabs.image.EdgeFilter.vEdgeMatrix, com.jhlabs.image.EdgeFilter.SOBEL_H, com.jhlabs.image.EdgeFilter.hEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVEdgeMatrix(float[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.EdgeFilter.vEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] getVEdgeMatrix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.EdgeFilter.vEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHEdgeMatrix(float[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.EdgeFilter.hEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] getHEdgeMatrix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.EdgeFilter.hEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 261
        // Числовые константы: -16777216, 16711680, 65280, 1.8, 1.8 и еще 1
        // Вызовы методов: java.lang.Math.sqrt, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.EdgeFilter.hEdgeMatrix, com.jhlabs.image.EdgeFilter.vEdgeMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Edges/Detect Edges"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
