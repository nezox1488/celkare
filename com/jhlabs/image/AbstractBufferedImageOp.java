package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/AbstractBufferedImageOp.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBufferedImageOp implements java.awt.image.BufferedImageOp, java.lang.Cloneable {

    // ========== МЕТОДЫ ==========

    public AbstractBufferedImageOp() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage createCompatibleDestImage(java.awt.image.BufferedImage arg0, java.awt.image.ColorModel arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.awt.image.BufferedImage.getColorModel, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.ColorModel.createCompatibleWritableRaster, java.awt.image.ColorModel.isAlphaPremultiplied
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Rectangle2D getBounds2D(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.Rectangle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getPoint2D(java.awt.geom.Point2D arg0, java.awt.geom.Point2D arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.awt.geom.Point2D$Double.<init>, java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, java.awt.geom.Point2D.setLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.RenderingHints getRenderingHints() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.getDataElements, java.awt.image.BufferedImage.getRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.setDataElements, java.awt.image.BufferedImage.setRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
