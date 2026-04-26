package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GainFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GainFilter extends com.jhlabs.image.TransferFilter {

    // ========== ПОЛЯ ==========
    private float gain;
    private float bias;

    // ========== МЕТОДЫ ==========

    public GainFilter() {
        // Байткод инструкций: 9
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.TransferFilter.<init>
        // Доступ к полям: com.jhlabs.image.GainFilter.gain, com.jhlabs.image.GainFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected float transferFunction(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.ImageMath.gain, com.jhlabs.image.ImageMath.bias
        // Доступ к полям: com.jhlabs.image.GainFilter.gain, com.jhlabs.image.GainFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGain(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.GainFilter.gain, com.jhlabs.image.GainFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGain() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GainFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBias(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.GainFilter.bias, com.jhlabs.image.GainFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBias() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GainFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Gain..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
