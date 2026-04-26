package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/Dispatcher$LegacyAsyncDispatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Dispatcher$LegacyAsyncDispatcher extends com.google.common.eventbus.Dispatcher {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentLinkedQueue queue;

    // ========== МЕТОДЫ ==========

    private Dispatcher$LegacyAsyncDispatcher() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.eventbus.Dispatcher.<init>, com.google.common.collect.Queues.newConcurrentLinkedQueue
        // Доступ к полям: com.google.common.eventbus.Dispatcher$LegacyAsyncDispatcher.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispatch(java.lang.Object arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.eventbus.Dispatcher$LegacyAsyncDispatcher$EventWithSubscriber.<init>, java.util.concurrent.ConcurrentLinkedQueue.add
        // Доступ к полям: com.google.common.eventbus.Dispatcher$LegacyAsyncDispatcher.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Dispatcher$LegacyAsyncDispatcher(com.google.common.eventbus.Dispatcher$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.eventbus.Dispatcher$LegacyAsyncDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
