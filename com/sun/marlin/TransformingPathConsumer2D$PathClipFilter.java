package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/TransformingPathConsumer2D$PathClipFilter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class TransformingPathConsumer2D$PathClipFilter implements com.sun.marlin.DPathConsumer2D {

    // ========== ПОЛЯ ==========
    private com.sun.marlin.DPathConsumer2D out;
    private final double[] clipRect;
    private final double[] corners;
    private boolean init_corners;
    private final com.sun.marlin.Helpers$IndexStack stack;
    private int cOutCode;
    private int gOutCode;
    private boolean outside;
    private double sx0;
    private double sy0;
    private double cx0;
    private double cy0;
    private double cox0;
    private double coy0;
    private boolean subdivide;
    private final com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter curveSplitter;

    // ========== МЕТОДЫ ==========

    TransformingPathConsumer2D$PathClipFilter(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.Helpers$IndexStack.<init> и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.corners, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.init_corners, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.gOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.marlin.TransformingPathConsumer2D$PathClipFilter init(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.init
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.out, com.sun.marlin.MarlinConst.DO_CLIP_SUBDIVIDER, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.curveSplitter, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.init_corners, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.gOutCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void dispose() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.marlin.Helpers$IndexStack.dispose
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishPath() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finish, com.sun.marlin.Helpers$IndexStack.reset
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.gOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finish() {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.marlin.Helpers$IndexStack.isEmpty, com.sun.marlin.Helpers$IndexStack.pullAll, com.sun.marlin.DPathConsumer2D.lineTo и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.stack, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.init_corners, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.corners, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finishPath, com.sun.marlin.DPathConsumer2D.pathDone, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.dispose
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finishPath, com.sun.marlin.DPathConsumer2D.closePath, com.sun.marlin.Helpers.outcode
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.out, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.sx0, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.sy0, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finishPath, com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.Helpers.outcode
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.out, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cx0, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 115
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitLine, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clip, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finish, com.sun.marlin.DPathConsumer2D.lineTo и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.subdivide, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.curveSplitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clip(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.marlin.Helpers$IndexStack.push и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 147
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitCurve, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clip, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finish, com.sun.marlin.DPathConsumer2D.curveTo и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.subdivide, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.curveSplitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 131
        // Вызовы методов: com.sun.marlin.Helpers.outcode, com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter.splitQuad, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clip, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.finish, com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.cOutCode, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.clipRect, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.subdivide, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.outside, com.sun.marlin.TransformingPathConsumer2D$PathClipFilter.curveSplitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
