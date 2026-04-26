package org.apache.commons.io.monitor;

// Декомпилировано с демаппингом из: org/apache/commons/io/monitor/FileAlterationObserver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileAlterationObserver implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1185122225658782848;
    private final java.util.List listeners;
    private final org.apache.commons.io.monitor.FileEntry rootEntry;
    private final java.io.FileFilter fileFilter;
    private final java.util.Comparator comparator;

    // ========== МЕТОДЫ ==========

    public FileAlterationObserver(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationObserver(java.lang.String arg0, java.io.FileFilter arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationObserver(java.lang.String arg0, java.io.FileFilter arg1, org.apache.commons.io.IOCase arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationObserver(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationObserver(java.io.File arg0, java.io.FileFilter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationObserver(java.io.File arg0, java.io.FileFilter arg1, org.apache.commons.io.IOCase arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.<init>, org.apache.commons.io.monitor.FileAlterationObserver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FileAlterationObserver(org.apache.commons.io.monitor.FileEntry arg0, java.io.FileFilter arg1, org.apache.commons.io.IOCase arg2) {
        // Байткод инструкций: 56
        // Строковые константы: "Root entry is missing", "Root directory is missing"
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.lang.IllegalArgumentException.<init>, org.apache.commons.io.monitor.FileEntry.getFile, org.apache.commons.io.IOCase.equals и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners, org.apache.commons.io.monitor.FileAlterationObserver.rootEntry, org.apache.commons.io.monitor.FileAlterationObserver.fileFilter, org.apache.commons.io.IOCase.SYSTEM, org.apache.commons.io.comparator.NameFileComparator.NAME_SYSTEM_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File getDirectory() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.getFile
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.rootEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.FileFilter getFileFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.fileFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(org.apache.commons.io.monitor.FileAlterationListener arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(org.apache.commons.io.monitor.FileAlterationListener arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable getListeners() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialize() throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.getFile, org.apache.commons.io.monitor.FileEntry.refresh, org.apache.commons.io.monitor.FileAlterationObserver.doListFiles, org.apache.commons.io.monitor.FileEntry.setChildren
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.rootEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void destroy() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkAndNotify() {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileAlterationListener.onStart, org.apache.commons.io.monitor.FileEntry.getFile и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners, org.apache.commons.io.monitor.FileAlterationObserver.rootEntry, org.apache.commons.io.FileUtils.EMPTY_FILE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkAndNotify(org.apache.commons.io.monitor.FileEntry arg0, org.apache.commons.io.monitor.FileEntry[] arg1, java.io.File[] arg2) {
        // Байткод инструкций: 133
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.getFile, java.util.Comparator.compare, org.apache.commons.io.monitor.FileAlterationObserver.createFileEntry, org.apache.commons.io.monitor.FileAlterationObserver.doCreate, org.apache.commons.io.monitor.FileAlterationObserver.doMatch и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.EMPTY_ENTRIES, org.apache.commons.io.monitor.FileAlterationObserver.comparator, org.apache.commons.io.FileUtils.EMPTY_FILE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.commons.io.monitor.FileEntry createFileEntry(org.apache.commons.io.monitor.FileEntry arg0, java.io.File arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.newChildInstance, org.apache.commons.io.monitor.FileEntry.refresh, org.apache.commons.io.monitor.FileAlterationObserver.doListFiles, org.apache.commons.io.monitor.FileEntry.setChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.io.monitor.FileEntry[] doListFiles(java.io.File arg0, org.apache.commons.io.monitor.FileEntry arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationObserver.listFiles, org.apache.commons.io.monitor.FileAlterationObserver.createFileEntry
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.EMPTY_ENTRIES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doCreate(org.apache.commons.io.monitor.FileEntry arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileEntry.isDirectory, org.apache.commons.io.monitor.FileEntry.getFile и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doMatch(org.apache.commons.io.monitor.FileEntry arg0, java.io.File arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.refresh, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileEntry.isDirectory
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doDelete(org.apache.commons.io.monitor.FileEntry arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileEntry.isDirectory, org.apache.commons.io.monitor.FileEntry.getFile
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.File[] listFiles(java.io.File arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.io.File.isDirectory, java.io.File.listFiles, java.util.Arrays.sort
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.fileFilter, org.apache.commons.io.FileUtils.EMPTY_FILE_ARRAY, org.apache.commons.io.monitor.FileAlterationObserver.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: "[file='", ", ", ", listeners=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, org.apache.commons.io.monitor.FileAlterationObserver.getDirectory и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationObserver.fileFilter, org.apache.commons.io.monitor.FileAlterationObserver.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
