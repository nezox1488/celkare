package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Streams$3 extends java.util.Spliterators$AbstractSpliterator {

    // ========== ПОЛЯ ==========
    long index;
    final java.util.PrimitiveIterator$OfInt val$fromIterator;
    final com.google.common.collect.Streams$IntFunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$3(long arg0, int arg1, java.util.PrimitiveIterator$OfInt arg2, com.google.common.collect.Streams$IntFunctionWithIndex arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Spliterators$AbstractSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$3.val$fromIterator, com.google.common.collect.Streams$3.val$function, com.google.common.collect.Streams$3.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.PrimitiveIterator$OfInt.hasNext, java.util.PrimitiveIterator$OfInt.nextInt, com.google.common.collect.Streams$IntFunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$3.val$fromIterator, com.google.common.collect.Streams$3.val$function, com.google.common.collect.Streams$3.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
