package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileCleaningTracker$Reaper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FileCleaningTracker$Reaper extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    final org.apache.commons.io.FileCleaningTracker this$0;

    // ========== МЕТОДЫ ==========

    FileCleaningTracker$Reaper(org.apache.commons.io.FileCleaningTracker arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "File Reaper"
        // Вызовы методов: java.lang.Thread.<init>, org.apache.commons.io.FileCleaningTracker$Reaper.setPriority, org.apache.commons.io.FileCleaningTracker$Reaper.setDaemon
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker$Reaper.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Collection.size, java.lang.ref.ReferenceQueue.remove, java.util.Collection.remove, org.apache.commons.io.FileCleaningTracker$Tracker.delete, org.apache.commons.io.FileCleaningTracker$Tracker.getPath
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker$Reaper.this$0, org.apache.commons.io.FileCleaningTracker.exitWhenFinished, org.apache.commons.io.FileCleaningTracker.trackers, org.apache.commons.io.FileCleaningTracker.q, org.apache.commons.io.FileCleaningTracker.deleteFailures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
