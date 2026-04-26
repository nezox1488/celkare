package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GradientWipeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GradientWipeFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float density;
    private float softness;
    private boolean invert;
    private java.awt.image.BufferedImage mask;

    // ========== МЕТОДЫ ==========

    public GradientWipeFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.density, com.jhlabs.image.GradientWipeFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDensity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDensity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMask(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getMask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInvert(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getInvert() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 144
        // Числовые константы: 255.0, 255.0, 255.0, 16777215
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.GradientWipeFilter.createCompatibleDestImage, com.jhlabs.image.GradientWipeFilter.getRGB, com.jhlabs.image.PixelUtils.brightness и другие...
        // Доступ к полям: com.jhlabs.image.GradientWipeFilter.mask, com.jhlabs.image.GradientWipeFilter.density, com.jhlabs.image.GradientWipeFilter.softness, com.jhlabs.image.GradientWipeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Transitions/Gradient Wipe..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
