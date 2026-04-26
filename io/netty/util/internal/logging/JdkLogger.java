package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/JdkLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JdkLogger extends io.netty.util.internal.logging.AbstractInternalLogger {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1767272577989225979;
    final transient java.util.logging.Logger logger;
    static final java.lang.String SELF;
    static final java.lang.String SUPER;

    // ========== МЕТОДЫ ==========

    JdkLogger(java.util.logging.Logger arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.logging.Logger.getName, io.netty.util.internal.logging.AbstractInternalLogger.<init>
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.logging.Logger.isLoggable
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINEST, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.logging.Logger.isLoggable
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void debug(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.FINE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.logging.Logger.isLoggable
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void info(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.INFO, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.logging.Logger.isLoggable
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void warn(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.WARNING, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.logging.Logger.isLoggable
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.logging.Logger.isLoggable, io.netty.util.internal.logging.JdkLogger.log
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger, java.util.logging.Level.SEVERE, io.netty.util.internal.logging.JdkLogger.SELF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void log(java.lang.String arg0, java.util.logging.Level arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.logging.LogRecord.<init>, io.netty.util.internal.logging.JdkLogger.name, java.util.logging.LogRecord.setLoggerName, java.util.logging.LogRecord.setThrown, io.netty.util.internal.logging.JdkLogger.fillCallerData
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void fillCallerData(java.lang.String arg0, java.util.logging.LogRecord arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Throwable.<init>, java.lang.Throwable.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.String.equals, java.util.logging.LogRecord.setSourceClassName и другие...
        // Доступ к полям: io.netty.util.internal.logging.JdkLogger.SUPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
