package org.apache.commons.compress.archivers.ar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ar/ArArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArArchiveEntry implements org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    public static final java.lang.String HEADER = "!<arch>
";
    public static final java.lang.String TRAILER = "`
";
    private final java.lang.String name;
    private final int userId;
    private final int groupId;
    private final int mode;
    private static final int DEFAULT_MODE = 33188;
    private final long lastModified;
    private final long length;

    // ========== МЕТОДЫ ==========

    public ArArchiveEntry(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 11
        // Числовые константы: 33188, 1000
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.commons.compress.archivers.ar.ArArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ArArchiveEntry(java.lang.String arg0, long arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.name, org.apache.commons.compress.archivers.ar.ArArchiveEntry.length, org.apache.commons.compress.archivers.ar.ArArchiveEntry.userId, org.apache.commons.compress.archivers.ar.ArArchiveEntry.groupId, org.apache.commons.compress.archivers.ar.ArArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ArArchiveEntry(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Числовые константы: 33188, 1000
        // Вызовы методов: java.io.File.isFile, java.io.File.length, java.io.File.lastModified, org.apache.commons.compress.archivers.ar.ArArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getSize() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveEntry.getLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getUserId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.userId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGroupId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.groupId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLastModified() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 8
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveEntry.getLastModified, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isDirectory() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
