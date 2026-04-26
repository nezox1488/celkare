package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/RippleFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RippleFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    public static final int SINE = 0;
    public static final int SAWTOOTH = 1;
    public static final int TRIANGLE = 2;
    public static final int NOISE = 3;
    private float xAmplitude;
    private float yAmplitude;
    private float xWavelength;
    private float yWavelength;
    private int waveType;

    // ========== МЕТОДЫ ==========

    public RippleFilter() {
        // Байткод инструкций: 15
        // Числовые константы: 5.0, 16.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // Доступ к полям: com.jhlabs.image.RippleFilter.xAmplitude, com.jhlabs.image.RippleFilter.yAmplitude, com.jhlabs.image.RippleFilter.yWavelength, com.jhlabs.image.RippleFilter.xWavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXAmplitude(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.RippleFilter.xAmplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXAmplitude() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RippleFilter.xAmplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setXWavelength(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.RippleFilter.xWavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXWavelength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RippleFilter.xWavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYAmplitude(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.RippleFilter.yAmplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYAmplitude() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RippleFilter.yAmplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYWavelength(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.RippleFilter.yWavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYWavelength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RippleFilter.yWavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWaveType(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.RippleFilter.waveType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWaveType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RippleFilter.waveType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: com.jhlabs.image.RippleFilter.edgeAction, java.awt.Rectangle.x, com.jhlabs.image.RippleFilter.xAmplitude, java.awt.Rectangle.width, java.awt.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Math.sin, com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.triangle, com.jhlabs.math.Noise.noise1 и другие...
        // Доступ к полям: com.jhlabs.image.RippleFilter.xWavelength, com.jhlabs.image.RippleFilter.yWavelength, com.jhlabs.image.RippleFilter.waveType, com.jhlabs.image.RippleFilter.xAmplitude, com.jhlabs.image.RippleFilter.yAmplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Ripple..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
