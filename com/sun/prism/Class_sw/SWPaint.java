package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWPaint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWPaint {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.sw.SWContext context;
    private final com.sun.pisces.PiscesRenderer field178;
    private final com.sun.javafx.geom.transform.BaseTransform paintTx;
    private final com.sun.pisces.Transform6 piscesTx;
    private float compositeAlpha;
    private float field179;
    private float field180;
    private float field181;
    private float field182;

    // ========== МЕТОДЫ ==========

    SWPaint(com.sun.prism.sw.SWContext arg0, com.sun.pisces.PiscesRenderer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.pisces.Transform6.<init>
        // Доступ к полям: com.sun.prism.sw.SWPaint.paintTx, com.sun.prism.sw.SWPaint.piscesTx, com.sun.prism.sw.SWPaint.compositeAlpha, com.sun.prism.sw.SWPaint.context, com.sun.prism.sw.SWPaint.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    float getCompositeAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWPaint.compositeAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    void setCompositeAlpha(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWPaint.compositeAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setColor(com.sun.prism.paint.Color arg0, float arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.paint.Color.getRed, com.sun.prism.paint.Color.getGreen, com.sun.prism.paint.Color.getBlue, com.sun.prism.paint.Color.getAlpha
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWPaint.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setPaintFromShape(com.sun.prism.paint.Paint arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Shape arg2, com.sun.javafx.geom.RectBounds arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.sw.SWPaint.computePaintBounds, com.sun.prism.sw.SWPaint.setPaintBeforeDraw
        // Доступ к полям: com.sun.prism.sw.SWPaint.px, com.sun.prism.sw.SWPaint.py, com.sun.prism.sw.SWPaint.pw, com.sun.prism.sw.SWPaint.ph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computePaintBounds(com.sun.prism.paint.Paint arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.RectBounds arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 74
        // Вызовы методов: com.sun.prism.paint.Paint.isProportional, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // Доступ к полям: com.sun.prism.sw.SWPaint.px, com.sun.prism.sw.SWPaint.py, com.sun.prism.sw.SWPaint.pw, com.sun.prism.sw.SWPaint.ph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setPaintBeforeDraw(com.sun.prism.paint.Paint arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 390
        // Строковые константы: "Alpha image is not supported a..."
        // Числовые константы: 65536.0, 65536.0, 65536.0, 65536.0, 0.5 и еще 8
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.ordinal, com.sun.prism.sw.SWPaint.setColor, com.sun.prism.paint.LinearGradient.getX1, com.sun.prism.paint.LinearGradient.getY1 и другие...
        // Доступ к полям: com.sun.prism.sw.SWPaint$1.$SwitchMap$com$sun$prism$paint$Paint$Type, com.sun.prism.sw.SWPaint.compositeAlpha, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWPaint.paintTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int[] getARGB(com.sun.prism.paint.Gradient arg0, float arg1) {
        // Байткод инструкций: 70
        // Числовые константы: 255.0
        // Вызовы методов: com.sun.prism.paint.Gradient.getNumStops, com.sun.prism.paint.Gradient.getStops, java.util.List.get, com.sun.prism.paint.Stop.getColor, com.sun.prism.paint.Color.getAlpha и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int[] getFractions(com.sun.prism.paint.Gradient arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 65536.0
        // Вызовы методов: com.sun.prism.paint.Gradient.getNumStops, com.sun.prism.paint.Gradient.getStops, java.util.List.get, com.sun.prism.paint.Stop.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getPiscesGradientCycleMethod(int arg0) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.pisces.Transform6 computeDrawTexturePaintTransform(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 127
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.setTransform, com.sun.prism.sw.SWPaint.computeScale, java.lang.Math.min, com.sun.javafx.geom.transform.BaseTransform.deriveWithTranslation, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.prism.sw.SWPaint.paintTx, com.sun.prism.sw.SWPaint.piscesTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float computeScale(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 23
        // Числовые константы: 32767.0, 32767.0
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.signum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    com.sun.pisces.Transform6 computeSetTexturePaintTransform(com.sun.prism.paint.Paint arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.RectBounds arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.sw.SWPaint.computePaintBounds, com.sun.prism.sw.SWPaint.computeImagePatternTransform
        // Доступ к полям: com.sun.prism.sw.SWPaint.px, com.sun.prism.sw.SWPaint.py, com.sun.prism.sw.SWPaint.pw, com.sun.prism.sw.SWPaint.ph, com.sun.prism.sw.SWPaint.piscesTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void computeImagePatternTransform(com.sun.prism.paint.ImagePattern arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 113
        // Вызовы методов: com.sun.prism.paint.ImagePattern.getImage, java.io.PrintStream.println, com.sun.prism.paint.ImagePattern.getX, com.sun.prism.paint.ImagePattern.getY, com.sun.prism.paint.ImagePattern.getWidth и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWPaint.paintTx, com.sun.prism.sw.SWPaint.piscesTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
