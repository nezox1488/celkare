package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/WriterAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class WriterAppender extends org.apache.logging.log4j.core.appender.AbstractWriterAppender {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.core.appender.WriterAppender$WriterManagerFactory factory;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.WriterAppender createAppender(org.apache.logging.log4j.core.StringLayout arg0, org.apache.logging.log4j.core.Filter arg1, java.io.Writer arg2, java.lang.String arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 25
        // Строковые константы: "No name provided for WriterApp..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout, org.apache.logging.log4j.core.appender.WriterAppender.getManager, org.apache.logging.log4j.core.appender.WriterAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.WriterManager getManager(java.io.Writer arg0, boolean arg1, org.apache.logging.log4j.core.StringLayout arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "@"
        // Вызовы методов: org.apache.logging.log4j.core.util.CloseShieldWriter.<init>, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterAppender.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.WriterAppender$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.WriterAppender$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private WriterAppender(java.lang.String arg0, org.apache.logging.log4j.core.StringLayout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.WriterManager arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractWriterAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.core.appender.WriterManager access$000(java.io.Writer arg0, boolean arg1, org.apache.logging.log4j.core.StringLayout arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.WriterAppender.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    WriterAppender(java.lang.String arg0, org.apache.logging.log4j.core.StringLayout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.WriterManager arg3, boolean arg4, org.apache.logging.log4j.core.appender.WriterAppender$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.WriterAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
