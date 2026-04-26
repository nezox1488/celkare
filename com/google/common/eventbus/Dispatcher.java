package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/Dispatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Dispatcher {

    // ========== МЕТОДЫ ==========

    Dispatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.eventbus.Dispatcher perThreadDispatchQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.eventbus.Dispatcher legacyAsync() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.eventbus.Dispatcher$LegacyAsyncDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.eventbus.Dispatcher immediate() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.eventbus.Dispatcher$ImmediateDispatcher.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void dispatch(java.lang.Object arg0, java.util.Iterator arg1);

}
