package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/CollinearSimplifier.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class CollinearSimplifier implements com.sun.marlin.DPathConsumer2D {

    // ========== ПОЛЯ ==========
    static final double EPS = 1.0E-4;
    com.sun.marlin.DPathConsumer2D delegate;
    com.sun.marlin.CollinearSimplifier$SimplifierState state;
    double px1;
    double py1;
    double px2;
    double py2;
    double pslope;

    // ========== МЕТОДЫ ==========

    CollinearSimplifier() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.CollinearSimplifier init(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier$SimplifierState.Empty, com.sun.marlin.CollinearSimplifier.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void pathDone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.CollinearSimplifier.emitStashedLine, com.sun.marlin.DPathConsumer2D.pathDone
        // Доступ к полям: com.sun.marlin.CollinearSimplifier$SimplifierState.Empty, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.CollinearSimplifier.emitStashedLine, com.sun.marlin.DPathConsumer2D.closePath
        // Доступ к полям: com.sun.marlin.CollinearSimplifier$SimplifierState.Empty, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.marlin.CollinearSimplifier.emitStashedLine, com.sun.marlin.DPathConsumer2D.quadTo
        // Доступ к полям: com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier$SimplifierState.PreviousPoint, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.px1, com.sun.marlin.CollinearSimplifier.py1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.marlin.CollinearSimplifier.emitStashedLine, com.sun.marlin.DPathConsumer2D.curveTo
        // Доступ к полям: com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier$SimplifierState.PreviousPoint, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.px1, com.sun.marlin.CollinearSimplifier.py1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.marlin.CollinearSimplifier.emitStashedLine, com.sun.marlin.DPathConsumer2D.moveTo
        // Доступ к полям: com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier$SimplifierState.PreviousPoint, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.px1, com.sun.marlin.CollinearSimplifier.py1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 100
        // Числовые константы: 1.0E-4
        // Вызовы методов: com.sun.marlin.CollinearSimplifier$SimplifierState.ordinal, com.sun.marlin.DPathConsumer2D.lineTo, com.sun.marlin.CollinearSimplifier.getSlope, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.marlin.CollinearSimplifier$1.$SwitchMap$com$sun$marlin$CollinearSimplifier$SimplifierState, com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier$SimplifierState.PreviousPoint, com.sun.marlin.CollinearSimplifier.px1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void emitStashedLine() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo
        // Доступ к полям: com.sun.marlin.CollinearSimplifier.state, com.sun.marlin.CollinearSimplifier$SimplifierState.PreviousLine, com.sun.marlin.CollinearSimplifier.delegate, com.sun.marlin.CollinearSimplifier.px2, com.sun.marlin.CollinearSimplifier.py2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double getSlope(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 25
        // Числовые константы: Infinity, -Infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
