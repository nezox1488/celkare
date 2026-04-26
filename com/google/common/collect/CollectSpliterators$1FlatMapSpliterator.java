package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectSpliterators$1FlatMapSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CollectSpliterators$1FlatMapSpliterator implements java.util.Spliterator {

    // ========== ПОЛЯ ==========
    java.util.Spliterator prefix;
    final java.util.Spliterator from;
    final int characteristics;
    long estimatedSize;
    final java.util.function.Function val$function;

    // ========== МЕТОДЫ ==========

    CollectSpliterators$1FlatMapSpliterator(java.util.Spliterator arg0, java.util.Spliterator arg1, int arg2, long arg3, java.util.function.Function arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.val$function, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.from, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.characteristics, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimatedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.util.Spliterator.tryAdvance
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimatedSize, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.from, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Spliterator.forEachRemaining
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.from, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.val$function, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimatedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 60
        // Числовые константы: 9223372036854775807, 2
        // Вызовы методов: java.util.Spliterator.trySplit, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimateSize, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.<init> и другие...
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.from, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.characteristics, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimatedSize, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Spliterator.estimateSize, java.lang.Math.max
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix, com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.estimatedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$forEachRemaining$1(java.util.function.Function arg0, java.util.function.Consumer arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.apply, java.util.Spliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$tryAdvance$0(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.apply
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1FlatMapSpliterator.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
