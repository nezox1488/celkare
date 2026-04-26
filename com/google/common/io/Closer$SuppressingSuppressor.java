package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Closer$SuppressingSuppressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Closer$SuppressingSuppressor implements com.google.common.io.Closer$Suppressor {

    // ========== ПОЛЯ ==========
    static final com.google.common.io.Closer$SuppressingSuppressor INSTANCE;
    static final java.lang.reflect.Method addSuppressed;

    // ========== МЕТОДЫ ==========

    Closer$SuppressingSuppressor() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable() {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.io.Closer$SuppressingSuppressor.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.reflect.Method getAddSuppressed() {
        // Байткод инструкций: 16
        // Строковые константы: "addSuppressed"
        // Вызовы методов: java.lang.Class.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void suppress(java.io.Closeable arg0, java.lang.Throwable arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.reflect.Method.invoke, com.google.common.io.Closer$LoggingSuppressor.suppress
        // Доступ к полям: com.google.common.io.Closer$SuppressingSuppressor.addSuppressed, com.google.common.io.Closer$LoggingSuppressor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
