package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/MotionBlurOp.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MotionBlurOp extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float centreX;
    private float centreY;
    private float distance;
    private float angle;
    private float rotation;
    private float zoom;

    // ========== МЕТОДЫ ==========

    public MotionBlurOp() {
        // Байткод инструкций: 9
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX, com.jhlabs.image.MotionBlurOp.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MotionBlurOp(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 21
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX, com.jhlabs.image.MotionBlurOp.centreY, com.jhlabs.image.MotionBlurOp.distance, com.jhlabs.image.MotionBlurOp.angle, com.jhlabs.image.MotionBlurOp.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDistance(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRotation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRotation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setZoom(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.zoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getZoom() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.zoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentreY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCentreY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCentre(java.awt.geom.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX, com.jhlabs.image.MotionBlurOp.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.Point2D getCentre() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX, com.jhlabs.image.MotionBlurOp.centreY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int log2(int arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 219
        // Числовые константы: 0.5, 1.0001, 1.0001
        // Вызовы методов: com.jhlabs.image.MotionBlurOp.createCompatibleDestImage, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.sqrt, java.lang.Math.cos и другие...
        // Доступ к полям: com.jhlabs.image.MotionBlurOp.centreX, com.jhlabs.image.MotionBlurOp.centreY, com.jhlabs.image.MotionBlurOp.distance, com.jhlabs.image.MotionBlurOp.angle, com.jhlabs.image.MotionBlurOp.zoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Faster Motion Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
