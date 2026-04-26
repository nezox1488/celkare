package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/AtomicInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AtomicInitializer implements org.apache.commons.lang3.concurrent.ConcurrentInitializer {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicReference reference;

    // ========== МЕТОДЫ ==========

    public AtomicInitializer() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.AtomicInitializer.reference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.commons.lang3.concurrent.AtomicInitializer.initialize, java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.commons.lang3.concurrent.AtomicInitializer.reference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object initialize() throws org.apache.commons.lang3.concurrent.ConcurrentException;

}
