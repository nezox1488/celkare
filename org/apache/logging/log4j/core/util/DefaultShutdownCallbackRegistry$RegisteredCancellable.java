package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/DefaultShutdownCallbackRegistry$RegisteredCancellable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class DefaultShutdownCallbackRegistry$RegisteredCancellable implements org.apache.logging.log4j.core.util.Cancellable {

    // ========== ПОЛЯ ==========
    private final java.lang.ref.Reference hook;
    private java.util.Collection registered;

    // ========== МЕТОДЫ ==========

    DefaultShutdownCallbackRegistry$RegisteredCancellable(java.lang.Runnable arg0, java.util.Collection arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.SoftReference.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.registered, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.hook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancel() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ref.Reference.clear, java.util.Collection.remove
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.hook, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.ref.Reference.get, java.lang.Runnable.run, java.lang.ref.Reference.clear
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.hook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ref.Reference.get, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.hook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
