package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/PathSimplifier.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PathSimplifier implements com.sun.marlin.DPathConsumer2D {

    // ========== ПОЛЯ ==========
    private static final double PIX_THRESHOLD;
    private static final double SQUARE_TOLERANCE;
    private com.sun.marlin.DPathConsumer2D delegate;
    private double field133;
    private double field134;
    private boolean skipped;
    private double field175;
    private double field82;

    // ========== МЕТОДЫ ==========

    PathSimplifier() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.PathSimplifier init(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.marlin.PathSimplifier.delegate, com.sun.marlin.PathSimplifier.skipped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void finishPath() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.marlin.PathSimplifier._lineTo
        // Доступ к полям: com.sun.marlin.PathSimplifier.skipped, com.sun.marlin.PathSimplifier.sx, com.sun.marlin.PathSimplifier.sy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.PathSimplifier.finishPath, com.sun.marlin.DPathConsumer2D.pathDone
        // Доступ к полям: com.sun.marlin.PathSimplifier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.PathSimplifier.finishPath, com.sun.marlin.DPathConsumer2D.closePath
        // Доступ к полям: com.sun.marlin.PathSimplifier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.marlin.PathSimplifier.finishPath, com.sun.marlin.DPathConsumer2D.moveTo
        // Доступ к полям: com.sun.marlin.PathSimplifier.delegate, com.sun.marlin.PathSimplifier.cx, com.sun.marlin.PathSimplifier.cy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.marlin.PathSimplifier._lineTo
        // Доступ к полям: com.sun.marlin.PathSimplifier.cx, com.sun.marlin.PathSimplifier.cy, com.sun.marlin.PathSimplifier.SQUARE_TOLERANCE, com.sun.marlin.PathSimplifier.skipped, com.sun.marlin.PathSimplifier.sx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _lineTo(double arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo
        // Доступ к полям: com.sun.marlin.PathSimplifier.delegate, com.sun.marlin.PathSimplifier.cx, com.sun.marlin.PathSimplifier.cy, com.sun.marlin.PathSimplifier.skipped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 68
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // Доступ к полям: com.sun.marlin.PathSimplifier.cx, com.sun.marlin.PathSimplifier.cy, com.sun.marlin.PathSimplifier.SQUARE_TOLERANCE, com.sun.marlin.PathSimplifier.skipped, com.sun.marlin.PathSimplifier.sx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.curveTo и другие...
        // Доступ к полям: com.sun.marlin.PathSimplifier.cx, com.sun.marlin.PathSimplifier.cy, com.sun.marlin.PathSimplifier.SQUARE_TOLERANCE, com.sun.marlin.PathSimplifier.skipped, com.sun.marlin.PathSimplifier.sx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
