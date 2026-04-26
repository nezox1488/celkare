package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/TransformingPathConsumer2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class TransformingPathConsumer2D {

    // ========== ПОЛЯ ==========
    static final double CLIP_RECT_PADDING = 0.25;
    private final com.sun.marlin.RendererContext rdrCtx;
    private final com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector cpDetector;
    private final com.sun.marlin.TransformingPathConsumer2D$PathClipFilter pathClipper;
    private final com.sun.marlin.TransformingPathConsumer2D$Path2DWrapper wp_Path2DWrapper;
    private final com.sun.marlin.TransformingPathConsumer2D$DeltaScaleFilter dt_DeltaScaleFilter;
    private final com.sun.marlin.TransformingPathConsumer2D$DeltaTransformFilter dt_DeltaTransformFilter;
    private final com.sun.marlin.TransformingPathConsumer2D$DeltaScaleFilter iv_DeltaScaleFilter;
    private final com.sun.marlin.TransformingPathConsumer2D$DeltaTransformFilter iv_DeltaTransformFilter;
    private final com.sun.marlin.TransformingPathConsumer2D$PathTracer tracerInput;
    private final com.sun.marlin.TransformingPathConsumer2D$PathTracer tracerCPDetector;
    private final com.sun.marlin.TransformingPathConsumer2D$PathTracer tracerFiller;
    private final com.sun.marlin.TransformingPathConsumer2D$PathTracer tracerStroker;
    private final com.sun.marlin.TransformingPathConsumer2D$PathTracer tracerDasher;

    // ========== МЕТОДЫ ==========

    TransformingPathConsumer2D(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "[Input]", "ClosedPathDetector", "Filler" и еще 2
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.TransformingPathConsumer2D$Path2DWrapper.<init>, com.sun.marlin.TransformingPathConsumer2D$DeltaScaleFilter.<init>, com.sun.marlin.TransformingPathConsumer2D$DeltaTransformFilter.<init>, com.sun.marlin.TransformingPathConsumer2D$PathTracer.<init> и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.wp_Path2DWrapper, com.sun.marlin.TransformingPathConsumer2D.dt_DeltaScaleFilter, com.sun.marlin.TransformingPathConsumer2D.dt_DeltaTransformFilter, com.sun.marlin.TransformingPathConsumer2D.iv_DeltaScaleFilter, com.sun.marlin.TransformingPathConsumer2D.iv_DeltaTransformFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.DPathConsumer2D wrapPath2D(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$Path2DWrapper.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.wp_Path2DWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D traceInput(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathTracer.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.tracerInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D traceClosedPathDetector(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathTracer.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.tracerCPDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D traceFiller(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathTracer.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.tracerFiller
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D traceStroker(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathTracer.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.tracerStroker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D traceDasher(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathTracer.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.tracerDasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D detectClosedPath(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.cpDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D pathClipper(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.pathClipper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.DPathConsumer2D deltaTransformConsumer(com.sun.marlin.DPathConsumer2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.marlin.TransformingPathConsumer2D.adjustClipScale и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.rdrCtx, com.sun.marlin.RendererContext.doClip, com.sun.marlin.RendererContext.clipRect, com.sun.marlin.RendererContext.clipInvScale, com.sun.marlin.TransformingPathConsumer2D.dt_DeltaScaleFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double adjustClipScale(double[] arg0, double arg1, double arg2) {
        // Байткод инструкций: 97
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Arrays.toString, com.sun.marlin.MarlinUtils.logInfo, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_LOG_CLIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double adjustClipInverseDelta(double[] arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 267
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Arrays.toString, com.sun.marlin.MarlinUtils.logInfo, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_LOG_CLIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.marlin.DPathConsumer2D inverseDeltaTransformConsumer(com.sun.marlin.DPathConsumer2D arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.marlin.TransformingPathConsumer2D$DeltaScaleFilter.init и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D.iv_DeltaScaleFilter, com.sun.marlin.TransformingPathConsumer2D.iv_DeltaTransformFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
