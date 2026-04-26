package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CurlFilter$Sampler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CurlFilter$Sampler {

    // ========== ПОЛЯ ==========
    private int edgeAction;
    private int width;
    private int height;
    private int[] inPixels;

    // ========== МЕТОДЫ ==========

    public CurlFilter$Sampler(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, com.jhlabs.image.ImageUtils.getRGB
        // Доступ к полям: com.jhlabs.image.CurlFilter$Sampler.inPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int sample(float arg0, float arg1) {
        // Байткод инструкций: 136
        // Вызовы методов: java.lang.Math.floor, com.jhlabs.image.CurlFilter$Sampler.getPixel, com.jhlabs.image.ImageMath.bilinearInterpolate и другие...
        // Доступ к полям: com.jhlabs.image.CurlFilter$Sampler.width, com.jhlabs.image.CurlFilter$Sampler.height, com.jhlabs.image.CurlFilter$Sampler.inPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int getPixel(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.clamp и другие...
        // Доступ к полям: com.jhlabs.image.CurlFilter$Sampler.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
