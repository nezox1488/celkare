package com.viaversion.viaversion.velocity.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/util/LoggerWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LoggerWrapper extends java.util.logging.Logger {

    // ========== ПОЛЯ ==========
    private final org.slf4j.Logger base;

    // ========== МЕТОДЫ ==========

    public LoggerWrapper(org.slf4j.Logger arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "logger"
        // Вызовы методов: java.util.logging.Logger.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.util.LoggerWrapper.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.LogRecord arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.logging.LogRecord.getLevel, java.util.logging.LogRecord.getMessage, com.viaversion.viaversion.velocity.util.LoggerWrapper.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: org.slf4j.Logger.debug, org.slf4j.Logger.warn, org.slf4j.Logger.error, org.slf4j.Logger.info, org.slf4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viaversion.velocity.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.slf4j.Logger.debug, org.slf4j.Logger.warn, org.slf4j.Logger.error, org.slf4j.Logger.info, org.slf4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viaversion.velocity.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.text.MessageFormat.format, com.viaversion.viaversion.velocity.util.LoggerWrapper.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.slf4j.Logger.debug, org.slf4j.Logger.warn, org.slf4j.Logger.error, org.slf4j.Logger.info, org.slf4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viaversion.velocity.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
