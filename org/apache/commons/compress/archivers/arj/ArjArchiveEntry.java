package org.apache.commons.compress.archivers.arj;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/arj/ArjArchiveEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArjArchiveEntry implements org.apache.commons.compress.archivers.ArchiveEntry {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.arj.LocalFileHeader localFileHeader;

    // ========== МЕТОДЫ ==========

    public ArjArchiveEntry() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.arj.LocalFileHeader.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ArjArchiveEntry(org.apache.commons.compress.archivers.arj.LocalFileHeader arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 19
        // Строковые константы: "/"
        // Вызовы методов: java.util.regex.Matcher.quoteReplacement, java.lang.String.replaceAll
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.arjFlags, org.apache.commons.compress.archivers.arj.LocalFileHeader.name, java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getSize() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.originalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isDirectory() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.fileType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Date getLastModifiedDate() {
        // Байткод инструкций: 25
        // Числовые константы: 1000, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.isHostOsUnix, org.apache.commons.compress.archivers.zip.ZipUtil.dosToJavaTime, java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.dateTimeModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMode() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.fileAccessMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnixMode() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.isHostOsUnix, org.apache.commons.compress.archivers.arj.ArjArchiveEntry.getMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHostOs() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.hostOS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isHostOsUnix() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.getHostOs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getMethod() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.localFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
