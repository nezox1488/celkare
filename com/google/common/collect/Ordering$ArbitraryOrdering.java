package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Ordering$ArbitraryOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Ordering$ArbitraryOrdering extends com.google.common.collect.Ordering {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicInteger counter;
    private final java.util.concurrent.ConcurrentMap uids;

    // ========== МЕТОДЫ ==========

    Ordering$ArbitraryOrdering() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Ordering.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, com.google.common.collect.MapMaker.<init>, com.google.common.collect.Platform.tryWeakKeys, com.google.common.collect.MapMaker.makeMap
        // Доступ к полям: com.google.common.collect.Ordering$ArbitraryOrdering.counter, com.google.common.collect.Ordering$ArbitraryOrdering.uids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Integer getUid(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: com.google.common.collect.Ordering$ArbitraryOrdering.uids, com.google.common.collect.Ordering$ArbitraryOrdering.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.collect.Ordering$ArbitraryOrdering.identityHashCode, com.google.common.collect.Ordering$ArbitraryOrdering.getUid, java.lang.Integer.compareTo, java.lang.AssertionError.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Ordering.arbitrary()"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int identityHashCode(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
