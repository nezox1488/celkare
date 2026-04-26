package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TopKSelector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TopKSelector {

    // ========== ПОЛЯ ==========
    private final int k;
    private final java.util.Comparator comparator;
    private final java.lang.Object[] buffer;
    private int bufferSize;
    private java.lang.Object threshold;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TopKSelector least(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.TopKSelector.least
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TopKSelector greatest(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.TopKSelector.greatest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TopKSelector least(int arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TopKSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TopKSelector greatest(int arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse, com.google.common.collect.TopKSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TopKSelector(java.util.Comparator arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "comparator", "k must be nonnegative, was %s"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.TopKSelector.comparator, com.google.common.collect.TopKSelector.k, com.google.common.collect.TopKSelector.buffer, com.google.common.collect.TopKSelector.bufferSize, com.google.common.collect.TopKSelector.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void offer(java.lang.Object arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TopKSelector.trim и другие...
        // Доступ к полям: com.google.common.collect.TopKSelector.k, com.google.common.collect.TopKSelector.bufferSize, com.google.common.collect.TopKSelector.buffer, com.google.common.collect.TopKSelector.threshold, com.google.common.collect.TopKSelector.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trim() {
        // Байткод инструкций: 117
        // Вызовы методов: com.google.common.math.IntMath.log2, com.google.common.collect.TopKSelector.partition, java.lang.Math.max, java.util.Arrays.sort, java.util.Comparator.compare и другие...
        // Доступ к полям: com.google.common.collect.TopKSelector.k, java.math.RoundingMode.CEILING, com.google.common.collect.TopKSelector.buffer, com.google.common.collect.TopKSelector.comparator, com.google.common.collect.TopKSelector.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int partition(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Comparator.compare, com.google.common.collect.TopKSelector.swap и другие...
        // Доступ к полям: com.google.common.collect.TopKSelector.buffer, com.google.common.collect.TopKSelector.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void swap(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.common.collect.TopKSelector.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.TopKSelector combine(com.google.common.collect.TopKSelector arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.TopKSelector.offer
        // Доступ к полям: com.google.common.collect.TopKSelector.bufferSize, com.google.common.collect.TopKSelector.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void offerAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.TopKSelector.offerAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void offerAll(java.util.Iterator arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.TopKSelector.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List topK() {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Arrays.sort, java.util.Arrays.fill, java.util.Arrays.copyOf, java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: com.google.common.collect.TopKSelector.buffer, com.google.common.collect.TopKSelector.bufferSize, com.google.common.collect.TopKSelector.comparator, com.google.common.collect.TopKSelector.k, com.google.common.collect.TopKSelector.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
