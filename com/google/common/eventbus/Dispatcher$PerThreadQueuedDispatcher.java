package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/Dispatcher$PerThreadQueuedDispatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Dispatcher$PerThreadQueuedDispatcher extends com.google.common.eventbus.Dispatcher {

    // ========== ПОЛЯ ==========
    private final java.lang.ThreadLocal queue;
    private final java.lang.ThreadLocal dispatching;

    // ========== МЕТОДЫ ==========

    private Dispatcher$PerThreadQueuedDispatcher() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.eventbus.Dispatcher.<init>, com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$1.<init>, com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$2.<init>
        // Доступ к полям: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.queue, com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.dispatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispatch(java.lang.Object arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.ThreadLocal.get, com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$Event.<init>, java.util.Queue.offer, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.queue, com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.dispatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Dispatcher$PerThreadQueuedDispatcher(com.google.common.eventbus.Dispatcher$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
