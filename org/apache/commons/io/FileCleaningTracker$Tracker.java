package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileCleaningTracker$Tracker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FileCleaningTracker$Tracker extends java.lang.ref.PhantomReference {

    // ========== ПОЛЯ ==========
    private final java.lang.String path;
    private final org.apache.commons.io.FileDeleteStrategy deleteStrategy;

    // ========== МЕТОДЫ ==========

    FileCleaningTracker$Tracker(java.lang.String arg0, org.apache.commons.io.FileDeleteStrategy arg1, java.lang.Object arg2, java.lang.ref.ReferenceQueue arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ref.PhantomReference.<init>
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker$Tracker.path, org.apache.commons.io.FileDeleteStrategy.NORMAL, org.apache.commons.io.FileCleaningTracker$Tracker.deleteStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker$Tracker.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean delete() {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.FileDeleteStrategy.deleteQuietly
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker$Tracker.deleteStrategy, org.apache.commons.io.FileCleaningTracker$Tracker.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
