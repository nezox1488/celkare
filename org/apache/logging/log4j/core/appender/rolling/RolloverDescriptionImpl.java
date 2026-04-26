package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RolloverDescriptionImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RolloverDescriptionImpl implements org.apache.logging.log4j.core.appender.rolling.RolloverDescription {

    // ========== ПОЛЯ ==========
    private final java.lang.String activeFileName;
    private final boolean append;
    private final org.apache.logging.log4j.core.appender.rolling.action.Action synchronous;
    private final org.apache.logging.log4j.core.appender.rolling.action.Action asynchronous;

    // ========== МЕТОДЫ ==========

    public RolloverDescriptionImpl(java.lang.String arg0, boolean arg1, org.apache.logging.log4j.core.appender.rolling.action.Action arg2, org.apache.logging.log4j.core.appender.rolling.action.Action arg3) {
        // Байткод инструкций: 19
        // Строковые константы: "activeFileName"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.append, org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.activeFileName, org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.synchronous, org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.asynchronous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getActiveFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.activeFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getAppend() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.rolling.action.Action getSynchronous() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.synchronous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.action.Action getAsynchronous() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverDescriptionImpl.asynchronous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
