package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectSpliterators$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CollectSpliterators$1 implements java.util.Spliterator {

    // ========== ПОЛЯ ==========
    final java.util.Spliterator val$fromSpliterator;
    final java.util.function.Function val$function;

    // ========== МЕТОДЫ ==========

    CollectSpliterators$1(java.util.Spliterator arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Spliterator.tryAdvance
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Spliterator.forEachRemaining
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Spliterator.trySplit, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator, com.google.common.collect.CollectSpliterators$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Spliterator.estimateSize
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Spliterator.characteristics
        // Доступ к полям: com.google.common.collect.CollectSpliterators$1.val$fromSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$forEachRemaining$1(java.util.function.Consumer arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.apply, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$tryAdvance$0(java.util.function.Consumer arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.apply, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
