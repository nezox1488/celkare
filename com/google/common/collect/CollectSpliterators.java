package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectSpliterators.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CollectSpliterators {

    // ========== МЕТОДЫ ==========

    private CollectSpliterators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Spliterator indexed(int arg0, int arg1, java.util.function.IntFunction arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.CollectSpliterators.indexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Spliterator indexed(int arg0, int arg1, java.util.function.IntFunction arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.stream.IntStream.range, java.util.stream.IntStream.mapToObj, java.util.stream.Stream.spliterator, com.google.common.collect.CollectSpliterators$1WithCharacteristics.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Spliterator map(java.util.Spliterator arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectSpliterators$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Spliterator filter(java.util.Spliterator arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectSpliterators$1Splitr.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Spliterator flatMap(java.util.Spliterator arg0, java.util.function.Function arg1, int arg2, long arg3) {
        // Байткод инструкций: 37
        // Строковые константы: "flatMap does not support SUBSI...", "flatMap does not support SORTE..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
