package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/ConsoleAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ConsoleAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PLUGIN_NAME = "Console";
    private static final java.lang.String JANSI_CLASS = "org.fusesource.jansi.WindowsAnsiOutputStream";
    private static org.apache.logging.log4j.core.appender.ConsoleAppender$ConsoleManagerFactory factory;
    private static final org.apache.logging.log4j.core.appender.ConsoleAppender$Target DEFAULT_TARGET;
    private static final java.util.concurrent.atomic.AtomicInteger COUNT;
    private final org.apache.logging.log4j.core.appender.ConsoleAppender$Target target;

    // ========== МЕТОДЫ ==========

    private ConsoleAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.OutputStreamManager arg3, boolean arg4, org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.ConsoleAppender createAppender(org.apache.logging.log4j.core.Layout arg0, org.apache.logging.log4j.core.Filter arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) {
        // Байткод инструкций: 43
        // Строковые константы: "No name provided for ConsoleAp..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.core.appender.ConsoleAppender$Target.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.LOGGER, org.apache.logging.log4j.core.appender.ConsoleAppender.DEFAULT_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.ConsoleAppender createAppender(org.apache.logging.log4j.core.Layout arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg2, java.lang.String arg3, boolean arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 45
        // Строковые константы: "No name provided for ConsoleAp...", "Cannot use both follow and dir..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout, org.apache.logging.log4j.core.appender.ConsoleAppender.getManager, org.apache.logging.log4j.core.appender.ConsoleAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.LOGGER, org.apache.logging.log4j.core.appender.ConsoleAppender$Target.SYSTEM_OUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.ConsoleAppender createDefaultAppenderForLayout(org.apache.logging.log4j.core.Layout arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "DefaultConsole-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.incrementAndGet, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.appender.ConsoleAppender.getDefaultManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.COUNT, org.apache.logging.log4j.core.appender.ConsoleAppender.DEFAULT_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.ConsoleAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender$Builder.<init>, org.apache.logging.log4j.core.appender.ConsoleAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.OutputStreamManager getDefaultManager(org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg0, boolean arg1, boolean arg2, org.apache.logging.log4j.core.Layout arg3) {
        // Байткод инструкций: 36
        // Строковые константы: "-"
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender.getOutputStream, java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.ConsoleAppender$Target.name, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.COUNT, org.apache.logging.log4j.core.appender.ConsoleAppender.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.OutputStreamManager getManager(org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg0, boolean arg1, boolean arg2, org.apache.logging.log4j.core.Layout arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender.getOutputStream, java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.ConsoleAppender$Target.name, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.OutputStream getOutputStream(boolean arg0, boolean arg1, org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg2) {
        // Байткод инструкций: 140
        // Строковые константы: "Unsupported default encoding ", "log4j.skipJansi", "org.fusesource.jansi.WindowsAn..." и еще 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, java.nio.charset.Charset.name, java.io.FileOutputStream.<init>, org.apache.logging.log4j.core.appender.ConsoleAppender$SystemOutStream.<init>, java.io.PrintStream.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender$Target.SYSTEM_OUT, java.io.FileDescriptor.out, java.lang.System.out, java.io.FileDescriptor.err, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.ConsoleAppender$Target getTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.appender.ConsoleAppender$Target access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.ConsoleAppender.DEFAULT_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.appender.OutputStreamManager access$300(org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg0, boolean arg1, boolean arg2, org.apache.logging.log4j.core.Layout arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ConsoleAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.OutputStreamManager arg3, boolean arg4, org.apache.logging.log4j.core.appender.ConsoleAppender$Target arg5, org.apache.logging.log4j.core.appender.ConsoleAppender$1 arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.ConsoleAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
