package com.jhlabs.math;

// Декомпилировано с демаппингом из: com/jhlabs/math/FFT.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FFT {

    // ========== ПОЛЯ ==========
    protected float[] field112;
    protected float[] field113;
    protected float[] field114;

    // ========== МЕТОДЫ ==========

    public FFT(int arg0) {
        // Байткод инструкций: 66
        // Числовые константы: -6.283185307179586, 0.5, -2.0
        // Вызовы методов: java.lang.Object.<init>, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.math.FFT.w1, com.jhlabs.math.FFT.w2, com.jhlabs.math.FFT.w3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scramble(int arg0, float[] arg1, float[] arg2) {
        // Байткод инструкций: 70
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void butterflies(int arg0, int arg1, int arg2, float[] arg3, float[] arg4) {
        // Байткод инструкций: 176
        // Доступ к полям: com.jhlabs.math.FFT.w1, com.jhlabs.math.FFT.w2, com.jhlabs.math.FFT.w3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform1D(float[] arg0, float[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: com.jhlabs.math.FFT.scramble, com.jhlabs.math.FFT.butterflies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform2D(float[] arg0, float[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 133
        // Вызовы методов: com.jhlabs.math.FFT.log2, java.lang.Math.max, java.lang.System.arraycopy, com.jhlabs.math.FFT.transform1D и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int log2(int arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
