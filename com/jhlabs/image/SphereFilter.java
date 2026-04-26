package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SphereFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SphereFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float instance7;
    private float config6;
    private float field108;
    private float field109;
    private float centreX;
    private float centreY;
    private float refractionIndex;
    private float icentreX;
    private float icentreY;

    // ========== МЕТОДЫ ==========

    public SphereFilter() {
        // Байткод инструкций: 30
        // Числовые константы: 0.5, 0.5, 1.5, 100.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.SphereFilter.setEdgeAction, com.jhlabs.image.SphereFilter.setRadius
        // Доступ к полям: com.jhlabs.image.SphereFilter.a, com.jhlabs.image.SphereFilter.b, com.jhlabs.image.SphereFilter.a2, com.jhlabs.image.SphereFilter.b2, com.jhlabs.image.SphereFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRefractionIndex(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SphereFilter.refractionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRefractionIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SphereFilter.refractionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.SphereFilter.a, com.jhlabs.image.SphereFilter.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SphereFilter.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreX, com.jhlabs.image.SphereFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreX, com.jhlabs.image.SphereFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.SphereFilter.centreX, com.jhlabs.image.SphereFilter.icentreX, com.jhlabs.image.SphereFilter.centreY, com.jhlabs.image.SphereFilter.icentreY, com.jhlabs.image.SphereFilter.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 161
        // Числовые константы: 1.5707964, 1.5707964, 1.5707964, 1.5707964
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.acos, java.lang.Math.sin, java.lang.Math.asin, java.lang.Math.tan и другие...
        // Доступ к полям: com.jhlabs.image.SphereFilter.icentreX, com.jhlabs.image.SphereFilter.icentreY, com.jhlabs.image.SphereFilter.b2, com.jhlabs.image.SphereFilter.a2, com.jhlabs.image.SphereFilter.refractionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Sphere..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
