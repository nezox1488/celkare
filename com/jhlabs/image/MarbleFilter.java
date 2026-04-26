package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/MarbleFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MarbleFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float[] sinTable;
    private float[] cosTable;
    private float xScale;
    private float yScale;
    private float amount;
    private float turbulence;

    // ========== МЕТОДЫ ==========

    public MarbleFilter() {
        // Байткод инструкций: 18
        // Числовые константы: 4.0, 4.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.MarbleFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.MarbleFilter.xScale, com.jhlabs.image.MarbleFilter.yScale, com.jhlabs.image.MarbleFilter.amount, com.jhlabs.image.MarbleFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleFilter.xScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleFilter.xScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleFilter.yScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleFilter.yScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void initialize() {
        // Байткод инструкций: 53
        // Числовые константы: 6.2831855, 256.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.jhlabs.image.MarbleFilter.sinTable, com.jhlabs.image.MarbleFilter.cosTable, com.jhlabs.image.MarbleFilter.turbulence, com.jhlabs.image.MarbleFilter.yScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int displacementMap(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 127.0
        // Вызовы методов: com.jhlabs.math.Noise.noise2, com.jhlabs.image.PixelUtils.clamp
        // Доступ к полям: com.jhlabs.image.MarbleFilter.xScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.jhlabs.image.MarbleFilter.displacementMap
        // Доступ к полям: com.jhlabs.image.MarbleFilter.sinTable, com.jhlabs.image.MarbleFilter.cosTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.jhlabs.image.MarbleFilter.initialize, com.jhlabs.image.TransformFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Marble..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
