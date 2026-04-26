package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$MapWithIndexSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Streams$MapWithIndexSpliterator implements java.util.Spliterator {

    // ========== ПОЛЯ ==========
    final java.util.Spliterator fromSpliterator;
    long index;

    // ========== МЕТОДЫ ==========

    Streams$MapWithIndexSpliterator(java.util.Spliterator arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.Streams$MapWithIndexSpliterator.fromSpliterator, com.google.common.collect.Streams$MapWithIndexSpliterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.Streams$MapWithIndexSpliterator createSplit(java.util.Spliterator arg0, long arg1);

    public com.google.common.collect.Streams$MapWithIndexSpliterator trySplit() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Spliterator.trySplit, com.google.common.collect.Streams$MapWithIndexSpliterator.createSplit, java.util.Spliterator.getExactSizeIfKnown
        // Доступ к полям: com.google.common.collect.Streams$MapWithIndexSpliterator.fromSpliterator, com.google.common.collect.Streams$MapWithIndexSpliterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Spliterator.estimateSize
        // Доступ к полям: com.google.common.collect.Streams$MapWithIndexSpliterator.fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Spliterator.characteristics
        // Доступ к полям: com.google.common.collect.Streams$MapWithIndexSpliterator.fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Streams$MapWithIndexSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
