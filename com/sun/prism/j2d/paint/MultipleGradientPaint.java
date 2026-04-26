package com.sun.prism.j2d.paint;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/paint/MultipleGradientPaint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class MultipleGradientPaint implements java.awt.Paint {

    // ========== ПОЛЯ ==========
    final int transparency;
    final float[] fractions;
    final java.awt.Color[] colors;
    final java.awt.geom.AffineTransform gradientTransform;
    final com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod cycleMethod;
    final com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType colorSpace;
    java.awt.image.ColorModel model;
    float[] normalizedIntervals;
    boolean isSimpleLookup;
    java.lang.ref.SoftReference gradients;
    java.lang.ref.SoftReference gradient;
    int fastGradientArraySize;

    // ========== МЕТОДЫ ==========

    MultipleGradientPaint(float[] arg0, java.awt.Color[] arg1, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg2, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType arg3, java.awt.geom.AffineTransform arg4) {
        // Байткод инструкций: 254
        // Строковые константы: "Fractions array cannot be null", "Colors array cannot be null", "Cycle method cannot be null" и еще 4
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy, java.awt.geom.AffineTransform.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.fractions, com.sun.prism.j2d.paint.MultipleGradientPaint.colors, com.sun.prism.j2d.paint.MultipleGradientPaint.colorSpace, com.sun.prism.j2d.paint.MultipleGradientPaint.cycleMethod, com.sun.prism.j2d.paint.MultipleGradientPaint.gradientTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final float[] getFractions() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.awt.Color[] getColors() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod getCycleMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType getColorSpace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.colorSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.awt.geom.AffineTransform getTransform() {
        // Байткод инструкций: 6
        // Вызовы методов: java.awt.geom.AffineTransform.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.gradientTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getTransparency() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint.transparency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
