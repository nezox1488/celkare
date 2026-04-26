package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CircleFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CircleFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float radius;
    private float height;
    private float angle;
    private float spreadAngle;
    private float centreX;
    private float centreY;
    private float icentreX;
    private float icentreY;
    private float iWidth;
    private float iHeight;

    // ========== МЕТОДЫ ==========

    public CircleFilter() {
        // Байткод инструкций: 24
        // Числовые константы: 10.0, 20.0, 3.1415927, 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.CircleFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.CircleFilter.radius, com.jhlabs.image.CircleFilter.height, com.jhlabs.image.CircleFilter.angle, com.jhlabs.image.CircleFilter.spreadAngle, com.jhlabs.image.CircleFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeight(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpreadAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.spreadAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpreadAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.spreadAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreX, com.jhlabs.image.CircleFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.CircleFilter.centreX, com.jhlabs.image.CircleFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.TransformFilter.filter
        // Доступ к полям: com.jhlabs.image.CircleFilter.iWidth, com.jhlabs.image.CircleFilter.iHeight, com.jhlabs.image.CircleFilter.centreX, com.jhlabs.image.CircleFilter.icentreX, com.jhlabs.image.CircleFilter.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 69
        // Числовые константы: 6.2831855, 1.0E-5, 1.0E-5
        // Вызовы методов: java.lang.Math.atan2, java.lang.Math.sqrt, com.jhlabs.image.ImageMath.mod и другие...
        // Доступ к полям: com.jhlabs.image.CircleFilter.icentreX, com.jhlabs.image.CircleFilter.icentreY, com.jhlabs.image.CircleFilter.angle, com.jhlabs.image.CircleFilter.iWidth, com.jhlabs.image.CircleFilter.spreadAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Circle..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
