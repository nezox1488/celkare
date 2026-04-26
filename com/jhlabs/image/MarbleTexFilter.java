package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/MarbleTexFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MarbleTexFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float scale;
    private float stretch;
    private float angle;
    private float turbulence;
    private float turbulenceFactor;
    private com.jhlabs.image.Colormap colormap;
    private float m00;
    private float m01;
    private float m10;
    private float m11;

    // ========== МЕТОДЫ ==========

    public MarbleTexFilter() {
        // Байткод инструкций: 30
        // Числовые константы: 32.0, 0.5
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.scale, com.jhlabs.image.MarbleTexFilter.stretch, com.jhlabs.image.MarbleTexFilter.angle, com.jhlabs.image.MarbleTexFilter.turbulence, com.jhlabs.image.MarbleTexFilter.turbulenceFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.angle, com.jhlabs.image.MarbleTexFilter.m00, com.jhlabs.image.MarbleTexFilter.m01, com.jhlabs.image.MarbleTexFilter.m10, com.jhlabs.image.MarbleTexFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulenceFactor(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.turbulenceFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulenceFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.turbulenceFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 267
        // Числовые константы: -16777216, 3.0, 3.141592653589793, 40.0, 0.2 и еще 21
        // Вызовы методов: com.jhlabs.math.Noise.turbulence2, java.lang.Math.sin, com.jhlabs.image.Colormap.getColor, java.lang.Math.abs, java.lang.Math.pow и другие...
        // Доступ к полям: com.jhlabs.image.MarbleTexFilter.m00, com.jhlabs.image.MarbleTexFilter.m01, com.jhlabs.image.MarbleTexFilter.m10, com.jhlabs.image.MarbleTexFilter.m11, com.jhlabs.image.MarbleTexFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Marble Texture..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
