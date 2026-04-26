package org.apache.commons.compress.changes;

// Декомпилировано с демаппингом из: org/apache/commons/compress/changes/ChangeSetPerformer$ZipFileIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ChangeSetPerformer$ZipFileIterator implements org.apache.commons.compress.changes.ChangeSetPerformer$ArchiveEntryIterator {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.zip.ZipFile field42;
    private final java.util.Enumeration nestedEnum;
    private org.apache.commons.compress.archivers.zip.ZipArchiveEntry current;

    // ========== МЕТОДЫ ==========

    ChangeSetPerformer$ZipFileIterator(org.apache.commons.compress.archivers.zip.ZipFile arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.zip.ZipFile.getEntriesInPhysicalOrder
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.in, org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.nestedEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Enumeration.hasMoreElements
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.nestedEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry next() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Enumeration.nextElement
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.nestedEnum, org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream getInputStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.getInputStream
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.in, org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
