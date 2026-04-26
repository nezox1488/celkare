package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GlowFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GlowFilter extends com.jhlabs.image.GaussianFilter {

    // ========== ПОЛЯ ==========
    private float amount;

    // ========== МЕТОДЫ ==========

    public GlowFilter() {
        // Байткод инструкций: 9
        // Числовые константы: 0.5
        // Вызовы методов: com.jhlabs.image.GaussianFilter.<init>
        // Доступ к полям: com.jhlabs.image.GlowFilter.amount, com.jhlabs.image.GlowFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GlowFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GlowFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 217
        // Числовые константы: 4.0, -16777216
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.GlowFilter.createCompatibleDestImage, java.awt.image.BufferedImage.getRGB, com.jhlabs.image.GlowFilter.convolveAndTranspose и другие...
        // Доступ к полям: com.jhlabs.image.GlowFilter.radius, com.jhlabs.image.GlowFilter.kernel, com.jhlabs.image.GlowFilter.alpha, com.jhlabs.image.GlowFilter.premultiplyAlpha, com.jhlabs.image.GlowFilter.CLAMP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Glow..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
