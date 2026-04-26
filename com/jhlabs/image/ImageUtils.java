package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ImageUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ImageUtils {

    // ========== ПОЛЯ ==========
    private static java.awt.image.BufferedImage backgroundImage;

    // ========== МЕТОДЫ ==========

    public ImageUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.awt.image.BufferedImage createImage(java.awt.image.ImageProducer arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "Image fetch interrupted", "Image fetch aborted", "Image fetch error"
        // Вызовы методов: java.awt.image.PixelGrabber.<init>, java.awt.image.PixelGrabber.grabPixels, java.lang.RuntimeException.<init>, java.awt.image.PixelGrabber.status, java.awt.image.PixelGrabber.getWidth и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.awt.image.BufferedImage convertImageToARGB(java.awt.Image arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.Image.getWidth, java.awt.Image.getHeight, java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.awt.image.BufferedImage getSubimage(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics, java.awt.geom.AffineTransform.getTranslateInstance, java.awt.Graphics2D.drawRenderedImage, java.awt.Graphics2D.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.awt.image.BufferedImage cloneImage(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics, java.awt.Graphics2D.drawRenderedImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void paintCheckedBackground(java.awt.Component arg0, java.awt.Graphics arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 173
        // Вызовы методов: java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics, java.awt.Graphics.setColor, java.awt.Graphics.fillRect, java.awt.Graphics.dispose и другие...
        // Доступ к полям: com.jhlabs.image.ImageUtils.backgroundImage, java.awt.Color.lightGray, java.awt.Color.white, java.awt.Rectangle.x, java.awt.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.awt.Rectangle getSelectedBounds(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 189
        // Числовые константы: -16777216, -16777216, -16777216, -16777216
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.ImageUtils.getRGB, java.awt.Rectangle.<init> и другие...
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

    public static int[] getRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.getDataElements, java.awt.image.BufferedImage.getRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.setDataElements, java.awt.image.BufferedImage.setRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
