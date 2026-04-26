package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Helpers$IndexStack.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Helpers$IndexStack {

    // ========== ПОЛЯ ==========
    private static final int INITIAL_COUNT;
    private int end;
    private int[] indices;
    private final com.sun.marlin.IntArrayCache$Reference indices_ref;
    private int indicesUseMark;
    private final com.sun.marlin.stats.StatLong stat_idxstack_indices;
    private final com.sun.marlin.stats.Histogram hist_idxstack_indices;
    private final com.sun.marlin.stats.StatLong stat_array_idxstack_indices;

    // ========== МЕТОДЫ ==========

    Helpers$IndexStack(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.Helpers$IndexStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Helpers$IndexStack(com.sun.marlin.RendererContext arg0, com.sun.marlin.stats.StatLong arg1, com.sun.marlin.stats.Histogram arg2, com.sun.marlin.stats.StatLong arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.RendererContext.newDirtyIntArrayRef
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.INITIAL_COUNT, com.sun.marlin.Helpers$IndexStack.indices_ref, com.sun.marlin.IntArrayCache$Reference.initial, com.sun.marlin.Helpers$IndexStack.indices, com.sun.marlin.Helpers$IndexStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispose() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.stats.Histogram.add, com.sun.marlin.IntArrayCache$Reference.putArray
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.end, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$IndexStack.stat_idxstack_indices, com.sun.marlin.Helpers$IndexStack.indicesUseMark, com.sun.marlin.Helpers$IndexStack.hist_idxstack_indices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void push(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.IntArrayCache$Reference.widenArray и другие...
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.indices, com.sun.marlin.Helpers$IndexStack.end, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.Helpers$IndexStack.stat_array_idxstack_indices, com.sun.marlin.Helpers$IndexStack.indices_ref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pullAll(double[] arg0, com.sun.marlin.DPathConsumer2D arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.marlin.DPathConsumer2D.lineTo
        // Доступ к полям: com.sun.marlin.Helpers$IndexStack.end, com.sun.marlin.Helpers$IndexStack.indices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
