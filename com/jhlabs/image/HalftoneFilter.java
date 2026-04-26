package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/HalftoneFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HalftoneFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float softness;
    private boolean invert;
    private boolean monochrome;
    private java.awt.image.BufferedImage mask;

    // ========== МЕТОДЫ ==========

    public HalftoneFilter() {
        // Байткод инструкций: 6
        // Числовые константы: 0.1
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.softness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMask(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getMask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInvert(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getInvert() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMonochrome(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getMonochrome() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 252
        // Числовые константы: 255.0, 16777215, 255.0, -16777216, 255.0 и еще 3
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.HalftoneFilter.createCompatibleDestImage, com.jhlabs.image.HalftoneFilter.getRGB, com.jhlabs.image.PixelUtils.brightness и другие...
        // Доступ к полям: com.jhlabs.image.HalftoneFilter.mask, com.jhlabs.image.HalftoneFilter.softness, com.jhlabs.image.HalftoneFilter.invert, com.jhlabs.image.HalftoneFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Halftone..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
