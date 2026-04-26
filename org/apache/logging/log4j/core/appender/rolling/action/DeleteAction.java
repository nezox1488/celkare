package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/DeleteAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DeleteAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.PathSorter pathSorter;
    private final boolean testMode;
    private final org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition scriptCondition;

    // ========== МЕТОДЫ ==========

    DeleteAction(java.lang.String arg0, boolean arg1, int arg2, boolean arg3, org.apache.logging.log4j.core.appender.rolling.action.PathSorter arg4, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg5, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition arg6, org.apache.logging.log4j.core.lookup.StrSubstitutor arg7) {
        // Байткод инструкций: 37
        // Строковые константы: "sorter", "Missing Delete conditions: unc...", "Unconditional Delete not suppo..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.Logger.error, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.testMode, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.pathSorter, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.scriptCondition, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.executeScript, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.scriptCondition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean executeScript() throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Script returned null list (no ..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.callScript, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.deleteSelectedFiles
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.List callScript() throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Sorted paths:"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.getSortedPaths, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.trace, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.getBasePath, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.selectFilesToDelete
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.scriptCondition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void deleteSelectedFiles(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Строковые константы: "Paths the script selected for ...", "Deleting {} (TEST MODE: file n..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.trace, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes.getPath
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void delete(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Строковые константы: "Deleting {}"
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, java.nio.file.Files.deleteIfExists
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute(java.nio.file.FileVisitor arg0) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Sorted paths:", "Error in post-rollover Delete ..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.getSortedPaths, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.trace, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void trace(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.List getSortedPaths() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.<init>, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.execute, org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.getSortedPaths
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.pathSorter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isTestMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.testMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.nio.file.FileVisitor createFileVisitor(java.nio.file.Path arg0, java.util.List arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.testMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.DeleteAction createDeleteAction(java.lang.String arg0, boolean arg1, int arg2, boolean arg3, org.apache.logging.log4j.core.appender.rolling.action.PathSorter arg4, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg5, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition arg6, org.apache.logging.log4j.core.config.Configuration arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.<init>, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.appender.rolling.action.DeleteAction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
