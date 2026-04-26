package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TextureFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TextureFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float scale;
    private float stretch;
    private float angle;
    public float amount;
    public float turbulence;
    public float gain;
    public float bias;
    public int operation;
    private float m00;
    private float m01;
    private float m10;
    private float m11;
    private com.jhlabs.image.Colormap colormap;
    private com.jhlabs.math.Function2D function;

    // ========== МЕТОДЫ ==========

    public TextureFilter() {
        // Байткод инструкций: 46
        // Числовые константы: 32.0, 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.Gradient.<init>, com.jhlabs.math.Noise.<init>
        // Доступ к полям: com.jhlabs.image.TextureFilter.scale, com.jhlabs.image.TextureFilter.stretch, com.jhlabs.image.TextureFilter.angle, com.jhlabs.image.TextureFilter.amount, com.jhlabs.image.TextureFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFunction(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOperation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOperation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.TextureFilter.angle, com.jhlabs.image.TextureFilter.m00, com.jhlabs.image.TextureFilter.m01, com.jhlabs.image.TextureFilter.m10, com.jhlabs.image.TextureFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TextureFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TextureFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 127
        // Числовые константы: 0.5, 0.5, -16777216, 255.0
        // Вызовы методов: com.jhlabs.math.Noise.noise2, com.jhlabs.math.Noise.turbulence2, com.jhlabs.image.ImageMath.gain, com.jhlabs.image.ImageMath.bias, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.TextureFilter.m00, com.jhlabs.image.TextureFilter.m01, com.jhlabs.image.TextureFilter.m10, com.jhlabs.image.TextureFilter.m11, com.jhlabs.image.TextureFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Noise..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
