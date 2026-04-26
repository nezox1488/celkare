package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Closeables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Closeables {

    // ========== ПОЛЯ ==========
    static final java.util.logging.Logger logger;

    // ========== МЕТОДЫ ==========

    private Closeables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void close(java.io.Closeable arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "IOException thrown while closi..."
        // Вызовы методов: java.io.Closeable.close, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.io.Closeables.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.InputStream arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.Closeables.close, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.Reader arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.Closeables.close, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
