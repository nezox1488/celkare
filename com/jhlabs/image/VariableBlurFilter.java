package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/VariableBlurFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class VariableBlurFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private int hRadius;
    private int vRadius;
    private int iterations;
    private java.awt.image.BufferedImage blurMask;
    private boolean premultiplyAlpha;

    // ========== МЕТОДЫ ==========

    public VariableBlurFilter() {
        // Байткод инструкций: 15
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.hRadius, com.jhlabs.image.VariableBlurFilter.vRadius, com.jhlabs.image.VariableBlurFilter.iterations, com.jhlabs.image.VariableBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPremultiplyAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPremultiplyAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 91
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.<init>, com.jhlabs.image.VariableBlurFilter.getRGB, com.jhlabs.image.ImageMath.premultiply и другие...
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.premultiplyAlpha, com.jhlabs.image.VariableBlurFilter.hRadius, com.jhlabs.image.VariableBlurFilter.vRadius, com.jhlabs.image.VariableBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    public void blur(int[] arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 430
        // Числовые константы: 255.0, 255.0
        // Вызовы методов: com.jhlabs.image.VariableBlurFilter.getRGB, com.jhlabs.image.VariableBlurFilter.blurRadiusAt и другие...
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.blurMask, com.jhlabs.image.VariableBlurFilter.hRadius, com.jhlabs.image.VariableBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected float blurRadiusAt(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.vRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRadius(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.vRadius, com.jhlabs.image.VariableBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.hRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIterations(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIterations() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlurMask(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.blurMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getBlurMask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.VariableBlurFilter.blurMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Variable Blur..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
