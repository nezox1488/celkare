package com.sun.prism.impl.paint;

// Декомпилировано с демаппингом из: com/sun/prism/impl/paint/MultipleGradientContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class MultipleGradientContext {

    // ========== ПОЛЯ ==========
    protected int cycleMethod;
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
    protected static final int GRADIENT_SIZE = 256;
    protected static final int GRADIENT_SIZE_INDEX = 255;
    private static final int MAX_GRADIENT_ARRAY_SIZE = 5000;

    // ========== МЕТОДЫ ==========

    protected MultipleGradientContext(com.sun.prism.paint.Gradient arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float[] arg2, com.sun.prism.paint.Color[] arg3, int arg4) {
        // Байткод инструкций: 60
        // Строковые константы: "Transform cannot be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, com.sun.javafx.geom.transform.BaseTransform.createInverse, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.impl.paint.MultipleGradientContext.a00, com.sun.prism.impl.paint.MultipleGradientContext.a10, com.sun.prism.impl.paint.MultipleGradientContext.a01, com.sun.prism.impl.paint.MultipleGradientContext.a11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateLookupData(com.sun.prism.paint.Color[] arg0) {
        // Байткод инструкций: 116
        // Числовые константы: -16777216, 256.0, 5000.0
        // Вызовы методов: java.lang.Float.isFinite, com.sun.prism.impl.paint.MultipleGradientContext.calculateSingleArrayGradient, com.sun.prism.impl.paint.MultipleGradientContext.calculateMultipleArrayGradient и другие...
        // Доступ к полям: com.sun.prism.impl.paint.MultipleGradientContext.fractions, com.sun.prism.impl.paint.MultipleGradientContext.normalizedIntervals, com.sun.prism.impl.paint.MultipleGradientContext.transparencyTest, com.sun.prism.impl.paint.MultipleGradientContext.gradients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateSingleArrayGradient(com.sun.prism.paint.Color[] arg0, float arg1) {
        // Байткод инструкций: 130
        // Числовые константы: 255.0
        // Вызовы методов: com.sun.prism.paint.Color.getIntArgbPre, com.sun.prism.impl.paint.MultipleGradientContext.interpolate, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.prism.impl.paint.MultipleGradientContext.isSimpleLookup, com.sun.prism.impl.paint.MultipleGradientContext.gradients, com.sun.prism.impl.paint.MultipleGradientContext.normalizedIntervals, com.sun.prism.impl.paint.MultipleGradientContext.transparencyTest, com.sun.prism.impl.paint.MultipleGradientContext.gradient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateMultipleArrayGradient(com.sun.prism.paint.Color[] arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.prism.paint.Color.getIntArgbPre, com.sun.prism.impl.paint.MultipleGradientContext.interpolate и другие...
        // Доступ к полям: com.sun.prism.impl.paint.MultipleGradientContext.isSimpleLookup, com.sun.prism.impl.paint.MultipleGradientContext.gradients, com.sun.prism.impl.paint.MultipleGradientContext.transparencyTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void interpolate(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 133
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int indexIntoGradientsArrays(float arg0) {
        // Байткод инструкций: 150
        // Числовые константы: 255.0
        // Доступ к полям: com.sun.prism.impl.paint.MultipleGradientContext.cycleMethod, com.sun.prism.impl.paint.MultipleGradientContext.isSimpleLookup, com.sun.prism.impl.paint.MultipleGradientContext.gradient, com.sun.prism.impl.paint.MultipleGradientContext.fastGradientArraySize, com.sun.prism.impl.paint.MultipleGradientContext.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract void fillRaster(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

}
