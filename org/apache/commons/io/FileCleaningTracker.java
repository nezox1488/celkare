package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileCleaningTracker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileCleaningTracker {

    // ========== ПОЛЯ ==========
    java.lang.ref.ReferenceQueue field13;
    final java.util.Collection trackers;
    final java.util.List deleteFailures;
    volatile boolean exitWhenFinished;
    java.lang.Thread reaper;

    // ========== МЕТОДЫ ==========

    public FileCleaningTracker() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, java.util.HashSet.<init>, java.util.Collections.synchronizedSet, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker.q, org.apache.commons.io.FileCleaningTracker.trackers, org.apache.commons.io.FileCleaningTracker.deleteFailures, org.apache.commons.io.FileCleaningTracker.exitWhenFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void track(java.io.File arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileCleaningTracker.track
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void track(java.io.File arg0, java.lang.Object arg1, org.apache.commons.io.FileDeleteStrategy arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "The file must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.getPath, org.apache.commons.io.FileCleaningTracker.addTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void track(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileCleaningTracker.track
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void track(java.lang.String arg0, java.lang.Object arg1, org.apache.commons.io.FileDeleteStrategy arg2) {
        // Байткод инструкций: 14
        // Строковые константы: "The path must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, org.apache.commons.io.FileCleaningTracker.addTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void addTracker(java.lang.String arg0, java.lang.Object arg1, org.apache.commons.io.FileDeleteStrategy arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "No new trackers can be added o..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.apache.commons.io.FileCleaningTracker$Reaper.<init>, java.lang.Thread.start, org.apache.commons.io.FileCleaningTracker$Tracker.<init>, java.util.Collection.add
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker.exitWhenFinished, org.apache.commons.io.FileCleaningTracker.reaper, org.apache.commons.io.FileCleaningTracker.trackers, org.apache.commons.io.FileCleaningTracker.q
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTrackCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.size
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getDeleteFailures() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker.deleteFailures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void exitWhenFinished() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Thread.interrupt
        // Доступ к полям: org.apache.commons.io.FileCleaningTracker.exitWhenFinished, org.apache.commons.io.FileCleaningTracker.reaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
