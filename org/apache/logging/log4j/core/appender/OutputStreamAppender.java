package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/OutputStreamAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class OutputStreamAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.core.appender.OutputStreamAppender$OutputStreamManagerFactory factory;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.OutputStreamAppender createAppender(org.apache.logging.log4j.core.Layout arg0, org.apache.logging.log4j.core.Filter arg1, java.io.OutputStream arg2, java.lang.String arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 25
        // Строковые константы: "No name provided for OutputStr..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout, org.apache.logging.log4j.core.appender.OutputStreamAppender.getManager, org.apache.logging.log4j.core.appender.OutputStreamAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.OutputStreamManager getManager(java.io.OutputStream arg0, boolean arg1, org.apache.logging.log4j.core.Layout arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "@"
        // Вызовы методов: org.apache.logging.log4j.core.util.CloseShieldOutputStream.<init>, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamAppender.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.OutputStreamAppender$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamAppender$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private OutputStreamAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.OutputStreamManager arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.core.appender.OutputStreamManager access$000(java.io.OutputStream arg0, boolean arg1, org.apache.logging.log4j.core.Layout arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamAppender.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    OutputStreamAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.OutputStreamManager arg3, boolean arg4, org.apache.logging.log4j.core.appender.OutputStreamAppender$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
