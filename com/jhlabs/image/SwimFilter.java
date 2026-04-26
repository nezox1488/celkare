package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SwimFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SwimFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float scale;
    private float stretch;
    private float angle;
    private float amount;
    private float turbulence;
    private float time;
    private float m00;
    private float m01;
    private float m10;
    private float m11;

    // ========== МЕТОДЫ ==========

    public SwimFilter() {
        // Байткод инструкций: 33
        // Числовые константы: 32.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // Доступ к полям: com.jhlabs.image.SwimFilter.scale, com.jhlabs.image.SwimFilter.stretch, com.jhlabs.image.SwimFilter.angle, com.jhlabs.image.SwimFilter.amount, com.jhlabs.image.SwimFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SwimFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SwimFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SwimFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.SwimFilter.angle, com.jhlabs.image.SwimFilter.m00, com.jhlabs.image.SwimFilter.m01, com.jhlabs.image.SwimFilter.m10, com.jhlabs.image.SwimFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SwimFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTime(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SwimFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SwimFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.jhlabs.math.Noise.noise3, com.jhlabs.math.Noise.turbulence3 и другие...
        // Доступ к полям: com.jhlabs.image.SwimFilter.m00, com.jhlabs.image.SwimFilter.m01, com.jhlabs.image.SwimFilter.m10, com.jhlabs.image.SwimFilter.m11, com.jhlabs.image.SwimFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Swim..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
