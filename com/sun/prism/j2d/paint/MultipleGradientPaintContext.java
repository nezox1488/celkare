package com.sun.prism.j2d.paint;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/paint/MultipleGradientPaintContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class MultipleGradientPaintContext implements java.awt.PaintContext {

    // ========== ПОЛЯ ==========
    protected java.awt.image.ColorModel model;
    private static java.awt.image.ColorModel xrgbmodel;
    protected static java.awt.image.ColorModel cachedModel;
    protected static java.lang.ref.WeakReference cached;
    protected java.awt.image.Raster saved;
    protected com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod cycleMethod;
    protected com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType colorSpace;
    protected float a00;
    protected float a01;
    protected float a10;
    protected float a11;
    protected float a02;
    protected float a12;
    protected boolean isSimpleLookup;
    protected int fastGradientArraySize;
    protected int[] gradient;
    private int[][] gradients;
    private float[] normalizedIntervals;
    private float[] fractions;
    private int transparencyTest;
    private static final int[] SRGBtoLinearRGB;
    private static final int[] LinearRGBtoSRGB;
    protected static final int GRADIENT_SIZE = 256;
    protected static final int GRADIENT_SIZE_INDEX = 255;
    private static final int MAX_GRADIENT_ARRAY_SIZE = 5000;

    // ========== МЕТОДЫ ==========

    protected MultipleGradientPaintContext(com.sun.prism.j2d.paint.MultipleGradientPaint arg0, java.awt.image.ColorModel arg1, java.awt.Rectangle arg2, java.awt.geom.Rectangle2D arg3, java.awt.geom.AffineTransform arg4, java.awt.RenderingHints arg5, float[] arg6, java.awt.Color[] arg7, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg8, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType arg9) {
        // Байткод инструкций: 179
        // Строковые константы: "Device bounds cannot be null", "User bounds cannot be null", "Transform cannot be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.awt.geom.AffineTransform.createInverse, java.awt.geom.AffineTransform.<init>, java.awt.geom.AffineTransform.getMatrix и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.a00, com.sun.prism.j2d.paint.MultipleGradientPaintContext.a10, com.sun.prism.j2d.paint.MultipleGradientPaintContext.a01, com.sun.prism.j2d.paint.MultipleGradientPaintContext.a11, com.sun.prism.j2d.paint.MultipleGradientPaintContext.a02
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateLookupData(java.awt.Color[] arg0) {
        // Байткод инструкций: 191
        // Числовые константы: -16777216, 256.0
        // Вызовы методов: java.awt.Color.getRGB, java.awt.Color.<init>, com.sun.prism.j2d.paint.MultipleGradientPaintContext.calculateMultipleArrayGradient, com.sun.prism.j2d.paint.MultipleGradientPaintContext.calculateSingleArrayGradient, java.awt.image.ColorModel.getRGBdefault и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.colorSpace, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType.LINEAR_RGB, com.sun.prism.j2d.paint.MultipleGradientPaintContext.SRGBtoLinearRGB, com.sun.prism.j2d.paint.MultipleGradientPaintContext.fractions, com.sun.prism.j2d.paint.MultipleGradientPaintContext.normalizedIntervals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateSingleArrayGradient(java.awt.Color[] arg0, float arg1) {
        // Байткод инструкций: 155
        // Числовые константы: 255.0
        // Вызовы методов: java.awt.Color.getRGB, com.sun.prism.j2d.paint.MultipleGradientPaintContext.interpolate, java.lang.System.arraycopy, com.sun.prism.j2d.paint.MultipleGradientPaintContext.convertEntireColorLinearRGBtoSRGB и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.isSimpleLookup, com.sun.prism.j2d.paint.MultipleGradientPaintContext.gradients, com.sun.prism.j2d.paint.MultipleGradientPaintContext.normalizedIntervals, com.sun.prism.j2d.paint.MultipleGradientPaintContext.transparencyTest, com.sun.prism.j2d.paint.MultipleGradientPaintContext.gradient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateMultipleArrayGradient(java.awt.Color[] arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: java.awt.Color.getRGB, com.sun.prism.j2d.paint.MultipleGradientPaintContext.interpolate, com.sun.prism.j2d.paint.MultipleGradientPaintContext.convertEntireColorLinearRGBtoSRGB и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.isSimpleLookup, com.sun.prism.j2d.paint.MultipleGradientPaintContext.gradients, com.sun.prism.j2d.paint.MultipleGradientPaintContext.transparencyTest, com.sun.prism.j2d.paint.MultipleGradientPaintContext.colorSpace, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType.LINEAR_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void interpolate(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 133
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int convertEntireColorLinearRGBtoSRGB(int arg0) {
        // Байткод инструкций: 48
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.LinearRGBtoSRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int indexIntoGradientsArrays(float arg0) {
        // Байткод инструкций: 136
        // Числовые константы: 255.0
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.cycleMethod, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod.NO_CYCLE, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod.REPEAT, com.sun.prism.j2d.paint.MultipleGradientPaintContext.isSimpleLookup, com.sun.prism.j2d.paint.MultipleGradientPaintContext.gradient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int convertSRGBtoLinearRGB(int arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 255.0, 0.04045, 12.92, 0.055, 1.055 и еще 2
        // Вызовы методов: java.lang.Math.pow, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int convertLinearRGBtoSRGB(int arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 255.0, 0.0031308, 12.92, 1.055, 0.4166666666666667 и еще 2
        // Вызовы методов: java.lang.Math.pow, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.awt.image.Raster getRaster(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: java.awt.image.Raster.getWidth, java.awt.image.Raster.getHeight, com.sun.prism.j2d.paint.MultipleGradientPaintContext.getCachedRaster, java.awt.image.Raster.getDataBuffer, java.awt.image.DataBufferInt.getData и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.saved, com.sun.prism.j2d.paint.MultipleGradientPaintContext.model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void fillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    private static synchronized java.awt.image.Raster getCachedRaster(java.awt.image.ColorModel arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.ref.WeakReference.get, java.awt.image.Raster.getWidth, java.awt.image.Raster.getHeight, java.awt.image.ColorModel.createCompatibleWritableRaster
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.cachedModel, com.sun.prism.j2d.paint.MultipleGradientPaintContext.cached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized void putCachedRaster(java.awt.image.ColorModel arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.ref.WeakReference.get, java.awt.image.Raster.getWidth, java.awt.image.Raster.getHeight, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.cached, com.sun.prism.j2d.paint.MultipleGradientPaintContext.cachedModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void dispose() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.j2d.paint.MultipleGradientPaintContext.putCachedRaster
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.saved, com.sun.prism.j2d.paint.MultipleGradientPaintContext.model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.awt.image.ColorModel getColorModel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaintContext.model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
