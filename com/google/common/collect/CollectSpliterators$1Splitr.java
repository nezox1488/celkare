package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectSpliterators$1Splitr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CollectSpliterators$1Splitr implements java.util.Spliterator, java.util.function.Consumer {

    // ========== ПОЛЯ ==========
    java.lang.Object holder;
    final java.util.Spliterator val$fromSpliterator;
    final java.util.function.Predicate val$predicate;

    // ========== МЕТОДЫ ==========

    CollectSpliterators$1Splitr(java.util.Spliterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1Splitr.val$predicate, com.google.common.collect.CollectSpliterators$1Splitr.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Spliterator.tryAdvance, java.util.function.Predicate.test, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1Splitr.val$predicate, com.google.common.collect.CollectSpliterators$1Splitr.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Spliterator.trySplit, com.google.common.collect.CollectSpliterators.filter
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1Splitr.val$predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 6
        // Числовые константы: 2
        // Вызовы методов: java.util.Spliterator.estimateSize
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Spliterator.getComparator
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int characteristics() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Spliterator.characteristics
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1Splitr.val$fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
