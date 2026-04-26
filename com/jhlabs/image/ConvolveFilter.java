package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ConvolveFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ConvolveFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    public static int ZERO_EDGES;
    public static int CLAMP_EDGES;
    public static int WRAP_EDGES;
    protected java.awt.image.Kernel kernel;
    protected boolean alpha;
    protected boolean premultiplyAlpha;
    private int edgeAction;

    // ========== МЕТОДЫ ==========

    public ConvolveFilter() {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.image.ConvolveFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConvolveFilter(float[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.awt.image.Kernel.<init>, com.jhlabs.image.ConvolveFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConvolveFilter(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.awt.image.Kernel.<init>, com.jhlabs.image.ConvolveFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConvolveFilter(java.awt.image.Kernel arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.kernel, com.jhlabs.image.ConvolveFilter.alpha, com.jhlabs.image.ConvolveFilter.premultiplyAlpha, com.jhlabs.image.ConvolveFilter.CLAMP_EDGES, com.jhlabs.image.ConvolveFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKernel(java.awt.image.Kernel arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.kernel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.Kernel getKernel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.kernel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEdgeAction(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEdgeAction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setUseAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPremultiplyAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPremultiplyAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.premultiplyAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.ConvolveFilter.createCompatibleDestImage, com.jhlabs.image.ConvolveFilter.getRGB, com.jhlabs.image.ImageMath.premultiply и другие...
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.premultiplyAlpha, com.jhlabs.image.ConvolveFilter.kernel, com.jhlabs.image.ConvolveFilter.alpha, com.jhlabs.image.ConvolveFilter.edgeAction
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

    public static void convolve(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.ConvolveFilter.convolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void convolve(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 38
        // Вызовы методов: java.awt.image.Kernel.getHeight, com.jhlabs.image.ConvolveFilter.convolveH, java.awt.image.Kernel.getWidth, com.jhlabs.image.ConvolveFilter.convolveV, com.jhlabs.image.ConvolveFilter.convolveHV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void convolveHV(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 249
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.awt.image.Kernel.getKernelData, java.awt.image.Kernel.getHeight, java.awt.image.Kernel.getWidth, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.CLAMP_EDGES, com.jhlabs.image.ConvolveFilter.WRAP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void convolveH(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 212
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.awt.image.Kernel.getKernelData, java.awt.image.Kernel.getWidth, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.CLAMP_EDGES, com.jhlabs.image.ConvolveFilter.WRAP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void convolveV(java.awt.image.Kernel arg0, int[] arg1, int[] arg2, int arg3, int arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 230
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.awt.image.Kernel.getKernelData, java.awt.image.Kernel.getHeight, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.ConvolveFilter.CLAMP_EDGES, com.jhlabs.image.ConvolveFilter.WRAP_EDGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Blur/Convolve..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
