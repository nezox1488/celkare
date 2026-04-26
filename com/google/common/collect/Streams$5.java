package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$5.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Streams$5 extends java.util.Spliterators$AbstractSpliterator {

    // ========== ПОЛЯ ==========
    long index;
    final java.util.PrimitiveIterator$OfDouble val$fromIterator;
    final com.google.common.collect.Streams$DoubleFunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$5(long arg0, int arg1, java.util.PrimitiveIterator$OfDouble arg2, com.google.common.collect.Streams$DoubleFunctionWithIndex arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Spliterators$AbstractSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$5.val$fromIterator, com.google.common.collect.Streams$5.val$function, com.google.common.collect.Streams$5.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.PrimitiveIterator$OfDouble.hasNext, java.util.PrimitiveIterator$OfDouble.nextDouble, com.google.common.collect.Streams$DoubleFunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$5.val$fromIterator, com.google.common.collect.Streams$5.val$function, com.google.common.collect.Streams$5.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
