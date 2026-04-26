package org.apache.commons.compress.changes;

// Декомпилировано с демаппингом из: org/apache/commons/compress/changes/ChangeSetPerformer$ArchiveEntryIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract interface ChangeSetPerformer$ArchiveEntryIterator {

    // ========== МЕТОДЫ ==========

    public abstract boolean hasNext() throws java.io.IOException;

    public abstract org.apache.commons.compress.archivers.ArchiveEntry next();

    public abstract java.io.InputStream getInputStream() throws java.io.IOException;

}
