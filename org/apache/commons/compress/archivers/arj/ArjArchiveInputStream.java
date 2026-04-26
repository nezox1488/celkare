package org.apache.commons.compress.archivers.arj;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/arj/ArjArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArjArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream {

    // ========== ПОЛЯ ==========
    private static final int ARJ_MAGIC_1 = 96;
    private static final int ARJ_MAGIC_2 = 234;
    private final java.io.DataInputStream field42;
    private final java.lang.String charsetName;
    private final org.apache.commons.compress.archivers.arj.MainHeader mainHeader;
    private org.apache.commons.compress.archivers.arj.LocalFileHeader currentLocalFileHeader;
    private java.io.InputStream currentInputStream;

    // ========== МЕТОДЫ ==========

    public ArjArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 58
        // Строковые константы: "Encrypted ARJ files are unsupp...", "Multi-volume ARJ files are uns..."
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>, java.io.DataInputStream.<init>, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.readMainHeader, org.apache.commons.compress.archivers.ArchiveException.<init>, java.io.IOException.getMessage и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentLocalFileHeader, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentInputStream, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.in, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.charsetName, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.mainHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ArjArchiveInputStream(java.io.InputStream arg0) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 5
        // Строковые константы: "CP437"
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int read8(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.DataInputStream.readUnsignedByte, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int read16(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.DataInputStream.readUnsignedShort, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.count, java.lang.Integer.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int read32(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.DataInputStream.readInt, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.count, java.lang.Integer.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String readString(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.DataInputStream.readUnsignedByte, java.io.ByteArrayOutputStream.write, java.io.ByteArrayOutputStream.toByteArray, java.lang.String.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readFully(java.io.DataInputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.DataInputStream.readFully, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte[] readHeader() throws java.io.IOException {
        // Байткод инструкций: 75
        // Числовые константы: 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.read8, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.read16, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.readFully, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.read32, java.util.zip.CRC32.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.arj.MainHeader readMainHeader() throws java.io.IOException {
        // Байткод инструкций: 188
        // Строковые константы: "Archive ends without any heade...", "Extended header CRC32 verifica..."
        // Числовые константы: 4294967295, 20, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.readHeader, java.io.IOException.<init>, java.io.ByteArrayInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readUnsignedByte и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.MainHeader.archiverVersionNumber, org.apache.commons.compress.archivers.arj.MainHeader.minVersionToExtract, org.apache.commons.compress.archivers.arj.MainHeader.hostOS, org.apache.commons.compress.archivers.arj.MainHeader.arjFlags, org.apache.commons.compress.archivers.arj.MainHeader.securityVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.arj.LocalFileHeader readLocalFileHeader() throws java.io.IOException {
        // Байткод инструкций: 194
        // Строковые константы: "Extended header CRC32 verifica..."
        // Числовые константы: 4294967295, 4294967295, 4294967295, 20, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.readHeader, java.io.ByteArrayInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readUnsignedByte, java.io.DataInputStream.readFully и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.LocalFileHeader.archiverVersionNumber, org.apache.commons.compress.archivers.arj.LocalFileHeader.minVersionToExtract, org.apache.commons.compress.archivers.arj.LocalFileHeader.hostOS, org.apache.commons.compress.archivers.arj.LocalFileHeader.arjFlags, org.apache.commons.compress.archivers.arj.LocalFileHeader.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readExtraData(int arg0, java.io.DataInputStream arg1, org.apache.commons.compress.archivers.arj.LocalFileHeader arg2) throws java.io.IOException {
        // Байткод инструкций: 35
        // Числовые константы: 12, 4
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.read32, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.pushedBackBytes
        // Доступ к полям: org.apache.commons.compress.archivers.arj.LocalFileHeader.extendedFilePosition, org.apache.commons.compress.archivers.arj.LocalFileHeader.dateTimeAccessed, org.apache.commons.compress.archivers.arj.LocalFileHeader.dateTimeCreated, org.apache.commons.compress.archivers.arj.LocalFileHeader.originalSizeEvenForVolumes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getArchiveName() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.mainHeader, org.apache.commons.compress.archivers.arj.MainHeader.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getArchiveComment() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.mainHeader, org.apache.commons.compress.archivers.arj.MainHeader.comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.arj.ArjArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 65
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.skip, java.io.InputStream.close, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.readLocalFileHeader, org.apache.commons.compress.utils.BoundedInputStream.<init>, org.apache.commons.compress.utils.CRC32VerifyingInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentInputStream, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentLocalFileHeader, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.in, org.apache.commons.compress.archivers.arj.LocalFileHeader.compressedSize, org.apache.commons.compress.archivers.arj.LocalFileHeader.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canReadEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveEntry.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "No current arj entry", "Unsupported compression method..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentLocalFileHeader, org.apache.commons.compress.archivers.arj.LocalFileHeader.method, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.currentInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.getNextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
