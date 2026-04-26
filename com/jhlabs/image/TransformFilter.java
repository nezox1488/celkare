package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TransformFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class TransformFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    public static final int ZERO = 0;
    public static final int CLAMP = 1;
    public static final int WRAP = 2;
    public static final int RGB_CLAMP = 3;
    public static final int NEAREST_NEIGHBOUR = 0;
    public static final int BILINEAR = 1;
    protected int edgeAction;
    protected int interpolation;
    protected java.awt.Rectangle transformedSpace;
    protected java.awt.Rectangle originalSpace;

    // ========== МЕТОДЫ ==========

    public TransformFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.TransformFilter.edgeAction, com.jhlabs.image.TransformFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEdgeAction(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TransformFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEdgeAction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TransformFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setInterpolation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TransformFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getInterpolation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TransformFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void transformInverse(int arg0, int arg1, float[] arg2);

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 277
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.Rectangle.<init> и другие...
        // Доступ к полям: com.jhlabs.image.TransformFilter.originalSpace, com.jhlabs.image.TransformFilter.transformedSpace, java.awt.Rectangle.width, java.awt.Rectangle.height, com.jhlabs.image.TransformFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final int getPixel(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 79
        // Числовые константы: 16777215
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.clamp и другие...
        // Доступ к полям: com.jhlabs.image.TransformFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.awt.image.BufferedImage filterPixelsNN(java.awt.image.BufferedImage arg0, int arg1, int arg2, int[] arg3, java.awt.Rectangle arg4) {
        // Байткод инструкций: 180
        // Числовые константы: 16777215
        // Вызовы методов: com.jhlabs.image.TransformFilter.transformInverse, com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.TransformFilter.setRGB и другие...
        // Доступ к полям: java.awt.Rectangle.width, java.awt.Rectangle.height, java.awt.Rectangle.x, java.awt.Rectangle.y, com.jhlabs.image.TransformFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
