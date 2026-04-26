package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Dasher.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Dasher implements com.sun.marlin.DPathConsumer2D, com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    static final int REC_LIMIT = 16;
    static final double CURVE_LEN_ERR;
    static final double MIN_T_INC = 1.52587890625E-5;
    static final double EPS = 1.0E-6;
    static final double MAX_CYCLES = 1.6E7;
    private com.sun.marlin.DPathConsumer2D out;
    private double[] dash;
    private int dashLen;
    private double startPhase;
    private boolean startDashOn;
    private int startIdx;
    private boolean starting;
    private boolean needsMoveTo;
    private int idx;
    private boolean dashOn;
    private double phase;
    private double sx0;
    private double sy0;
    private double cx0;
    private double cy0;
    private final double[] curCurvepts;
    final com.sun.marlin.RendererContext rdrCtx;
    boolean recycleDashes;
    private double[] firstSegmentsBuffer;
    private int firstSegidx;
    final com.sun.marlin.DoubleArrayCache$Reference dashes_ref;
    final com.sun.marlin.DoubleArrayCache$Reference firstSegmentsBuffer_ref;
    private double[] clipRect;
    private int cOutCode;
    private boolean subdivide;
    private final com.sun.marlin.Dasher$LengthIterator field174;
    private final com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter curveSplitter;
    private double cycleLen;
    private boolean outside;
    private double totalSkipLen;

    // ========== МЕТОДЫ ==========

    Dasher(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.Dasher$LengthIterator.<init>, com.sun.marlin.RendererContext.newDirtyDoubleArrayRef
        // Доступ к полям: com.sun.marlin.Dasher.cOutCode, com.sun.marlin.Dasher.DO_CLIP_SUBDIVIDER, com.sun.marlin.Dasher.subdivide, com.sun.marlin.Dasher.li, com.sun.marlin.Dasher.rdrCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.Dasher init(com.sun.marlin.DPathConsumer2D arg0, double[] arg1, int arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 227
        // Числовые константы: 1.6E7, 1.6E7
        // Вызовы методов: com.sun.marlin.FloatMath.floor_int и другие...
        // Доступ к полям: com.sun.marlin.Dasher.out, com.sun.marlin.Dasher.dashOn, com.sun.marlin.Dasher.cycleLen, com.sun.marlin.Dasher.dash, com.sun.marlin.Dasher.dashLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void dispose() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.marlin.DoubleArrayCache$Reference.putArray
        // Доступ к полям: com.sun.marlin.Dasher.recycleDashes, com.sun.marlin.Dasher.dashes_ref, com.sun.marlin.Dasher.dash, com.sun.marlin.Dasher.firstSegmentsBuffer_ref, com.sun.marlin.Dasher.firstSegmentsBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] copyDashArray(float[] arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.DoubleArrayCache$Reference.getArray
        // Доступ к полям: com.sun.marlin.Dasher.dashes_ref, com.sun.marlin.DoubleArrayCache$Reference.initial, com.sun.marlin.Dasher.DO_STATS, com.sun.marlin.Dasher.rdrCtx, com.sun.marlin.RendererContext.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.Dasher.emitFirstSegments, com.sun.marlin.Helpers.outcode и другие...
        // Доступ к полям: com.sun.marlin.Dasher.firstSegidx, com.sun.marlin.Dasher.out, com.sun.marlin.Dasher.sx0, com.sun.marlin.Dasher.sy0, com.sun.marlin.Dasher.needsMoveTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitSeg(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo, com.sun.marlin.DPathConsumer2D.curveTo, com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // Доступ к полям: com.sun.marlin.Dasher.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitFirstSegments() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.marlin.Dasher.emitSeg
        // Доступ к полям: com.sun.marlin.Dasher.firstSegmentsBuffer, com.sun.marlin.Dasher.firstSegidx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void goTo(double[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.marlin.Dasher.goTo_starting, com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.Dasher.emitSeg и другие...
        // Доступ к полям: com.sun.marlin.Dasher.starting, com.sun.marlin.Dasher.needsMoveTo, com.sun.marlin.Dasher.out, com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void goTo_starting(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.DoubleArrayCache$Reference.widenArray, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.marlin.Dasher.firstSegidx, com.sun.marlin.Dasher.firstSegmentsBuffer, com.sun.marlin.Dasher.DO_STATS, com.sun.marlin.Dasher.rdrCtx, com.sun.marlin.RendererContext.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitLine, com.sun.marlin.Dasher.skipLineTo, com.sun.marlin.Dasher.skipLen, com.sun.marlin.Dasher._lineTo и другие...
        // Доступ к полям: com.sun.marlin.Dasher.cOutCode, com.sun.marlin.Dasher.clipRect, com.sun.marlin.Dasher.subdivide, com.sun.marlin.Dasher.curveSplitter, com.sun.marlin.Dasher.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _lineTo(double arg0, double arg1) {
        // Байткод инструкций: 163
        // Числовые константы: 1.0E-6, 1.0E-6
        // Вызовы методов: java.lang.Math.sqrt, com.sun.marlin.Dasher.goTo, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0, com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.dash, com.sun.marlin.Dasher.dashLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipLineTo(double arg0, double arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Math.sqrt
        // Доступ к полям: com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0, com.sun.marlin.Dasher.outside, com.sun.marlin.Dasher.totalSkipLen, com.sun.marlin.Dasher.needsMoveTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void skipLen() {
        // Байткод инструкций: 147
        // Числовые константы: 2, 1.0E-6, 1.0E-6
        // Вызовы методов: java.lang.Math.floor, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.marlin.Dasher.totalSkipLen, com.sun.marlin.Dasher.dash, com.sun.marlin.Dasher.dashLen, com.sun.marlin.Dasher.idx, com.sun.marlin.Dasher.dashOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void somethingTo(int arg0) {
        // Байткод инструкций: 150
        // Числовые константы: 1.0E-6
        // Вызовы методов: com.sun.marlin.Dasher.pointCurve, com.sun.marlin.Dasher$LengthIterator.initializeIterationOnCurve, com.sun.marlin.Dasher$LengthIterator.next, com.sun.marlin.Helpers.subdivideAt, com.sun.marlin.Dasher.goTo и другие...
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.li, com.sun.marlin.Dasher.dash, com.sun.marlin.Dasher.dashLen, com.sun.marlin.Dasher.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipSomethingTo(int arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.marlin.Dasher.pointCurve, com.sun.marlin.Dasher$LengthIterator.initializeIterationOnCurve, com.sun.marlin.Dasher$LengthIterator.totalLength
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.li, com.sun.marlin.Dasher.outside, com.sun.marlin.Dasher.totalSkipLen, com.sun.marlin.Dasher.needsMoveTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean pointCurve(double[] arg0, int arg1) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 109
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitCurve, com.sun.marlin.Dasher.skipCurveTo, com.sun.marlin.Dasher.skipLen, com.sun.marlin.Dasher._curveTo и другие...
        // Доступ к полям: com.sun.marlin.Dasher.cOutCode, com.sun.marlin.Dasher.clipRect, com.sun.marlin.Dasher.subdivide, com.sun.marlin.Dasher.curveSplitter, com.sun.marlin.Dasher.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$CurveBasicMonotonizer.curve, java.lang.System.arraycopy, com.sun.marlin.Dasher.somethingTo
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.rdrCtx, com.sun.marlin.RendererContext.monotonizer, com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipCurveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.marlin.Dasher.skipSomethingTo
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitQuad, com.sun.marlin.Dasher.skipQuadTo, com.sun.marlin.Dasher.skipLen, com.sun.marlin.Dasher._quadTo и другие...
        // Доступ к полям: com.sun.marlin.Dasher.cOutCode, com.sun.marlin.Dasher.clipRect, com.sun.marlin.Dasher.subdivide, com.sun.marlin.Dasher.curveSplitter, com.sun.marlin.Dasher.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$CurveBasicMonotonizer.quad, java.lang.System.arraycopy, com.sun.marlin.Dasher.somethingTo
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.rdrCtx, com.sun.marlin.RendererContext.monotonizer, com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipQuadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.marlin.Dasher.skipSomethingTo
        // Доступ к полям: com.sun.marlin.Dasher.curCurvepts, com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.marlin.Dasher.lineTo, com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.Dasher.emitFirstSegments, com.sun.marlin.Dasher.moveTo
        // Доступ к полям: com.sun.marlin.Dasher.cx0, com.sun.marlin.Dasher.sx0, com.sun.marlin.Dasher.cy0, com.sun.marlin.Dasher.sy0, com.sun.marlin.Dasher.firstSegidx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.Dasher.emitFirstSegments, com.sun.marlin.DPathConsumer2D.pathDone, com.sun.marlin.Dasher.dispose
        // Доступ к полям: com.sun.marlin.Dasher.firstSegidx, com.sun.marlin.Dasher.out, com.sun.marlin.Dasher.sx0, com.sun.marlin.Dasher.sy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
