package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/FileRenameAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FileRenameAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private final java.io.File source;
    private final java.io.File destination;
    private final boolean renameEmptyFiles;

    // ========== МЕТОДЫ ==========

    public FileRenameAction(java.io.File arg0, java.io.File arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.source, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.destination, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.source, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.destination, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.File getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRenameEmptyFiles() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean execute(java.io.File arg0, java.io.File arg1, boolean arg2) {
        // Байткод инструкций: 222
        // Строковые константы: "Unable to create directory {}", "Renamed file {} to {} with Fil...", "Unable to move file {} to {}: ..." и еще 8
        // Вызовы методов: java.io.File.length, java.io.File.getParentFile, java.io.File.exists, java.io.File.mkdirs, java.io.File.getAbsolutePath и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.LOGGER, java.nio.file.StandardCopyOption.ATOMIC_MOVE, java.nio.file.StandardCopyOption.REPLACE_EXISTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 25
        // Строковые константы: " to ", ", renameEmptyFiles="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.source, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.destination, org.apache.logging.log4j.core.appender.rolling.action.FileRenameAction.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
