package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectSpliterators$1WithCharacteristics.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CollectSpliterators$1WithCharacteristics implements java.util.Spliterator {

    // ========== ПОЛЯ ==========
    private final java.util.Spliterator delegate;
    final int val$extraCharacteristics;
    final java.util.Comparator val$comparator;

    // ========== МЕТОДЫ ==========

    CollectSpliterators$1WithCharacteristics(java.util.Spliterator arg0, int arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$extraCharacteristics, com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$comparator, com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Spliterator.tryAdvance
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Spliterator.forEachRemaining
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Spliterator.trySplit, com.google.common.collect.CollectSpliterators$1WithCharacteristics.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate, com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$extraCharacteristics, com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Spliterator.estimateSize
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Spliterator.characteristics
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.delegate, com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$extraCharacteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.CollectSpliterators$1WithCharacteristics.hasCharacteristics, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1WithCharacteristics.val$comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
