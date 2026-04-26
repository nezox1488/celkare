package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WoodFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WoodFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private float scale;
    private float stretch;
    private float angle;
    private float rings;
    private float turbulence;
    private float fibres;
    private float gain;
    private float m00;
    private float m01;
    private float m10;
    private float m11;
    private com.jhlabs.image.Colormap colormap;

    // ========== МЕТОДЫ ==========

    public WoodFilter() {
        // Байткод инструкций: 43
        // Числовые константы: 200.0, 10.0, 1.5707964, 0.5, 0.5 и еще 3
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.LinearColormap.<init>
        // Доступ к полям: com.jhlabs.image.WoodFilter.scale, com.jhlabs.image.WoodFilter.stretch, com.jhlabs.image.WoodFilter.angle, com.jhlabs.image.WoodFilter.rings, com.jhlabs.image.WoodFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRings(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.rings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.rings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.WoodFilter.angle, com.jhlabs.image.WoodFilter.m00, com.jhlabs.image.WoodFilter.m01, com.jhlabs.image.WoodFilter.m10, com.jhlabs.image.WoodFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFibres(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.fibres
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFibres() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.fibres
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGain(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGain() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WoodFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WoodFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 140
        // Числовые константы: 0.1, 0.05, 20.0, 0.5, 0.5 и еще 4
        // Вызовы методов: com.jhlabs.math.Noise.noise2, com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.WoodFilter.m00, com.jhlabs.image.WoodFilter.m01, com.jhlabs.image.WoodFilter.m10, com.jhlabs.image.WoodFilter.m11, com.jhlabs.image.WoodFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Wood..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
