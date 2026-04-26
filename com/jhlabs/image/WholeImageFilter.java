package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WholeImageFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class WholeImageFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    protected java.awt.Rectangle transformedSpace;
    protected java.awt.Rectangle originalSpace;

    // ========== МЕТОДЫ ==========

    public WholeImageFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.Rectangle.<init> и другие...
        // Доступ к полям: com.jhlabs.image.WholeImageFilter.originalSpace, com.jhlabs.image.WholeImageFilter.transformedSpace, java.awt.Rectangle.width, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3);

}
