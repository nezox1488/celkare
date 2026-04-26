package org.apache.commons.compress.changes;

// Декомпилировано с демаппингом из: org/apache/commons/compress/changes/ChangeSetPerformer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ChangeSetPerformer {

    // ========== ПОЛЯ ==========
    private final java.util.Set changes;

    // ========== МЕТОДЫ ==========

    public ChangeSetPerformer(org.apache.commons.compress.changes.ChangeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.changes.ChangeSet.getChanges
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.changes.ChangeSetResults perform(org.apache.commons.compress.archivers.ArchiveInputStream arg0, org.apache.commons.compress.archivers.ArchiveOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.changes.ChangeSetPerformer$ArchiveInputStreamIterator.<init>, org.apache.commons.compress.changes.ChangeSetPerformer.perform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.changes.ChangeSetResults perform(org.apache.commons.compress.archivers.zip.ZipFile arg0, org.apache.commons.compress.archivers.ArchiveOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.changes.ChangeSetPerformer$ZipFileIterator.<init>, org.apache.commons.compress.changes.ChangeSetPerformer.perform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.changes.ChangeSetResults perform(org.apache.commons.compress.changes.ChangeSetPerformer$ArchiveEntryIterator arg0, org.apache.commons.compress.archivers.ArchiveOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 185
        // Строковые константы: "/"
        // Вызовы методов: org.apache.commons.compress.changes.ChangeSetResults.<init>, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSetPerformer.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isDeletedLater(java.util.Set arg0, org.apache.commons.compress.archivers.ArchiveEntry arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "/"
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveEntry.getName, java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void copyStream(java.io.InputStream arg0, org.apache.commons.compress.archivers.ArchiveOutputStream arg1, org.apache.commons.compress.archivers.ArchiveEntry arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.putArchiveEntry, org.apache.commons.compress.utils.IOUtils.copy, org.apache.commons.compress.archivers.ArchiveOutputStream.closeArchiveEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
