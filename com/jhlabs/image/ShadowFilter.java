package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ShadowFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ShadowFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float radius;
    private float angle;
    private float distance;
    private float opacity;
    private boolean addMargins;
    private boolean shadowOnly;
    private int shadowColor;

    // ========== МЕТОДЫ ==========

    public ShadowFilter() {
        // Байткод инструкций: 24
        // Числовые константы: 5.0, 4.712389, 5.0, 0.5, -16777216
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.ShadowFilter.radius, com.jhlabs.image.ShadowFilter.angle, com.jhlabs.image.ShadowFilter.distance, com.jhlabs.image.ShadowFilter.opacity, com.jhlabs.image.ShadowFilter.addMargins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShadowFilter(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 50
        // Числовые константы: 5.0, 4.712389, 5.0, 0.5, -16777216
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>, java.lang.Math.atan2, java.lang.Math.sqrt
        // Доступ к полям: com.jhlabs.image.ShadowFilter.radius, com.jhlabs.image.ShadowFilter.angle, com.jhlabs.image.ShadowFilter.distance, com.jhlabs.image.ShadowFilter.opacity, com.jhlabs.image.ShadowFilter.addMargins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDistance(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOpacity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOpacity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setShadowColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAddMargins(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.addMargins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAddMargins() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.addMargins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setShadowOnly(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadowFilter.shadowOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getShadowOnly() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadowFilter.shadowOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.geom.Rectangle2D getBounds2D(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.Rectangle.<init>, java.lang.Math.cos, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.ShadowFilter.addMargins, com.jhlabs.image.ShadowFilter.distance, com.jhlabs.image.ShadowFilter.angle, java.awt.Rectangle.width, com.jhlabs.image.ShadowFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getPoint2D(java.awt.geom.Point2D arg0, java.awt.geom.Point2D arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.awt.geom.Point2D$Double.<init>, java.lang.Math.cos, java.lang.Math.sin, java.lang.Math.max, java.awt.geom.Point2D.getX и другие...
        // Доступ к полям: com.jhlabs.image.ShadowFilter.addMargins, com.jhlabs.image.ShadowFilter.distance, com.jhlabs.image.ShadowFilter.angle, com.jhlabs.image.ShadowFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 273
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.cos, java.lang.Math.sin, java.awt.image.BufferedImage.getColorModel и другие...
        // Доступ к полям: com.jhlabs.image.ShadowFilter.distance, com.jhlabs.image.ShadowFilter.angle, com.jhlabs.image.ShadowFilter.addMargins, com.jhlabs.image.ShadowFilter.radius, com.jhlabs.image.ShadowFilter.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Drop Shadow..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
