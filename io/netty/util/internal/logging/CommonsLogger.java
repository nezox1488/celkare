package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/CommonsLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CommonsLogger extends io.netty.util.internal.logging.AbstractInternalLogger {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8647838678388394885;
    private final transient org.apache.commons.logging.Log logger;

    // ========== МЕТОДЫ ==========

    CommonsLogger(org.apache.commons.logging.Log arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "logger"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isTraceEnabled
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.Log.trace
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.trace
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.logging.Log.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.trace
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isTraceEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.trace
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.Log.trace
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void debug(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.Log.debug
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.debug
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.debug
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.debug
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.Log.debug
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isInfoEnabled
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void info(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.Log.info
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.info
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.logging.Log.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.info
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isInfoEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.info
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.Log.info
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isWarnEnabled
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void warn(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.Log.warn
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isWarnEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.warn
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.logging.Log.isWarnEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.warn
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isWarnEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.warn
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.Log.warn
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isErrorEnabled
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.Log.error
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isErrorEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.error
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.logging.Log.isErrorEnabled, io.netty.util.internal.logging.MessageFormatter.format, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.error
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.logging.Log.isErrorEnabled, io.netty.util.internal.logging.MessageFormatter.arrayFormat, io.netty.util.internal.logging.FormattingTuple.getMessage, io.netty.util.internal.logging.FormattingTuple.getThrowable, org.apache.commons.logging.Log.error
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.Log.error
        // Доступ к полям: io.netty.util.internal.logging.CommonsLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
