package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SmartBlurFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SmartBlurFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private int hRadius;
    private int vRadius;
    private int threshold;

    // ========== МЕТОДЫ ==========

    public SmartBlurFilter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.hRadius, com.jhlabs.image.SmartBlurFilter.vRadius, com.jhlabs.image.SmartBlurFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.SmartBlurFilter.createCompatibleDestImage, com.jhlabs.image.SmartBlurFilter.getRGB, com.jhlabs.image.GaussianFilter.makeKernel и другие...
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void thresholdBlur(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 351
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.awt.image.Kernel.getKernelData, java.awt.image.Kernel.getWidth, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRadius(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.vRadius, com.jhlabs.image.SmartBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmartBlurFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Smart Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
