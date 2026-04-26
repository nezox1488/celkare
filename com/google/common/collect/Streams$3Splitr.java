package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$3Splitr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Streams$3Splitr extends com.google.common.collect.Streams$MapWithIndexSpliterator implements java.util.function.LongConsumer, java.util.Spliterator {

    // ========== ПОЛЯ ==========
    long holder;
    final com.google.common.collect.Streams$LongFunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$3Splitr(java.util.Spliterator$OfLong arg0, long arg1, com.google.common.collect.Streams$LongFunctionWithIndex arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Streams$MapWithIndexSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$3Splitr.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.Streams$3Splitr.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Spliterator$OfLong.tryAdvance, com.google.common.collect.Streams$LongFunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$3Splitr.fromSpliterator, com.google.common.collect.Streams$3Splitr.val$function, com.google.common.collect.Streams$3Splitr.holder, com.google.common.collect.Streams$3Splitr.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.Streams$3Splitr createSplit(java.util.Spliterator$OfLong arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Streams$3Splitr.<init>
        // Доступ к полям: com.google.common.collect.Streams$3Splitr.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Streams$MapWithIndexSpliterator createSplit(java.util.Spliterator arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Streams$3Splitr.createSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
