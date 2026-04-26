package org.apache.commons.compress.archivers.ar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ar/ArArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream input;
    private long offset;
    private boolean closed;
    private org.apache.commons.compress.archivers.ar.ArArchiveEntry currentEntry;
    private byte[] namebuffer;
    private long entryOffset;
    private final byte[] NAME_BUF;
    private final byte[] LAST_MODIFIED_BUF;
    private final byte[] ID_BUF;
    private final byte[] FILE_MODE_BUF;
    private final byte[] LENGTH_BUF;
    static final java.lang.String BSD_LONGNAME_PREFIX = "#1/";
    private static final int BSD_LONGNAME_PREFIX_LEN;
    private static final java.lang.String BSD_LONGNAME_PATTERN = "^#1/\d+";
    private static final java.lang.String GNU_STRING_TABLE_NAME = "//";
    private static final java.lang.String GNU_LONGNAME_PATTERN = "^/\d+";

    // ========== МЕТОДЫ ==========

    public ArArchiveInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 41
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.offset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.currentEntry, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.namebuffer, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.NAME_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ar.ArArchiveEntry getNextArEntry() throws java.io.IOException {
        // Байткод инструкций: 306
        // Строковые константы: "!<arch>\n", "failed to read header. Occured...", "invalid header " и еще 4
        // Числовые константы: 2
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveEntry.getLength, org.apache.commons.compress.utils.IOUtils.skip, org.apache.commons.compress.utils.ArchiveUtils.toAsciiBytes, org.apache.commons.compress.utils.IOUtils.readFully, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.currentEntry, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.offset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.input, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.NAME_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getExtendedName(int arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Строковые константы: "Cannot process GNU long filena...", "Failed to read entry: "
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.utils.ArchiveUtils.toAsciiString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.namebuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long asLong(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.utils.ArchiveUtils.toAsciiString, java.lang.String.trim, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int asInt(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.asInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int asInt(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.asInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int asInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.asInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int asInt(byte[] arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.compress.utils.ArchiveUtils.toAsciiString, java.lang.String.trim, java.lang.String.length, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.getNextArEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.closed, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.input, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.currentEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveEntry.getLength, java.lang.Math.min, java.io.InputStream.read, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.count и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.currentEntry, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.offset, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 72
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isBSDLongName(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "^#1/\d+"
        // Вызовы методов: java.lang.String.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getBSDLongName(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.substring, java.lang.Integer.parseInt, org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.count, java.io.EOFException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.BSD_LONGNAME_PREFIX_LEN, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isGNUStringTable(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "//"
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.commons.compress.archivers.ar.ArArchiveEntry readGNUStringTable(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Failed to read complete // rec...", " read=", "//"
        // Вызовы методов: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.asInt, org.apache.commons.compress.utils.IOUtils.readFully, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.ar.ArArchiveInputStream.namebuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isGNULongName(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "^/\d+"
        // Вызовы методов: java.lang.String.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
