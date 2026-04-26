package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/CommonsCompressAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CommonsCompressAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private static final int BUF_SIZE = 8102;
    private final java.lang.String name;
    private final java.io.File source;
    private final java.io.File destination;
    private final boolean deleteSource;

    // ========== МЕТОДЫ ==========

    public CommonsCompressAction(java.lang.String arg0, java.io.File arg1, java.io.File arg2, boolean arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "source", "destination"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.name, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.name, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean execute(java.lang.String arg0, java.io.File arg1, java.io.File arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 193
        // Строковые константы: "Starting {} compression of {}", "Finished {} compression of {}", "Deleted {}" и еще 2
        // Вызовы методов: java.io.File.exists, java.io.File.getPath, org.apache.logging.log4j.Logger.debug, java.io.FileInputStream.<init>, org.apache.commons.compress.compressors.CompressorStreamFactory.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void reportException(java.lang.Exception arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Exception during ", " compression of '", "'."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.toString, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.name, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 25
        // Строковые константы: " to ", ", deleteSource="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDeleteSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CommonsCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
