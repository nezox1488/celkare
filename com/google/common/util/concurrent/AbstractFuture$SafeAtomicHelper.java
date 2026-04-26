package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture$SafeAtomicHelper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractFuture$SafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture$AtomicHelper {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterThreadUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterNextUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waitersUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater listenersUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater valueUpdater;

    // ========== МЕТОДЫ ==========

    AbstractFuture$SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg0, java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg1, java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waiterThreadUpdater, com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waiterNextUpdater, com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waitersUpdater, com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.listenersUpdater, com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.valueUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putThread(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.lazySet
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waiterThreadUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void putNext(com.google.common.util.concurrent.AbstractFuture$Waiter arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.lazySet
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waiterNextUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean casWaiters(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1, com.google.common.util.concurrent.AbstractFuture$Waiter arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.waitersUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casListeners(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Listener arg1, com.google.common.util.concurrent.AbstractFuture$Listener arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.listenersUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean casValue(com.google.common.util.concurrent.AbstractFuture arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$SafeAtomicHelper.valueUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
