package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/AbstractInternalLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractInternalLogger implements io.netty.util.internal.logging.InternalLogger, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6382972526573193470;
    private static final java.lang.String EXCEPTION_MESSAGE = "Unexpected exception:";
    private final java.lang.String name;

    // ========== МЕТОДЫ ==========

    protected AbstractInternalLogger(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "name"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEnabled(io.netty.util.internal.logging.InternalLogLevel arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.isTraceEnabled, io.netty.util.internal.logging.AbstractInternalLogger.isDebugEnabled, io.netty.util.internal.logging.AbstractInternalLogger.isInfoEnabled, io.netty.util.internal.logging.AbstractInternalLogger.isWarnEnabled
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.trace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Unexpected exception:"
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.util.internal.logging.InternalLogLevel.ordinal, io.netty.util.internal.logging.AbstractInternalLogger.trace, io.netty.util.internal.logging.AbstractInternalLogger.debug, io.netty.util.internal.logging.AbstractInternalLogger.info, io.netty.util.internal.logging.AbstractInternalLogger.warn
        // Доступ к полям: io.netty.util.internal.logging.AbstractInternalLogger$1.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.logging.AbstractInternalLogger.name, io.netty.util.internal.logging.InternalLoggerFactory.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.util.internal.logging.AbstractInternalLogger.name, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
