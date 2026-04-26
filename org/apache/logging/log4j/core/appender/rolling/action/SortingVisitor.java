package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/SortingVisitor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SortingVisitor extends java.nio.file.SimpleFileVisitor {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.PathSorter sorter;
    private final java.util.List collected;

    // ========== МЕТОДЫ ==========

    public SortingVisitor(org.apache.logging.log4j.core.appender.rolling.action.PathSorter arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "sorter"
        // Вызовы методов: java.nio.file.SimpleFileVisitor.<init>, java.util.ArrayList.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.collected, org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.sorter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.file.FileVisitResult visitFile(java.nio.file.Path arg0, java.nio.file.attribute.BasicFileAttributes arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes.<init>, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.collected, java.nio.file.FileVisitResult.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getSortedPaths() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Collections.sort
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.collected, org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.sorter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.file.FileVisitResult visitFile(java.lang.Object arg0, java.nio.file.attribute.BasicFileAttributes arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.SortingVisitor.visitFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
