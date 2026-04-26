package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ExposureFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ExposureFilter extends com.jhlabs.image.TransferFilter {

    // ========== ПОЛЯ ==========
    private float exposure;

    // ========== МЕТОДЫ ==========

    public ExposureFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.TransferFilter.<init>
        // Доступ к полям: com.jhlabs.image.ExposureFilter.exposure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected float transferFunction(float arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Math.exp
        // Доступ к полям: com.jhlabs.image.ExposureFilter.exposure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setExposure(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.ExposureFilter.exposure, com.jhlabs.image.ExposureFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getExposure() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ExposureFilter.exposure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Exposure..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
