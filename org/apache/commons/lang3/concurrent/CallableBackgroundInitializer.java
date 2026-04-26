package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/CallableBackgroundInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CallableBackgroundInitializer extends org.apache.commons.lang3.concurrent.BackgroundInitializer {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.Callable callable;

    // ========== МЕТОДЫ ==========

    public CallableBackgroundInitializer(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.<init>, org.apache.commons.lang3.concurrent.CallableBackgroundInitializer.checkCallable
        // Доступ к полям: org.apache.commons.lang3.concurrent.CallableBackgroundInitializer.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CallableBackgroundInitializer(java.util.concurrent.Callable arg0, java.util.concurrent.ExecutorService arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.<init>, org.apache.commons.lang3.concurrent.CallableBackgroundInitializer.checkCallable
        // Доступ к полям: org.apache.commons.lang3.concurrent.CallableBackgroundInitializer.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object initialize() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Callable.call
        // Доступ к полям: org.apache.commons.lang3.concurrent.CallableBackgroundInitializer.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkCallable(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Callable must not be null!"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
