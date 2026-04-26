package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GaussianFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GaussianFilter extends com.jhlabs.image.ConvolveFilter {

    // ========== ПОЛЯ ==========
    protected float radius;
    protected java.awt.image.Kernel kernel;

    // ========== МЕТОДЫ ==========

    public GaussianFilter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.image.GaussianFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianFilter(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.ConvolveFilter.<init>, com.jhlabs.image.GaussianFilter.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.jhlabs.image.GaussianFilter.makeKernel
        // Доступ к полям: com.jhlabs.image.GaussianFilter.radius, com.jhlabs.image.GaussianFilter.kernel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GaussianFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.GaussianFilter.createCompatibleDestImage, java.awt.image.BufferedImage.getRGB, com.jhlabs.image.GaussianFilter.convolveAndTranspose и другие...
        // Доступ к полям: com.jhlabs.image.GaussianFilter.radius, com.jhlabs.image.GaussianFilter.kernel, com.jhlabs.image.GaussianFilter.alpha, com.jhlabs.image.GaussianFilter.premultiplyAlpha, com.jhlabs.image.GaussianFilter.CLAMP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void convolveAndTranspose(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5, boolean arg6, boolean arg7, int arg8) {
        // Байткод инструкций: 276
        // Числовые константы: 0.003921569, 255.0, 255.0, 0.5, 0.5 и еще 2
        // Вызовы методов: java.awt.image.Kernel.getKernelData, java.awt.image.Kernel.getWidth, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.GaussianFilter.CLAMP_EDGES, com.jhlabs.image.GaussianFilter.WRAP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.awt.image.Kernel makeKernel(float arg0) {
        // Байткод инструкций: 109
        // Числовые константы: 3.0, 6.2831855
        // Вызовы методов: java.lang.Math.ceil, java.lang.Math.sqrt, java.lang.Math.exp, java.awt.image.Kernel.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Gaussian Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
