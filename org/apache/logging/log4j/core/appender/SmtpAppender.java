package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/SmtpAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class SmtpAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_SIZE = 512;
    private final org.apache.logging.log4j.core.net.SmtpManager manager;

    // ========== МЕТОДЫ ==========

    private SmtpAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2, org.apache.logging.log4j.core.net.SmtpManager arg3, boolean arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.SmtpAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.SmtpAppender createAppender(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, java.lang.String arg9, java.lang.String arg10, java.lang.String arg11, java.lang.String arg12, java.lang.String arg13, java.lang.String arg14, org.apache.logging.log4j.core.Layout arg15, org.apache.logging.log4j.core.Filter arg16, java.lang.String arg17) {
        // Байткод инструкций: 83
        // Строковые константы: "No name provided for SmtpAppen..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.core.appender.AbstractAppender.parseInt, java.lang.Boolean.parseBoolean, java.lang.Integer.parseInt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.SmtpAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFiltered(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.isFiltered, org.apache.logging.log4j.core.net.SmtpManager.add
        // Доступ к полям: org.apache.logging.log4j.core.appender.SmtpAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SmtpAppender.getLayout, org.apache.logging.log4j.core.net.SmtpManager.sendEvents
        // Доступ к полям: org.apache.logging.log4j.core.appender.SmtpAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
