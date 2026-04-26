package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture$Waiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractFuture$Waiter {

    // ========== ПОЛЯ ==========
    static final com.google.common.util.concurrent.AbstractFuture$Waiter TOMBSTONE;
    volatile java.lang.Thread thread;
    volatile com.google.common.util.concurrent.AbstractFuture$Waiter next;

    // ========== МЕТОДЫ ==========

    AbstractFuture$Waiter(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractFuture$Waiter() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.AbstractFuture.access$200, java.lang.Thread.currentThread, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.putThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setNext(com.google.common.util.concurrent.AbstractFuture$Waiter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.access$200, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.putNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void unpark() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.locks.LockSupport.unpark
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Waiter.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
