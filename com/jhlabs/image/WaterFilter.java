package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WaterFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WaterFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float wavelength;
    private float amplitude;
    private float phase;
    private float centreX;
    private float centreY;
    private float radius;
    private float radius2;
    private float icentreX;
    private float icentreY;

    // ========== МЕТОДЫ ==========

    public WaterFilter() {
        // Байткод инструкций: 27
        // Числовые константы: 16.0, 10.0, 0.5, 0.5, 50.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.WaterFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.WaterFilter.wavelength, com.jhlabs.image.WaterFilter.amplitude, com.jhlabs.image.WaterFilter.phase, com.jhlabs.image.WaterFilter.centreX, com.jhlabs.image.WaterFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWavelength(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.wavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getWavelength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.wavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAmplitude(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.amplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmplitude() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.amplitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setPhase(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.phase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPhase() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.phase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreX, com.jhlabs.image.WaterFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreX, com.jhlabs.image.WaterFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WaterFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WaterFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private boolean inside(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.min, com.jhlabs.image.TransformFilter.filter
        // Доступ к полям: com.jhlabs.image.WaterFilter.centreX, com.jhlabs.image.WaterFilter.icentreX, com.jhlabs.image.WaterFilter.centreY, com.jhlabs.image.WaterFilter.icentreY, com.jhlabs.image.WaterFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 100
        // Числовые константы: 6.2831855
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.WaterFilter.icentreX, com.jhlabs.image.WaterFilter.icentreY, com.jhlabs.image.WaterFilter.radius2, com.jhlabs.image.WaterFilter.amplitude, com.jhlabs.image.WaterFilter.wavelength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Water Ripples..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
