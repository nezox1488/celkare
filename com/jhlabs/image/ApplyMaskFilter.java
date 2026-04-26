package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ApplyMaskFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ApplyMaskFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private java.awt.image.BufferedImage destination;
    private java.awt.image.BufferedImage maskImage;

    // ========== МЕТОДЫ ==========

    public ApplyMaskFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ApplyMaskFilter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.maskImage, com.jhlabs.image.ApplyMaskFilter.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDestination(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMaskImage(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.maskImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getMaskImage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.maskImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void composeThroughMask(java.awt.image.Raster arg0, java.awt.image.WritableRaster arg1, java.awt.image.Raster arg2) {
        // Байткод инструкций: 187
        // Числовые константы: 255.0
        // Вызовы методов: java.awt.image.Raster.getMinX, java.awt.image.Raster.getMinY, java.awt.image.Raster.getWidth, java.awt.image.Raster.getHeight, java.awt.image.Raster.getPixels и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, com.jhlabs.image.ApplyMaskFilter.createCompatibleDestImage
        // Доступ к полям: com.jhlabs.image.ApplyMaskFilter.destination, com.jhlabs.image.ApplyMaskFilter.maskImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Keying/Key..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
