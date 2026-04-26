package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/FlareFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FlareFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int rays;
    private float radius;
    private float baseAmount;
    private float ringAmount;
    private float rayAmount;
    private int color;
    private int width;
    private int height;
    private float centreX;
    private float centreY;
    private float ringWidth;
    private float linear;
    private float gauss;
    private float mix;
    private float falloff;
    private float sigma;
    private float icentreX;
    private float icentreY;

    // ========== МЕТОДЫ ==========

    public FlareFilter() {
        // Байткод инструкций: 42
        // Числовые константы: 0.2, 0.1, 0.5, 0.5, 1.6 и еще 5
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.FlareFilter.setRadius
        // Доступ к полям: com.jhlabs.image.FlareFilter.rays, com.jhlabs.image.FlareFilter.baseAmount, com.jhlabs.image.FlareFilter.ringAmount, com.jhlabs.image.FlareFilter.rayAmount, com.jhlabs.image.FlareFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlareFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRingWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlareFilter.ringWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRingWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.ringWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBaseAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlareFilter.baseAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBaseAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.baseAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRingAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlareFilter.ringAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRingAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.ringAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRayAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlareFilter.rayAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRayAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.rayAmount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.FlareFilter.centreX, com.jhlabs.image.FlareFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.FlareFilter.centreX, com.jhlabs.image.FlareFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 3.0
        // Доступ к полям: com.jhlabs.image.FlareFilter.radius, com.jhlabs.image.FlareFilter.sigma
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlareFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDimensions(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.jhlabs.image.PointFilter.setDimensions
        // Доступ к полям: com.jhlabs.image.FlareFilter.width, com.jhlabs.image.FlareFilter.height, com.jhlabs.image.FlareFilter.centreX, com.jhlabs.image.FlareFilter.icentreX, com.jhlabs.image.FlareFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 194
        // Числовые константы: 3.0, 3.1415927, 3.1415927, 17.0, 10.0 и еще 3
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.exp, com.jhlabs.image.ImageMath.lerp, java.lang.Math.abs, java.lang.Math.atan2 и другие...
        // Доступ к полям: com.jhlabs.image.FlareFilter.icentreX, com.jhlabs.image.FlareFilter.icentreY, com.jhlabs.image.FlareFilter.gauss, com.jhlabs.image.FlareFilter.mix, com.jhlabs.image.FlareFilter.linear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Flare..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
