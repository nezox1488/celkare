package com.viaversion.viabackwards.fabric.util;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/fabric/util/LoggerWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LoggerWrapper extends java.util.logging.Logger {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.Logger base;

    // ========== МЕТОДЫ ==========

    public LoggerWrapper(org.apache.logging.log4j.Logger arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "logger"
        // Вызовы методов: java.util.logging.Logger.<init>
        // Доступ к полям: com.viaversion.viabackwards.fabric.util.LoggerWrapper.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.LogRecord arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.logging.LogRecord.getLevel, java.util.logging.LogRecord.getMessage, com.viaversion.viabackwards.fabric.util.LoggerWrapper.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viabackwards.fabric.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viabackwards.fabric.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.text.MessageFormat.format, com.viaversion.viabackwards.fabric.util.LoggerWrapper.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: java.util.logging.Level.FINE, com.viaversion.viabackwards.fabric.util.LoggerWrapper.base, java.util.logging.Level.WARNING, java.util.logging.Level.SEVERE, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
