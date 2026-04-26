package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/Histogram.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Histogram {

    // ========== ПОЛЯ ==========
    public static final int RED = 0;
    public static final int GREEN = 1;
    public static final int BLUE = 2;
    public static final int GRAY = 3;
    protected int[][] histogram;
    protected int numSamples;
    protected int[] minValue;
    protected int[] maxValue;
    protected int[] minFrequency;
    protected int[] maxFrequency;
    protected float[] mean;
    protected boolean isGray;

    // ========== МЕТОДЫ ==========

    public Histogram() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.jhlabs.image.Histogram.histogram, com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.minValue, com.jhlabs.image.Histogram.maxValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Histogram(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 322
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Object.<init>, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.jhlabs.image.Histogram.histogram, com.jhlabs.image.Histogram.minValue, com.jhlabs.image.Histogram.maxValue, com.jhlabs.image.Histogram.minFrequency, com.jhlabs.image.Histogram.maxFrequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isGray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.Histogram.isGray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getNumSamples() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFrequency(int arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.histogram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFrequency(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.histogram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinFrequency() {
        // Байткод инструкций: 14
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.minFrequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinFrequency(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.minFrequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxFrequency() {
        // Байткод инструкций: 14
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.maxFrequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxFrequency(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.maxFrequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinValue() {
        // Байткод инструкций: 14
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.minValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.Histogram.minValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxValue() {
        // Байткод инструкций: 14
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.maxValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.Histogram.maxValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getMeanValue() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.isGray, com.jhlabs.image.Histogram.mean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMeanValue(int arg0) {
        // Байткод инструкций: 16
        // Числовые константы: -1.0
        // Доступ к полям: com.jhlabs.image.Histogram.numSamples, com.jhlabs.image.Histogram.mean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
