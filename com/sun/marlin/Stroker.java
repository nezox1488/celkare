package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Stroker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Stroker implements com.sun.marlin.DPathConsumer2D, com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    private static final int MOVE_TO = 0;
    private static final int DRAWING_OP_TO = 1;
    private static final int CLOSE = 2;
    private static final double ERR_JOIN;
    private static final double ROUND_JOIN_THRESHOLD;
    private static final double field99;
    private static final double SQRT_2;
    private com.sun.marlin.DPathConsumer2D out;
    private int capStyle;
    private int joinStyle;
    private double lineWidth2;
    private double invHalfLineWidth2Sq;
    private final double[] offset0;
    private final double[] offset1;
    private final double[] offset2;
    private final double[] miter;
    private double miterLimitSq;
    private int prev;
    private double sx0;
    private double sy0;
    private double sdx;
    private double sdy;
    private double cx0;
    private double cy0;
    private double cdx;
    private double cdy;
    private double smx;
    private double smy;
    private double cmx;
    private double cmy;
    private final com.sun.marlin.Helpers$PolyStack reverse;
    private final double[] field176;
    private final double[] field177;
    final com.sun.marlin.RendererContext rdrCtx;
    final com.sun.marlin.Curve curve;
    private double[] clipRect;
    private int cOutCode;
    private int sOutCode;
    private boolean opened;
    private boolean capStart;
    private boolean monotonize;
    private boolean subdivide;
    private final com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter curveSplitter;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Stroker(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.Helpers$PolyStack.<init> и другие...
        // Доступ к полям: com.sun.marlin.Stroker.offset0, com.sun.marlin.Stroker.offset1, com.sun.marlin.Stroker.offset2, com.sun.marlin.Stroker.miter, com.sun.marlin.Stroker.lp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.Stroker init(com.sun.marlin.DPathConsumer2D arg0, double arg1, int arg2, int arg3, double arg4, boolean arg5) {
        // Байткод инструкций: 141
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: java.util.Arrays.toString, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.init и другие...
        // Доступ к полям: com.sun.marlin.Stroker.out, com.sun.marlin.Stroker.lineWidth2, com.sun.marlin.Stroker.invHalfLineWidth2Sq, com.sun.marlin.Stroker.monotonize, com.sun.marlin.Stroker.capStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void disableClipping() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.sOutCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispose() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.dispose
        // Доступ к полям: com.sun.marlin.Stroker.reverse, com.sun.marlin.Stroker.opened, com.sun.marlin.Stroker.capStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void computeOffset(double arg0, double arg1, double arg2, double[] arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isCW(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void mayDrawRoundJoin(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.marlin.Stroker.drawRoundJoin и другие...
        // Доступ к полям: com.sun.marlin.Stroker.ROUND_JOIN_THRESHOLD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawRoundJoin(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.marlin.Stroker.drawBezApproxForArc, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.marlin.Stroker.lineWidth2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawBezApproxForArc(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 89
        // Числовые константы: 0.5, 1.3333333333333333, 0.5, 0.5
        // Вызовы методов: java.lang.Math.sqrt, com.sun.marlin.Stroker.emitCurveTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.invHalfLineWidth2Sq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawRoundCap(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.marlin.Stroker.emitCurveTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.C
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void computeMiter(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double[] arg8) {
        // Байткод инструкций: 57
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeComputeMiter(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double[] arg8) {
        // Байткод инструкций: 80
        // Числовые константы: 2.0, 2.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawMiter(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, boolean arg10) {
        // Байткод инструкций: 117
        // Вызовы методов: com.sun.marlin.Stroker.computeMiter, com.sun.marlin.Stroker.emitLineTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.miter, com.sun.marlin.Stroker.miterLimitSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.marlin.Stroker._moveTo, com.sun.marlin.Helpers.outcode
        // Доступ к полям: com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.sx0, com.sun.marlin.Stroker.sy0, com.sun.marlin.Stroker.sdx, com.sun.marlin.Stroker.sdy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _moveTo(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.marlin.Stroker.finish
        // Доступ к полям: com.sun.marlin.Stroker.prev, com.sun.marlin.Stroker.cx0, com.sun.marlin.Stroker.cy0, com.sun.marlin.Stroker.cdx, com.sun.marlin.Stroker.cdy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.Stroker.lineTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lineTo(double arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 185
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitLine, com.sun.marlin.Stroker._moveTo, com.sun.marlin.Stroker.computeOffset, com.sun.marlin.Stroker.drawJoin и другие...
        // Доступ к полям: com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.subdivide, com.sun.marlin.Stroker.curveSplitter, com.sun.marlin.Stroker.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 178
        // Вызовы методов: com.sun.marlin.Stroker.emitMoveTo, com.sun.marlin.Stroker.finish, com.sun.marlin.Stroker.lineTo, com.sun.marlin.Stroker.drawJoin, com.sun.marlin.Stroker.emitLineTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.prev, com.sun.marlin.Stroker.opened, com.sun.marlin.Stroker.cx0, com.sun.marlin.Stroker.cy0, com.sun.marlin.Stroker.lineWidth2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitReverse() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.popAll
        // Доступ к полям: com.sun.marlin.Stroker.reverse, com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.marlin.Stroker.finish, com.sun.marlin.DPathConsumer2D.pathDone, com.sun.marlin.Stroker.dispose
        // Доступ к полям: com.sun.marlin.Stroker.prev, com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finish(int arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.marlin.Stroker.emitReverse, com.sun.marlin.Stroker.drawRoundCap, com.sun.marlin.Stroker.emitLineTo, com.sun.marlin.Stroker.emitClose и другие...
        // Доступ к полям: com.sun.marlin.Stroker.rdrCtx, com.sun.marlin.RendererContext.closedPath, com.sun.marlin.Stroker.capStyle, com.sun.marlin.Stroker.cx0, com.sun.marlin.Stroker.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitMoveTo(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.moveTo
        // Доступ к полям: com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitLineTo(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo
        // Доступ к полям: com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitLineToRev(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushLine
        // Доступ к полям: com.sun.marlin.Stroker.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitLineTo(double arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.marlin.Stroker.emitLineToRev, com.sun.marlin.Stroker.emitLineTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitQuadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.quadTo
        // Доступ к полям: com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitQuadToRev(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushQuad
        // Доступ к полям: com.sun.marlin.Stroker.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitCurveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.curveTo
        // Доступ к полям: com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitCurveToRev(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushCubic
        // Доступ к полям: com.sun.marlin.Stroker.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitCurveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, boolean arg8) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushCubic, com.sun.marlin.DPathConsumer2D.curveTo
        // Доступ к полям: com.sun.marlin.Stroker.reverse, com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitClose() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.closePath
        // Доступ к полям: com.sun.marlin.Stroker.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawJoin(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, int arg10) {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.marlin.Stroker.emitMoveTo, com.sun.marlin.Stroker.isCW, com.sun.marlin.Stroker.drawMiter, com.sun.marlin.Stroker.mayDrawRoundJoin, com.sun.marlin.Stroker.emitLineTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.prev, com.sun.marlin.Stroker.opened, com.sun.marlin.Stroker.sdx, com.sun.marlin.Stroker.sdy, com.sun.marlin.Stroker.smx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean within(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 28
        // Строковые константы: ""
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.marlin.Helpers.within
        // Доступ к полям: com.sun.marlin.Stroker.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void getLineOffsets(double arg0, double arg1, double arg2, double arg3, double[] arg4, double[] arg5) {
        // Байткод инструкций: 70
        // Вызовы методов: com.sun.marlin.Stroker.computeOffset и другие...
        // Доступ к полям: com.sun.marlin.Stroker.lineWidth2, com.sun.marlin.Stroker.offset0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int computeOffsetCubic(double[] arg0, int arg1, double[] arg2, double[] arg3) {
        // Байткод инструкций: 516
        // Числовые константы: 6.0, 6.0, 4.0, 3.0, 8.0 и еще 10
        // Вызовы методов: java.lang.Math.ulp, com.sun.marlin.Stroker.within, com.sun.marlin.Stroker.getLineOffsets, com.sun.marlin.Helpers.within, com.sun.marlin.Stroker.computeOffset и другие...
        // Доступ к полям: com.sun.marlin.Stroker.lineWidth2, com.sun.marlin.Stroker.offset0, com.sun.marlin.Stroker.offset1, com.sun.marlin.Stroker.offset2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int computeOffsetQuad(double[] arg0, int arg1, double[] arg2, double[] arg3) {
        // Байткод инструкций: 275
        // Числовые константы: 6.0, 6.0, 4.0
        // Вызовы методов: java.lang.Math.ulp, com.sun.marlin.Stroker.within, com.sun.marlin.Stroker.getLineOffsets, com.sun.marlin.Helpers.within, com.sun.marlin.Stroker.computeOffset и другие...
        // Доступ к полям: com.sun.marlin.Stroker.lineWidth2, com.sun.marlin.Stroker.offset0, com.sun.marlin.Stroker.offset1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 102
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitCurve, com.sun.marlin.Stroker._moveTo, com.sun.marlin.Stroker._curveTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.subdivide, com.sun.marlin.Stroker.curveSplitter, com.sun.marlin.Stroker.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, int arg6) {
        // Байткод инструкций: 422
        // Числовые константы: 0.1, 0.1, 0.1, 0.1, 2.0 и еще 1
        // Вызовы методов: com.sun.marlin.Stroker.lineTo, java.lang.Math.abs, java.lang.Math.sqrt, com.sun.marlin.Stroker.computeOffset, com.sun.marlin.Stroker.drawJoin и другие...
        // Доступ к полям: com.sun.marlin.Stroker.cx0, com.sun.marlin.Stroker.cy0, com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.lineWidth2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitQuad, com.sun.marlin.Stroker._moveTo, com.sun.marlin.Stroker._quadTo и другие...
        // Доступ к полям: com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.subdivide, com.sun.marlin.Stroker.curveSplitter, com.sun.marlin.Stroker.cx0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _quadTo(double arg0, double arg1, double arg2, double arg3, int arg4) {
        // Байткод инструкций: 361
        // Числовые константы: 0.1, 0.1, 0.1, 0.1, 2.0 и еще 1
        // Вызовы методов: com.sun.marlin.Stroker.lineTo, java.lang.Math.abs, java.lang.Math.sqrt, com.sun.marlin.Stroker.computeOffset, com.sun.marlin.Stroker.drawJoin и другие...
        // Доступ к полям: com.sun.marlin.Stroker.cx0, com.sun.marlin.Stroker.cy0, com.sun.marlin.Stroker.clipRect, com.sun.marlin.Stroker.cOutCode, com.sun.marlin.Stroker.lineWidth2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
