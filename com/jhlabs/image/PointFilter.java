package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PointFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class PointFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    protected boolean canFilterIndexColorModel;

    // ========== МЕТОДЫ ==========

    public PointFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.PointFilter.canFilterIndexColorModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, com.jhlabs.image.PointFilter.createCompatibleDestImage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDimensions(int arg0, int arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int filterRGB(int arg0, int arg1, int arg2);

}
