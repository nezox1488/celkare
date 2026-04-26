package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Streams$2 extends java.util.Spliterators$AbstractSpliterator {

    // ========== ПОЛЯ ==========
    long index;
    final java.util.Iterator val$fromIterator;
    final com.google.common.collect.Streams$FunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$2(long arg0, int arg1, java.util.Iterator arg2, com.google.common.collect.Streams$FunctionWithIndex arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Spliterators$AbstractSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$2.val$fromIterator, com.google.common.collect.Streams$2.val$function, com.google.common.collect.Streams$2.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Streams$FunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$2.val$fromIterator, com.google.common.collect.Streams$2.val$function, com.google.common.collect.Streams$2.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
