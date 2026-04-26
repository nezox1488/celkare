package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/Log4JLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Log4JLogger extends io.netty.util.internal.logging.AbstractInternalLogger {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2851357342488183058;
    final transient org.apache.log4j.Logger logger;
    static final java.lang.String FQCN;
    final boolean traceCapable;

    // ========== МЕТОДЫ ==========

    Log4JLogger(org.apache.log4j.Logger arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.log4j.Logger.getName, io.netty.util.internal.logging.AbstractInternalLogger.<init>, io.netty.util.internal.logging.Log4JLogger.isTraceCapable
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.traceCapable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isTraceCapable() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.log4j.Logger.isTraceEnabled
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.log4j.Logger.isTraceEnabled, org.apache.log4j.Logger.isDebugEnabled
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.traceCapable, io.netty.util.internal.logging.Log4JLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, io.netty.util.internal.logging.Log4JLogger.traceCapable, org.apache.log4j.Level.TRACE, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.internal.logging.Log4JLogger.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, io.netty.util.internal.logging.Log4JLogger.traceCapable, org.apache.log4j.Level.TRACE, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.util.internal.logging.Log4JLogger.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, io.netty.util.internal.logging.Log4JLogger.traceCapable, org.apache.log4j.Level.TRACE, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.internal.logging.Log4JLogger.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, io.netty.util.internal.logging.Log4JLogger.traceCapable, org.apache.log4j.Level.TRACE, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, io.netty.util.internal.logging.Log4JLogger.traceCapable, org.apache.log4j.Level.TRACE, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.log4j.Logger.isDebugEnabled
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void debug(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.log4j.Logger.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.log4j.Logger.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.log4j.Logger.isInfoEnabled
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void info(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.log4j.Logger.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.log4j.Logger.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void warn(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.WARN, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.WARN, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.WARN, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.ERROR, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.ERROR, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.log4j.Logger.isEnabledFor, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, org.apache.log4j.Level.ERROR, io.netty.util.internal.logging.Log4JLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.log4j.Logger.log
        // Доступ к полям: io.netty.util.internal.logging.Log4JLogger.logger, io.netty.util.internal.logging.Log4JLogger.FQCN, org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
