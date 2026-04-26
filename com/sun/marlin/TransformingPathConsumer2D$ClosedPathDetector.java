package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/TransformingPathConsumer2D$ClosedPathDetector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class TransformingPathConsumer2D$ClosedPathDetector implements com.sun.marlin.DPathConsumer2D {

    // ========== ПОЛЯ ==========
    private final com.sun.marlin.RendererContext rdrCtx;
    private final com.sun.marlin.Helpers$PolyStack stack;
    private com.sun.marlin.DPathConsumer2D out;

    // ========== МЕТОДЫ ==========

    TransformingPathConsumer2D$ClosedPathDetector(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.Helpers$PolyStack.<init>
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.rdrCtx, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.stat_cpd_polystack_types, com.sun.marlin.RendererStats.stat_cpd_polystack_curves, com.sun.marlin.RendererStats.hist_cpd_polystack_curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector init(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void dispose() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.dispose
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.finish, com.sun.marlin.DPathConsumer2D.pathDone, com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.dispose
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.finish, com.sun.marlin.DPathConsumer2D.closePath
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.finish, com.sun.marlin.DPathConsumer2D.moveTo
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finish(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pullAll
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.rdrCtx, com.sun.marlin.RendererContext.closedPath, com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.stack, com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushLine
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushCubic
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.pushQuad
        // Доступ к полям: com.sun.marlin.TransformingPathConsumer2D$ClosedPathDetector.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
