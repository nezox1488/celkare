package com.sun.prism.impl.paint;

// Декомпилировано с демаппингом из: com/sun/prism/impl/paint/RadialGradientContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class RadialGradientContext extends com.sun.prism.impl.paint.MultipleGradientContext {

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

    RadialGradientContext(com.sun.prism.paint.RadialGradient arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float[] arg7, com.sun.prism.paint.Color[] arg8, int arg9) {
        // Байткод инструкций: 167
        // Числовые константы: 0.99, 0.99
        // Вызовы методов: com.sun.prism.impl.paint.MultipleGradientContext.<init>, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.prism.impl.paint.RadialGradientContext.isSimpleFocus, com.sun.prism.impl.paint.RadialGradientContext.isNonCyclic, com.sun.prism.impl.paint.RadialGradientContext.centerX, com.sun.prism.impl.paint.RadialGradientContext.centerY, com.sun.prism.impl.paint.RadialGradientContext.focusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.impl.paint.RadialGradientContext.simpleNonCyclicFillRaster, com.sun.prism.impl.paint.RadialGradientContext.cyclicCircularGradientFillRaster
        // Доступ к полям: com.sun.prism.impl.paint.RadialGradientContext.isSimpleFocus, com.sun.prism.impl.paint.RadialGradientContext.isNonCyclic, com.sun.prism.impl.paint.RadialGradientContext.isSimpleLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void simpleNonCyclicFillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 207
        // Числовые константы: 2048.0
        // Доступ к полям: com.sun.prism.impl.paint.RadialGradientContext.a00, com.sun.prism.impl.paint.RadialGradientContext.a01, com.sun.prism.impl.paint.RadialGradientContext.constA, com.sun.prism.impl.paint.RadialGradientContext.a10, com.sun.prism.impl.paint.RadialGradientContext.a11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cyclicCircularGradientFillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 297
        // Числовые константы: -2.0, -2.0, 4.0, 2.0
        // Вызовы методов: java.lang.Math.sqrt, com.sun.prism.impl.paint.RadialGradientContext.indexIntoGradientsArrays и другие...
        // Доступ к полям: com.sun.prism.impl.paint.RadialGradientContext.radiusSq, com.sun.prism.impl.paint.RadialGradientContext.centerX, com.sun.prism.impl.paint.RadialGradientContext.centerY, com.sun.prism.impl.paint.RadialGradientContext.a00, com.sun.prism.impl.paint.RadialGradientContext.a01
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
