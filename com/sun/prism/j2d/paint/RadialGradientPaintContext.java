package com.sun.prism.j2d.paint;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/paint/RadialGradientPaintContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class RadialGradientPaintContext extends com.sun.prism.j2d.paint.MultipleGradientPaintContext {

    // ========== ПОЛЯ ==========
    private boolean isSimpleFocus;
    private boolean isNonCyclic;
    private float radius;
    private float centerX;
    private float centerY;
    private float focusX;
    private float focusY;
    private float radiusSq;
    private float constA;
    private float constB;
    private float gDeltaDelta;
    private float trivial;
    private static final float SCALEBACK = 0.99;
    private static final int SQRT_LUT_SIZE = 2048;
    private static float[] sqrtLut;

    // ========== МЕТОДЫ ==========

    RadialGradientPaintContext(com.sun.prism.j2d.paint.RadialGradientPaint arg0, java.awt.image.ColorModel arg1, java.awt.Rectangle arg2, java.awt.geom.Rectangle2D arg3, java.awt.geom.AffineTransform arg4, java.awt.RenderingHints arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float[] arg11, java.awt.Color[] arg12, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg13, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType arg14) {
        // Байткод инструкций: 173
        // Числовые константы: 0.99, 0.99
        // Вызовы методов: com.sun.prism.j2d.paint.MultipleGradientPaintContext.<init>, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaintContext.isSimpleFocus, com.sun.prism.j2d.paint.RadialGradientPaintContext.isNonCyclic, com.sun.prism.j2d.paint.RadialGradientPaintContext.centerX, com.sun.prism.j2d.paint.RadialGradientPaintContext.centerY, com.sun.prism.j2d.paint.RadialGradientPaintContext.focusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaintContext.simpleNonCyclicFillRaster, com.sun.prism.j2d.paint.RadialGradientPaintContext.cyclicCircularGradientFillRaster
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaintContext.isSimpleFocus, com.sun.prism.j2d.paint.RadialGradientPaintContext.isNonCyclic, com.sun.prism.j2d.paint.RadialGradientPaintContext.isSimpleLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void simpleNonCyclicFillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 207
        // Числовые константы: 2048.0
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaintContext.a00, com.sun.prism.j2d.paint.RadialGradientPaintContext.a01, com.sun.prism.j2d.paint.RadialGradientPaintContext.constA, com.sun.prism.j2d.paint.RadialGradientPaintContext.a10, com.sun.prism.j2d.paint.RadialGradientPaintContext.a11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cyclicCircularGradientFillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 356
        // Числовые константы: -2.0, -2.0, 4.0, 2.0
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaintContext.indexIntoGradientsArrays, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaintContext.radiusSq, com.sun.prism.j2d.paint.RadialGradientPaintContext.centerX, com.sun.prism.j2d.paint.RadialGradientPaintContext.centerY, com.sun.prism.j2d.paint.RadialGradientPaintContext.a00, com.sun.prism.j2d.paint.RadialGradientPaintContext.a01
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
