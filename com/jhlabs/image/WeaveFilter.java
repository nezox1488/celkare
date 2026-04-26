package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WeaveFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WeaveFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float xWidth;
    private float yWidth;
    private float xGap;
    private float yGap;
    private int rows;
    private int cols;
    private int rgbX;
    private int rgbY;
    private boolean useImageColors;
    private boolean roundThreads;
    private boolean shadeCrossings;
    public int[][] matrix;

    // ========== МЕТОДЫ ==========

    public WeaveFilter() {
        // Байткод инструкций: 92
        // Числовые константы: 16.0, 16.0, 6.0, 6.0, -8355585
        // Вызовы методов: com.jhlabs.image.PointFilter.<init> и другие...
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xWidth, com.jhlabs.image.WeaveFilter.yWidth, com.jhlabs.image.WeaveFilter.xGap, com.jhlabs.image.WeaveFilter.yGap, com.jhlabs.image.WeaveFilter.rows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXGap(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xGap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.yWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.yWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getXGap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xGap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYGap(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.yGap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYGap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.yGap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCrossings(int[][] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[][] getCrossings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseImageColors(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.useImageColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseImageColors() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.useImageColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRoundThreads(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.roundThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getRoundThreads() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.roundThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setShadeCrossings(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WeaveFilter.shadeCrossings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getShadeCrossings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WeaveFilter.shadeCrossings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 343
        // Числовые константы: -16777216, 0.5, -16777216, 0.5, -16777216 и еще 6
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, java.lang.Math.abs, com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.WeaveFilter.xWidth, com.jhlabs.image.WeaveFilter.xGap, com.jhlabs.image.WeaveFilter.yWidth, com.jhlabs.image.WeaveFilter.yGap, com.jhlabs.image.WeaveFilter.roundThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Weave..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
