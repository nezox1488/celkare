package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/PathSortByModificationTime.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PathSortByModificationTime implements org.apache.logging.log4j.core.appender.rolling.action.PathSorter, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final boolean recentFirst;
    private final int multiplier;

    // ========== МЕТОДЫ ==========

    public PathSortByModificationTime(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.recentFirst, org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.PathSorter createSorter(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRecentFirst() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.recentFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compare(org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes arg0, org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes.getAttributes, java.nio.file.attribute.BasicFileAttributes.lastModifiedTime, java.nio.file.attribute.FileTime.toMillis, java.lang.Long.signum, org.apache.logging.log4j.core.appender.rolling.action.PathWithAttributes.getPath
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathSortByModificationTime.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
