package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/AtomicSafeInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AtomicSafeInitializer implements org.apache.commons.lang3.concurrent.ConcurrentInitializer {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicReference factory;
    private final java.util.concurrent.atomic.AtomicReference reference;

    // ========== МЕТОДЫ ==========

    public AtomicSafeInitializer() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.AtomicSafeInitializer.factory, org.apache.commons.lang3.concurrent.AtomicSafeInitializer.reference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object get() throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, java.util.concurrent.atomic.AtomicReference.compareAndSet, org.apache.commons.lang3.concurrent.AtomicSafeInitializer.initialize, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: org.apache.commons.lang3.concurrent.AtomicSafeInitializer.reference, org.apache.commons.lang3.concurrent.AtomicSafeInitializer.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object initialize() throws org.apache.commons.lang3.concurrent.ConcurrentException;

}
