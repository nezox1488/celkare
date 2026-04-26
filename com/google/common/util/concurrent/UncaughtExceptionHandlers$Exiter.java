package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/UncaughtExceptionHandlers$Exiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class UncaughtExceptionHandlers$Exiter implements java.lang.Thread$UncaughtExceptionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private final java.lang.Runtime runtime;

    // ========== МЕТОДЫ ==========

    UncaughtExceptionHandlers$Exiter(java.lang.Runtime arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.UncaughtExceptionHandlers$Exiter.runtime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uncaughtException(java.lang.Thread arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Caught an exception in %s.  Sh..."
        // Вызовы методов: java.lang.String.format, java.util.logging.Logger.log, java.lang.Runtime.exit, java.lang.Throwable.getMessage, java.io.PrintStream.println
        // Доступ к полям: com.google.common.util.concurrent.UncaughtExceptionHandlers$Exiter.logger, java.util.logging.Level.SEVERE, java.util.Locale.ROOT, com.google.common.util.concurrent.UncaughtExceptionHandlers$Exiter.runtime, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
