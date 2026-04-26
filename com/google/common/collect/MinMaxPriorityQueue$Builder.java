package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MinMaxPriorityQueue$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MinMaxPriorityQueue$Builder {

    // ========== ПОЛЯ ==========
    private static final int UNSET_EXPECTED_SIZE = -1;
    private final java.util.Comparator comparator;
    private int expectedSize;
    private int maximumSize;

    // ========== МЕТОДЫ ==========

    private MinMaxPriorityQueue$Builder(java.util.Comparator arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.expectedSize, com.google.common.collect.MinMaxPriorityQueue$Builder.maximumSize, com.google.common.collect.MinMaxPriorityQueue$Builder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.MinMaxPriorityQueue$Builder expectedSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.expectedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MinMaxPriorityQueue$Builder maximumSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MinMaxPriorityQueue create() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.emptySet, com.google.common.collect.MinMaxPriorityQueue$Builder.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MinMaxPriorityQueue create(java.lang.Iterable arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.initialQueueSize, com.google.common.collect.MinMaxPriorityQueue.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.expectedSize, com.google.common.collect.MinMaxPriorityQueue$Builder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Ordering ordering() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.from
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MinMaxPriorityQueue$Builder(java.util.Comparator arg0, com.google.common.collect.MinMaxPriorityQueue$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.Ordering access$200(com.google.common.collect.MinMaxPriorityQueue$Builder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Builder.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(com.google.common.collect.MinMaxPriorityQueue$Builder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Builder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
