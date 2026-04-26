package org.apache.commons.compress.archivers;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ArchiveEntry {

    // ========== ПОЛЯ ==========
    public static final long SIZE_UNKNOWN = -1;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract long getSize();

    public abstract boolean isDirectory();

    public abstract java.util.Date getLastModifiedDate();

}
