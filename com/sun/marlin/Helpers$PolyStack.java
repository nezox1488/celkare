package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Helpers$PolyStack.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Helpers$PolyStack {

    // ========== ПОЛЯ ==========
    private static final byte TYPE_LINETO = 0;
    private static final byte TYPE_QUADTO = 1;
    private static final byte TYPE_CUBICTO = 2;
    private static final int INITIAL_CURVES_COUNT;
    private static final int INITIAL_TYPES_COUNT;
    double[] curves;
    int end;
    byte[] curveTypes;
    int numCurves;
    final com.sun.marlin.DoubleArrayCache$Reference curves_ref;
    final com.sun.marlin.ByteArrayCache$Reference curveTypes_ref;
    int curveTypesUseMark;
    int curvesUseMark;
    private final com.sun.marlin.stats.StatLong stat_polystack_types;
    private final com.sun.marlin.stats.StatLong stat_polystack_curves;
    private final com.sun.marlin.stats.Histogram hist_polystack_curves;
    private final com.sun.marlin.stats.StatLong stat_array_polystack_curves;
    private final com.sun.marlin.stats.StatLong stat_array_polystack_curveTypes;

    // ========== МЕТОДЫ ==========

    Helpers$PolyStack(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Helpers$PolyStack(com.sun.marlin.RendererContext arg0, com.sun.marlin.stats.StatLong arg1, com.sun.marlin.stats.StatLong arg2, com.sun.marlin.stats.Histogram arg3, com.sun.marlin.stats.StatLong arg4, com.sun.marlin.stats.StatLong arg5) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.RendererContext.newDirtyDoubleArrayRef, com.sun.marlin.RendererContext.newDirtyByteArrayRef и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.INITIAL_CURVES_COUNT, com.sun.marlin.Helpers$PolyStack.curves_ref, com.sun.marlin.DoubleArrayCache$Reference.initial, com.sun.marlin.Helpers$PolyStack.curves, com.sun.marlin.Helpers$PolyStack.INITIAL_TYPES_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispose() {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.stats.Histogram.add, com.sun.marlin.DoubleArrayCache$Reference.putArray, com.sun.marlin.ByteArrayCache$Reference.putArray
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.end, com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$PolyStack.stat_polystack_types, com.sun.marlin.Helpers$PolyStack.curveTypesUseMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureSpace(int arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.DoubleArrayCache$Reference.widenArray, com.sun.marlin.ByteArrayCache$Reference.widenArray и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.curves, com.sun.marlin.Helpers$PolyStack.end, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$PolyStack.stat_array_polystack_curves, com.sun.marlin.Helpers$PolyStack.curves_ref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pushCubic(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.ensureSpace и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.curveTypes, com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.Helpers$PolyStack.curves, com.sun.marlin.Helpers$PolyStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pushQuad(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.ensureSpace
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.curveTypes, com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.Helpers$PolyStack.curves, com.sun.marlin.Helpers$PolyStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pushLine(double arg0, double arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.marlin.Helpers$PolyStack.ensureSpace
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.curveTypes, com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.Helpers$PolyStack.curves, com.sun.marlin.Helpers$PolyStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pullAll(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 127
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo, com.sun.marlin.DPathConsumer2D.curveTo, com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$PolyStack.curveTypesUseMark, com.sun.marlin.Helpers$PolyStack.end, com.sun.marlin.Helpers$PolyStack.curvesUseMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void popAll(com.sun.marlin.DPathConsumer2D arg0) {
        // Байткод инструкций: 125
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo, com.sun.marlin.DPathConsumer2D.curveTo, com.sun.marlin.DPathConsumer2D.quadTo и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$PolyStack.curveTypesUseMark, com.sun.marlin.Helpers$PolyStack.end, com.sun.marlin.Helpers$PolyStack.curvesUseMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 61
        // Строковые константы: ""
        // Вызовы методов: java.util.Arrays.copyOfRange, java.util.Arrays.toString и другие...
        // Доступ к полям: com.sun.marlin.Helpers$PolyStack.numCurves, com.sun.marlin.Helpers$PolyStack.end, com.sun.marlin.Helpers$PolyStack.curveTypes, com.sun.marlin.Helpers$PolyStack.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
