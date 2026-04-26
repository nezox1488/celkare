package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/Dispatcher$ImmediateDispatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Dispatcher$ImmediateDispatcher extends com.google.common.eventbus.Dispatcher {

    // ========== ПОЛЯ ==========
    private static final com.google.common.eventbus.Dispatcher$ImmediateDispatcher INSTANCE;

    // ========== МЕТОДЫ ==========

    private Dispatcher$ImmediateDispatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.eventbus.Dispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispatch(java.lang.Object arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.eventbus.Subscriber.dispatchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.eventbus.Dispatcher$ImmediateDispatcher access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.eventbus.Dispatcher$ImmediateDispatcher.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
