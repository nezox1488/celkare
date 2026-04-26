package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$4.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Streams$4 extends java.util.Spliterators$AbstractSpliterator {

    // ========== ПОЛЯ ==========
    long index;
    final java.util.PrimitiveIterator$OfLong val$fromIterator;
    final com.google.common.collect.Streams$LongFunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$4(long arg0, int arg1, java.util.PrimitiveIterator$OfLong arg2, com.google.common.collect.Streams$LongFunctionWithIndex arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Spliterators$AbstractSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$4.val$fromIterator, com.google.common.collect.Streams$4.val$function, com.google.common.collect.Streams$4.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.PrimitiveIterator$OfLong.hasNext, java.util.PrimitiveIterator$OfLong.nextLong, com.google.common.collect.Streams$LongFunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$4.val$fromIterator, com.google.common.collect.Streams$4.val$function, com.google.common.collect.Streams$4.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
