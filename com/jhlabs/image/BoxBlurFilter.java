package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/BoxBlurFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BoxBlurFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float hRadius;
    private float vRadius;
    private int iterations;
    private boolean premultiplyAlpha;

    // ========== МЕТОДЫ ==========

    public BoxBlurFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.iterations, com.jhlabs.image.BoxBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BoxBlurFilter(float arg0, float arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.iterations, com.jhlabs.image.BoxBlurFilter.premultiplyAlpha, com.jhlabs.image.BoxBlurFilter.hRadius, com.jhlabs.image.BoxBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPremultiplyAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPremultiplyAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.BoxBlurFilter.createCompatibleDestImage, com.jhlabs.image.BoxBlurFilter.getRGB, com.jhlabs.image.ImageMath.premultiply и другие...
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.premultiplyAlpha, com.jhlabs.image.BoxBlurFilter.hRadius, com.jhlabs.image.BoxBlurFilter.vRadius, com.jhlabs.image.BoxBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void blur(int[] arg0, int[] arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 230
        // Числовые константы: 16711680, 16711680, 65280, 65280
        // Вызовы методов: com.jhlabs.image.ImageMath.clamp и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blurFractional(int[] arg0, int[] arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 231
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setVRadius(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getVRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.vRadius, com.jhlabs.image.BoxBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setIterations(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIterations() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BoxBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Box Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
