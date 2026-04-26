package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/DefaultErrorHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultErrorHandler implements org.apache.logging.log4j.core.ErrorHandler {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final int MAX_EXCEPTIONS = 3;
    private static final long EXCEPTION_INTERVAL;
    private int exceptionCount;
    private long lastException;
    private final org.apache.logging.log4j.core.Appender appender;

    // ========== МЕТОДЫ ==========

    public DefaultErrorHandler(org.apache.logging.log4j.core.Appender arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.nanoTime
        // Доступ к полям: org.apache.logging.log4j.core.appender.DefaultErrorHandler.exceptionCount, org.apache.logging.log4j.core.appender.DefaultErrorHandler.EXCEPTION_INTERVAL, org.apache.logging.log4j.core.appender.DefaultErrorHandler.lastException, org.apache.logging.log4j.core.appender.DefaultErrorHandler.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.System.nanoTime, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.DefaultErrorHandler.lastException, org.apache.logging.log4j.core.appender.DefaultErrorHandler.EXCEPTION_INTERVAL, org.apache.logging.log4j.core.appender.DefaultErrorHandler.exceptionCount, org.apache.logging.log4j.core.appender.DefaultErrorHandler.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.System.nanoTime, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.Appender.ignoreExceptions, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.DefaultErrorHandler.lastException, org.apache.logging.log4j.core.appender.DefaultErrorHandler.EXCEPTION_INTERVAL, org.apache.logging.log4j.core.appender.DefaultErrorHandler.exceptionCount, org.apache.logging.log4j.core.appender.DefaultErrorHandler.LOGGER, org.apache.logging.log4j.core.appender.DefaultErrorHandler.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.System.nanoTime, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.Appender.ignoreExceptions, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.DefaultErrorHandler.lastException, org.apache.logging.log4j.core.appender.DefaultErrorHandler.EXCEPTION_INTERVAL, org.apache.logging.log4j.core.appender.DefaultErrorHandler.exceptionCount, org.apache.logging.log4j.core.appender.DefaultErrorHandler.LOGGER, org.apache.logging.log4j.core.appender.DefaultErrorHandler.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Appender getAppender() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.DefaultErrorHandler.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
