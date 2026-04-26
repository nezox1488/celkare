package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/Log4J2Logger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Log4J2Logger extends org.apache.logging.log4j.spi.ExtendedLoggerWrapper implements io.netty.util.internal.logging.InternalLogger {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5485418394879791397;
    private static final java.lang.String EXCEPTION_MESSAGE = "Unexpected exception:";

    // ========== МЕТОДЫ ==========

    Log4J2Logger(org.apache.logging.log4j.Logger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.Logger.getName, org.apache.logging.log4j.Logger.getMessageFactory, org.apache.logging.log4j.spi.ExtendedLoggerWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void trace(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.log
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.log
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.log
        // Доступ к полям: org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.log
        // Доступ к полям: org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.log
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled(io.netty.util.internal.logging.InternalLogLevel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.Log4J2Logger.toLevel, io.netty.util.internal.logging.Log4J2Logger.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.Level toLevel(io.netty.util.internal.logging.InternalLogLevel arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, java.lang.Error.<init>
        // Доступ к полям: io.netty.util.internal.logging.Log4J2Logger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel, org.apache.logging.log4j.Level.INFO, org.apache.logging.log4j.Level.DEBUG, org.apache.logging.log4j.Level.WARN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
