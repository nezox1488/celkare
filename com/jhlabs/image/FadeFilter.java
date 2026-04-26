package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/FadeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FadeFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int width;
    private int height;
    private float angle;
    private float fadeStart;
    private float fadeWidth;
    private int sides;
    private boolean invert;
    private float m00;
    private float m01;
    private float m10;
    private float m11;

    // ========== МЕТОДЫ ==========

    public FadeFilter() {
        // Байткод инструкций: 24
        // Числовые константы: 10.0
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.FadeFilter.angle, com.jhlabs.image.FadeFilter.fadeStart, com.jhlabs.image.FadeFilter.fadeWidth, com.jhlabs.image.FadeFilter.m00, com.jhlabs.image.FadeFilter.m01
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.FadeFilter.angle, com.jhlabs.image.FadeFilter.m00, com.jhlabs.image.FadeFilter.m01, com.jhlabs.image.FadeFilter.m10, com.jhlabs.image.FadeFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FadeFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSides(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FadeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSides() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FadeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFadeStart(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FadeFilter.fadeStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFadeStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FadeFilter.fadeStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFadeWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FadeFilter.fadeWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFadeWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FadeFilter.fadeWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setInvert(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FadeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getInvert() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FadeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDimensions(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.jhlabs.image.PointFilter.setDimensions
        // Доступ к полям: com.jhlabs.image.FadeFilter.width, com.jhlabs.image.FadeFilter.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 90
        // Числовые константы: 16.0, 16.0, 255.0, 16777215
        // Вызовы методов: java.lang.Math.sqrt, com.jhlabs.image.ImageMath.mod, com.jhlabs.image.FadeFilter.symmetry, com.jhlabs.image.ImageMath.smoothStep и другие...
        // Доступ к полям: com.jhlabs.image.FadeFilter.m00, com.jhlabs.image.FadeFilter.m01, com.jhlabs.image.FadeFilter.m10, com.jhlabs.image.FadeFilter.m11, com.jhlabs.image.FadeFilter.sides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float symmetry(float arg0, float arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.jhlabs.image.ImageMath.mod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Fade..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
