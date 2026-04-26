package org.apache.logging.log4j.core.appender.rewrite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rewrite/RewriteAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RewriteAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final java.util.concurrent.ConcurrentMap appenders;
    private final org.apache.logging.log4j.core.appender.rewrite.RewritePolicy rewritePolicy;
    private final org.apache.logging.log4j.core.config.AppenderRef[] appenderRefs;

    // ========== МЕТОДЫ ==========

    private RewriteAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.config.AppenderRef[] arg3, org.apache.logging.log4j.core.appender.rewrite.RewritePolicy arg4, org.apache.logging.log4j.core.config.Configuration arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.appenders, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.config, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.rewritePolicy, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.appenderRefs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 70
        // Строковые константы: "Appender ", " cannot be located. Reference ..."
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderRef.getRef, org.apache.logging.log4j.core.config.Configuration.getAppender, org.apache.logging.log4j.core.appender.AbstractAppender.getFilter, org.apache.logging.log4j.core.config.AppenderRef.getLevel, org.apache.logging.log4j.core.config.AppenderControl.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.appenderRefs, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.config, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.appenders, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rewrite.RewritePolicy.rewrite, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.rewritePolicy, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rewrite.RewriteAppender createAppender(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.config.AppenderRef[] arg2, org.apache.logging.log4j.core.config.Configuration arg3, org.apache.logging.log4j.core.appender.rewrite.RewritePolicy arg4, org.apache.logging.log4j.core.Filter arg5) {
        // Байткод инструкций: 30
        // Строковые константы: "No name provided for RewriteAp...", "No appender references defined..."
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.RewriteAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
