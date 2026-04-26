package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/TransformingPathConsumer2D$CurveClipSplitter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class TransformingPathConsumer2D$CurveClipSplitter {

    // ========== ПОЛЯ ==========
    static final double LEN_TH;
    static final boolean DO_CHECK_LENGTH;
    private static final boolean TRACE = 0;
    private static final int MAX_N_CURVES = 12;
    private final com.sun.marlin.RendererContext rdrCtx;
    private double minLength;
    final double[] clipRect;
    final double[] clipRectPad;
    private boolean init_clipRectPad;
    final double[] middle;
    private final double[] subdivTs;
    private final com.sun.marlin.Curve curve;

    // ========== МЕТОДЫ ==========

    TransformingPathConsumer2D$CurveClipSplitter(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.clipRectPad, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.init_clipRectPad, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.middle, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.subdivTs, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.rdrCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init() {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.marlin.MarlinUtils.logInfo
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.init_clipRectPad, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.DO_CHECK_LENGTH, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.rdrCtx, com.sun.marlin.RendererContext.clipInvScale, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.LEN_TH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initPaddedClip() {
        // Байткод инструкций: 39
        // Числовые константы: 0.25, 0.25, 0.25, 0.25
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.clipRect, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.clipRectPad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean splitLine(double arg0, double arg1, double arg2, double arg3, int arg4, com.sun.marlin.DPathConsumer2D arg5) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.marlin.Helpers.fastLineLen, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.subdivideAtIntersections
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.DO_CHECK_LENGTH, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.minLength, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.middle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean splitQuad(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, int arg6, com.sun.marlin.DPathConsumer2D arg7) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.marlin.Helpers.fastQuadLen, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.subdivideAtIntersections
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.DO_CHECK_LENGTH, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.minLength, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.middle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean splitCurve(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, int arg8, com.sun.marlin.DPathConsumer2D arg9) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.marlin.Helpers.fastCurvelen, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.subdivideAtIntersections и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.DO_CHECK_LENGTH, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.minLength, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.middle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean subdivideAtIntersections(int arg0, int arg1, com.sun.marlin.DPathConsumer2D arg2) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.initPaddedClip, com.sun.marlin.Helpers.findClipPoints, com.sun.marlin.Helpers.subdivideAt, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.emitCurrent и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.middle, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.subdivTs, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.init_clipRectPad, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.curve, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.clipRectPad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void emitCurrent(int arg0, double[] arg1, int arg2, com.sun.marlin.DPathConsumer2D arg3) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.curveTo, com.sun.marlin.DPathConsumer2D.lineTo, com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
