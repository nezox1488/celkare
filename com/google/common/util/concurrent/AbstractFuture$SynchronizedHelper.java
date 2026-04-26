package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture$SynchronizedHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractFuture$SynchronizedHelper extends com.google.common.util.concurrent.AbstractFuture$AtomicHelper {

    // ========== МЕТОДЫ ==========

    private AbstractFuture$SynchronizedHelper() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putThread(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Waiter.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putNext(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Waiter.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean casWaiters(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1, com.google.common.util.concurrent.AbstractFuture$Waiter arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.access$700, com.google.common.util.concurrent.AbstractFuture.access$702
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casListeners(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Listener arg1, com.google.common.util.concurrent.AbstractFuture$Listener arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.access$800, com.google.common.util.concurrent.AbstractFuture.access$802
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casValue(com.google.common.util.concurrent.AbstractFuture arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.access$300, com.google.common.util.concurrent.AbstractFuture.access$302
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    AbstractFuture$SynchronizedHelper(com.google.common.util.concurrent.AbstractFuture$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$SynchronizedHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
