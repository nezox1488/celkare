package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Flushables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Flushables {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;

    // ========== МЕТОДЫ ==========

    private Flushables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void flush(java.io.Flushable arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "IOException thrown while flush..."
        // Вызовы методов: java.io.Flushable.flush, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.io.Flushables.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void flushQuietly(java.io.Flushable arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "IOException should not have be..."
        // Вызовы методов: com.google.common.io.Flushables.flush, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.io.Flushables.logger, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
