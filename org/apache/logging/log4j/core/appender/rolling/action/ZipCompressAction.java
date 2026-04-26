package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/ZipCompressAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ZipCompressAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private static final int BUF_SIZE = 8102;
    private final java.io.File source;
    private final java.io.File destination;
    private final boolean deleteSource;
    private final int level;

    // ========== МЕТОДЫ ==========

    public ZipCompressAction(java.io.File arg0, java.io.File arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "source", "destination"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.deleteSource, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.deleteSource, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean execute(java.io.File arg0, java.io.File arg1, boolean arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 176
        // Строковые константы: "Unable to delete "
        // Вызовы методов: java.io.File.exists, java.io.FileInputStream.<init>, java.io.FileOutputStream.<init>, java.util.zip.ZipOutputStream.<init>, java.util.zip.ZipOutputStream.setLevel и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void reportException(java.lang.Exception arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Exception during compression o...", "'."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.toString, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 30
        // Строковые константы: " to ", ", level=", ", deleteSource="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.source, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.destination, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.level, org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDeleteSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.deleteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ZipCompressAction.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
