package org.apache.commons.compress.archivers.cpio;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/cpio/CpioArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CpioArchiveOutputStream extends org.apache.commons.compress.archivers.ArchiveOutputStream implements org.apache.commons.compress.archivers.cpio.CpioConstants {

    // ========== ПОЛЯ ==========
    private org.apache.commons.compress.archivers.cpio.CpioArchiveEntry entry;
    private boolean closed;
    private boolean finished;
    private final short entryFormat;
    private final java.util.HashMap names;
    private long crc;
    private long written;
    private final java.io.OutputStream out;
    private final int blockSize;
    private long nextArtificalDeviceAndInode;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding encoding;

    // ========== МЕТОДЫ ==========

    public CpioArchiveOutputStream(java.io.OutputStream arg0, short arg1) {
        // Байткод инструкций: 7
        // Строковые константы: "US-ASCII"
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveOutputStream(java.io.OutputStream arg0, short arg1, int arg2) {
        // Байткод инструкций: 7
        // Строковые константы: "US-ASCII"
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveOutputStream(java.io.OutputStream arg0, short arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 48
        // Строковые константы: "Unknown format: "
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.<init>, java.util.HashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.closed, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.names, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.crc, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.nextArtificalDeviceAndInode, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveOutputStream(java.io.OutputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureOpen() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Stream closed"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 87
        // Строковые константы: "Stream has already been finish...", "Header format: ", " does not match existing forma..." и еще 1
        // Числовые константы: -1, 1000
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.ensureOpen, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.closeArchiveEntry, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getTime, java.lang.System.currentTimeMillis и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finished, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entryFormat, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.names, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeHeader(org.apache.commons.compress.archivers.cpio.CpioArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 71
        // Строковые константы: "070701", "070702", "070707" и еще 1
        // Числовые константы: 29127
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getFormat, org.apache.commons.compress.utils.ArchiveUtils.toAsciiBytes, java.io.OutputStream.write, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.count, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.writeNewEntry и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeNewEntry(org.apache.commons.compress.archivers.cpio.CpioArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 146
        // Строковые константы: "TRAILER!!!"
        // Числовые константы: -1, -1, 4294967296
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getInode, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getDeviceMin, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getName, java.lang.String.equals, java.lang.Math.max и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.nextArtificalDeviceAndInode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeOldAsciiEntry(org.apache.commons.compress.archivers.cpio.CpioArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 124
        // Строковые константы: "TRAILER!!!"
        // Числовые константы: 262143, 262143, 262144
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getInode, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getDevice, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getName, java.lang.String.equals, java.lang.Math.max и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.nextArtificalDeviceAndInode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeOldBinaryEntry(org.apache.commons.compress.archivers.cpio.CpioArchiveEntry arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 128
        // Строковые константы: "TRAILER!!!"
        // Числовые константы: 65535, 65535, 65536
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getInode, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getDevice, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getName, java.lang.String.equals, java.lang.Math.max и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.nextArtificalDeviceAndInode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeArchiveEntry() throws java.io.IOException {
        // Байткод инструкций: 82
        // Строковые константы: "Stream has already been finish...", "Trying to close non-existent e...", "invalid entry size (expected " и еще 3
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.ensureOpen, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finished, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.written, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 89
        // Строковые константы: "no current CPIO entry", "attempt to write past end of S..."
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.ensureOpen, java.lang.IndexOutOfBoundsException.<init>, java.io.IOException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getSize, java.io.OutputStream.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.written, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 62
        // Строковые константы: "This archive has already been ...", "This archive contains unclosed...", "TRAILER!!!"
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.ensureOpen, java.io.IOException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setName, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setNumberOfLinks и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finished, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.entryFormat, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finish, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finished, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.closed, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pad(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.OutputStream.write, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeBinaryLong(long arg0, int arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioUtil.long2byteArray, java.io.OutputStream.write, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeAsciiLong(long arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 81
        // Строковые константы: "0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Long.toHexString, java.lang.StringBuilder.append, java.lang.Long.toOctalString, java.lang.Long.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeCString(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEncoding.encode, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.position, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.encoding, org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Stream has already been finish..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
