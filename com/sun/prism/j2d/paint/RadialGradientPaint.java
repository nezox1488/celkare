package com.sun.prism.j2d.paint;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/paint/RadialGradientPaint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RadialGradientPaint extends com.sun.prism.j2d.paint.MultipleGradientPaint {

    // ========== ПОЛЯ ==========
    private final java.awt.geom.Point2D focus;
    private final java.awt.geom.Point2D center;
    private final float radius;

    // ========== МЕТОДЫ ==========

    public RadialGradientPaint(float arg0, float arg1, float arg2, float[] arg3, java.awt.Color[] arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod.NO_CYCLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(java.awt.geom.Point2D arg0, float arg1, float[] arg2, java.awt.Color[] arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod.NO_CYCLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(float arg0, float arg1, float arg2, float[] arg3, java.awt.Color[] arg4, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(java.awt.geom.Point2D arg0, float arg1, float[] arg2, java.awt.Color[] arg3, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(float arg0, float arg1, float arg2, float arg3, float arg4, float[] arg5, java.awt.Color[] arg6, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>, com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(java.awt.geom.Point2D arg0, float arg1, java.awt.geom.Point2D arg2, float[] arg3, java.awt.Color[] arg4, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: java.awt.geom.AffineTransform.<init>, com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType.SRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(java.awt.geom.Point2D arg0, float arg1, java.awt.geom.Point2D arg2, float[] arg3, java.awt.Color[] arg4, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg5, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType arg6, java.awt.geom.AffineTransform arg7) {
        // Байткод инструкций: 55
        // Строковые константы: "Center point must be non-null", "Focus point must be non-null", "Radius must be non-negative"
        // Вызовы методов: com.sun.prism.j2d.paint.MultipleGradientPaint.<init>, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY и другие...
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaint.center, com.sun.prism.j2d.paint.RadialGradientPaint.focus, com.sun.prism.j2d.paint.RadialGradientPaint.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RadialGradientPaint(java.awt.geom.Rectangle2D arg0, float[] arg1, java.awt.Color[] arg2, com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "Gradient bounds must be non-em..."
        // Вызовы методов: java.awt.geom.Rectangle2D.getCenterX, java.awt.geom.Rectangle2D.getCenterY, java.awt.geom.Point2D$Double.<init>, com.sun.prism.j2d.paint.RadialGradientPaint.createGradientTransform, com.sun.prism.j2d.paint.RadialGradientPaint.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType.SRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.awt.geom.AffineTransform createGradientTransform(java.awt.geom.Rectangle2D arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: java.awt.geom.Rectangle2D.getCenterX, java.awt.geom.Rectangle2D.getCenterY, java.awt.geom.AffineTransform.getTranslateInstance, java.awt.geom.Rectangle2D.getWidth, java.awt.geom.Rectangle2D.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.PaintContext createContext(java.awt.image.ColorModel arg0, java.awt.Rectangle arg1, java.awt.geom.Rectangle2D arg2, java.awt.geom.AffineTransform arg3, java.awt.RenderingHints arg4) {
        // Байткод инструкций: 45
        // Вызовы методов: java.awt.geom.AffineTransform.<init>, java.awt.geom.AffineTransform.concatenate, java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, com.sun.prism.j2d.paint.RadialGradientPaintContext.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaint.gradientTransform, com.sun.prism.j2d.paint.RadialGradientPaint.center, com.sun.prism.j2d.paint.RadialGradientPaint.radius, com.sun.prism.j2d.paint.RadialGradientPaint.focus, com.sun.prism.j2d.paint.RadialGradientPaint.fractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getCenterPoint() {
        // Байткод инструкций: 10
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, java.awt.geom.Point2D$Double.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaint.center
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getFocusPoint() {
        // Байткод инструкций: 10
        // Вызовы методов: java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, java.awt.geom.Point2D$Double.<init>
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaint.focus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.paint.RadialGradientPaint.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
