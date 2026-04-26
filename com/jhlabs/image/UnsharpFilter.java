package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/UnsharpFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnsharpFilter extends com.jhlabs.image.GaussianFilter {

    // ========== ПОЛЯ ==========
    private float amount;
    private int threshold;

    // ========== МЕТОДЫ ==========

    public UnsharpFilter() {
        // Байткод инструкций: 12
        // Числовые константы: 0.5
        // Вызовы методов: com.jhlabs.image.GaussianFilter.<init>
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.amount, com.jhlabs.image.UnsharpFilter.threshold, com.jhlabs.image.UnsharpFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 253
        // Числовые константы: 4.0, -16777216
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.UnsharpFilter.createCompatibleDestImage, java.awt.image.BufferedImage.getRGB, com.jhlabs.image.UnsharpFilter.convolveAndTranspose и другие...
        // Доступ к полям: com.jhlabs.image.UnsharpFilter.radius, com.jhlabs.image.UnsharpFilter.kernel, com.jhlabs.image.UnsharpFilter.alpha, com.jhlabs.image.UnsharpFilter.premultiplyAlpha, com.jhlabs.image.UnsharpFilter.CLAMP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Unsharp Mask..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
