package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ListenerCallQueue$Callback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ListenerCallQueue$Callback {

    // ========== ПОЛЯ ==========
    private final java.lang.String methodCall;

    // ========== МЕТОДЫ ==========

    ListenerCallQueue$Callback(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue$Callback.methodCall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void call(java.lang.Object arg0);

    void enqueueOn(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.ListenerCallQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$000(com.google.common.util.concurrent.ListenerCallQueue$Callback arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue$Callback.methodCall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
