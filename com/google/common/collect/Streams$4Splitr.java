package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams$4Splitr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Streams$4Splitr extends com.google.common.collect.Streams$MapWithIndexSpliterator implements java.util.function.DoubleConsumer, java.util.Spliterator {

    // ========== ПОЛЯ ==========
    double holder;
    final com.google.common.collect.Streams$DoubleFunctionWithIndex val$function;

    // ========== МЕТОДЫ ==========

    Streams$4Splitr(java.util.Spliterator$OfDouble arg0, long arg1, com.google.common.collect.Streams$DoubleFunctionWithIndex arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Streams$MapWithIndexSpliterator.<init>
        // Доступ к полям: com.google.common.collect.Streams$4Splitr.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.Streams$4Splitr.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Spliterator$OfDouble.tryAdvance, com.google.common.collect.Streams$DoubleFunctionWithIndex.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Streams$4Splitr.fromSpliterator, com.google.common.collect.Streams$4Splitr.val$function, com.google.common.collect.Streams$4Splitr.holder, com.google.common.collect.Streams$4Splitr.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.Streams$4Splitr createSplit(java.util.Spliterator$OfDouble arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Streams$4Splitr.<init>
        // Доступ к полям: com.google.common.collect.Streams$4Splitr.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Streams$MapWithIndexSpliterator createSplit(java.util.Spliterator arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Streams$4Splitr.createSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
