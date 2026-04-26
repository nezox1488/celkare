package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture$AtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractFuture$AtomicHelper {

    // ========== МЕТОДЫ ==========

    private AbstractFuture$AtomicHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void putThread(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, java.lang.Thread arg1);

    abstract void putNext(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1);

    abstract boolean casWaiters(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1, com.google.common.util.concurrent.AbstractFuture$Waiter arg2);

    abstract boolean casListeners(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Listener arg1, com.google.common.util.concurrent.AbstractFuture$Listener arg2);

    abstract boolean casValue(com.google.common.util.concurrent.AbstractFuture arg0, java.lang.Object arg1, java.lang.Object arg2);

    AbstractFuture$AtomicHelper(com.google.common.util.concurrent.AbstractFuture$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
