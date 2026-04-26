package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/DeletingVisitor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DeletingVisitor extends java.nio.file.SimpleFileVisitor {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.nio.file.Path basePath;
    private final boolean testMode;
    private final java.util.List pathConditions;

    // ========== МЕТОДЫ ==========

    public DeletingVisitor(java.nio.file.Path arg0, java.util.List arg1, boolean arg2) {
        // Байткод инструкций: 33
        // Строковые константы: "basePath", "pathConditions"
        // Вызовы методов: java.nio.file.SimpleFileVisitor.<init>, java.util.Objects.requireNonNull, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.testMode, org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.basePath, org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.pathConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.file.FileVisitResult visitFile(java.nio.file.Path arg0, java.nio.file.attribute.BasicFileAttributes arg1) throws java.io.IOException {
        // Байткод инструкций: 50
        // Строковые константы: "Not deleting base={}, relative...", "Deleting {} (TEST MODE: file n..."
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.nio.file.Path.relativize, org.apache.logging.log4j.core.appender.rolling.action.PathCondition.accept
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.pathConditions, org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.basePath, org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.LOGGER, java.nio.file.FileVisitResult.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void delete(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Строковые константы: "Deleting {}"
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, java.nio.file.Files.deleteIfExists
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTestMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.testMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.file.FileVisitResult visitFile(java.lang.Object arg0, java.nio.file.attribute.BasicFileAttributes arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.DeletingVisitor.visitFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
