package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/ExtendedStackTraceElementMixIn.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class ExtendedStackTraceElementMixIn implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public ExtendedStackTraceElementMixIn(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3, boolean arg4, java.lang.String arg5, java.lang.String arg6) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String getClassName();

    public abstract boolean getExact();

    public abstract org.apache.logging.log4j.core.impl.ExtendedClassInfo getExtraClassInfo();

    public abstract java.lang.String getFileName();

    public abstract int getLineNumber();

    public abstract java.lang.String getLocation();

    public abstract java.lang.String getMethodName();

    abstract java.lang.StackTraceElement getStackTraceElement();

    public abstract java.lang.String getVersion();

    public abstract boolean isNativeMethod();

}
