package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/ConsoleAppender$Target.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum ConsoleAppender$Target extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.appender.ConsoleAppender$Target SYSTEM_OUT;
    public static final org.apache.logging.log4j.core.appender.ConsoleAppender$Target SYSTEM_ERR;
    private static final org.apache.logging.log4j.core.appender.ConsoleAppender$Target[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.ConsoleAppender$Target[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.appender.ConsoleAppender$Target;.clone
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender$Target.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.ConsoleAppender$Target valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ConsoleAppender$Target(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.nio.charset.Charset getDefaultCharset();

    protected java.nio.charset.Charset getCharset(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getSystemProperties, org.apache.logging.log4j.util.PropertiesUtil.<init>, org.apache.logging.log4j.util.PropertiesUtil.getCharsetProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ConsoleAppender$Target(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.appender.ConsoleAppender$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender$Target.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
