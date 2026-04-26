package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Closer$LoggingSuppressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Closer$LoggingSuppressor implements com.google.common.io.Closer$Suppressor {

    // ========== ПОЛЯ ==========
    static final com.google.common.io.Closer$LoggingSuppressor INSTANCE;

    // ========== МЕТОДЫ ==========

    Closer$LoggingSuppressor() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void suppress(java.io.Closeable arg0, java.lang.Throwable arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 13
        // Строковые константы: "Suppressing exception thrown w..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.io.Closeables.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
