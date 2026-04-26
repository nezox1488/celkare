package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/LazyInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class LazyInitializer implements org.apache.commons.lang3.concurrent.ConcurrentInitializer {

    // ========== ПОЛЯ ==========
    private volatile java.lang.Object object;

    // ========== МЕТОДЫ ==========

    public LazyInitializer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.lang3.concurrent.LazyInitializer.initialize
        // Доступ к полям: org.apache.commons.lang3.concurrent.LazyInitializer.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object initialize() throws org.apache.commons.lang3.concurrent.ConcurrentException;

}
