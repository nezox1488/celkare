package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ConsumingQueueIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ConsumingQueueIterator extends com.google.common.collect.AbstractIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Queue queue;

    // ========== МЕТОДЫ ==========

    ConsumingQueueIterator(java.lang.Object[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractIterator.<init>, java.util.ArrayDeque.<init>, java.util.Collections.addAll
        // Доступ к полям: com.google.common.collect.ConsumingQueueIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ConsumingQueueIterator(java.util.Queue arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractIterator.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ConsumingQueueIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object computeNext() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Queue.isEmpty, com.google.common.collect.ConsumingQueueIterator.endOfData, java.util.Queue.remove
        // Доступ к полям: com.google.common.collect.ConsumingQueueIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
