package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/MotionBlurFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MotionBlurFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float angle;
    private float falloff;
    private float distance;
    private float zoom;
    private float rotation;
    private boolean wrapEdges;
    private boolean premultiplyAlpha;

    // ========== МЕТОДЫ ==========

    public MotionBlurFilter() {
        // Байткод инструкций: 24
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.angle, com.jhlabs.image.MotionBlurFilter.falloff, com.jhlabs.image.MotionBlurFilter.distance, com.jhlabs.image.MotionBlurFilter.zoom, com.jhlabs.image.MotionBlurFilter.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MotionBlurFilter(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.angle, com.jhlabs.image.MotionBlurFilter.falloff, com.jhlabs.image.MotionBlurFilter.distance, com.jhlabs.image.MotionBlurFilter.zoom, com.jhlabs.image.MotionBlurFilter.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDistance(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRotation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRotation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setZoom(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.zoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getZoom() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.zoom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWrapEdges(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.wrapEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getWrapEdges() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.wrapEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPremultiplyAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPremultiplyAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 377
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.MotionBlurFilter.createCompatibleDestImage, com.jhlabs.image.MotionBlurFilter.getRGB, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.MotionBlurFilter.angle, com.jhlabs.image.MotionBlurFilter.distance, com.jhlabs.image.MotionBlurFilter.rotation, com.jhlabs.image.MotionBlurFilter.zoom, com.jhlabs.image.MotionBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Motion Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
