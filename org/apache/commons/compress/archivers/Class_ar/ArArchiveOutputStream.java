package org.apache.commons.compress.archivers.ar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ar/ArArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArArchiveOutputStream extends org.apache.commons.compress.archivers.ArchiveOutputStream {

    // ========== ПОЛЯ ==========
    public static final int LONGFILE_ERROR = 0;
    public static final int LONGFILE_BSD = 1;
    private final java.io.OutputStream out;
    private long entryOffset;
    private org.apache.commons.compress.archivers.ar.ArArchiveEntry prevEntry;
    private boolean haveUnclosedEntry;
    private int longFileMode;
    private boolean finished;

    // ========== МЕТОДЫ ==========

    public ArArchiveOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.longFileMode, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLongFileMode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.longFileMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long writeArchiveHeader() throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "!<arch>\n"
        // Вызовы методов: org.apache.commons.compress.utils.ArchiveUtils.toAsciiBytes, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void closeArchiveEntry() throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Stream has already been finish...", "No current entry to close"
        // Числовые константы: 2
        // Вызовы методов: java.io.IOException.<init>, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.prevEntry, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 67
        // Строковые константы: "Stream has already been finish...", "length does not match entry (", " != "
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.writeArchiveHeader, org.apache.commons.compress.archivers.ar.ArArchiveEntry.getLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.prevEntry, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.haveUnclosedEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long fill(long arg0, long arg1, char arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long write(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "ascii"
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long writeEntryHeader(org.apache.commons.compress.archivers.ar.ArArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 257
        // Строковые константы: "filename too long, > 16 chars:...", " ", "#1/" и еще 10
        // Числовые константы: 16, 28, 34, 40, 48 и еще 1
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveEntry.getName, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.longFileMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.OutputStream.write, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.out, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.entryOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finish, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.out, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.prevEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Stream has already been finish..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.ar.ArArchiveEntry.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "This archive contains unclosed...", "This archive has already been ..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
