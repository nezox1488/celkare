package org.apache.commons.compress.archivers.cpio;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/cpio/CpioArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CpioArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream implements org.apache.commons.compress.archivers.cpio.CpioConstants {

    // ========== ПОЛЯ ==========
    private boolean closed;
    private org.apache.commons.compress.archivers.cpio.CpioArchiveEntry entry;
    private long entryBytesRead;
    private boolean entryEOF;
    private final byte[] tmpbuf;
    private long crc;
    private final java.io.InputStream field42;
    private final byte[] TWO_BYTES_BUF;
    private final byte[] FOUR_BYTES_BUF;
    private final byte[] SIX_BYTES_BUF;
    private final int blockSize;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding encoding;

    // ========== МЕТОДЫ ==========

    public CpioArchiveInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "US-ASCII"
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveInputStream(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "US-ASCII"
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CpioArchiveInputStream(java.io.InputStream arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.closed, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryBytesRead, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryEOF, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.tmpbuf, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.ensureOpen
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.closed, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeEntry() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureOpen() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Stream closed"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.cpio.CpioArchiveEntry getNextCPIOEntry() throws java.io.IOException {
        // Байткод инструкций: 146
        // Строковые константы: "070701", "070702", "070707" и еще 3
        // Числовые константы: 29127, 29127
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.ensureOpen, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.closeEntry, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readFully, org.apache.commons.compress.archivers.cpio.CpioUtil.byteArray2long, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readOldBinaryEntry и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.TWO_BYTES_BUF, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.SIX_BYTES_BUF, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.FOUR_BYTES_BUF, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skip(int arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readFully
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.FOUR_BYTES_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 133
        // Строковые константы: "CRC Error. Occured at byte: "
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.ensureOpen, java.lang.IndexOutOfBoundsException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getSize, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.getDataPadCount, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.skip и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entry, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryEOF, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryBytesRead, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.count, java.io.EOFException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long readBinaryLong(int arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readFully, org.apache.commons.compress.archivers.cpio.CpioUtil.byteArray2long
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long readAsciiLong(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readFully, org.apache.commons.compress.utils.ArchiveUtils.toAsciiString, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private org.apache.commons.compress.archivers.cpio.CpioArchiveEntry readNewEntry(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 141
        // Строковые константы: "TRAILER!!!", "Mode 0 only allowed in the tra...", " Occured at byte: "
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readAsciiLong, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setInode, org.apache.commons.compress.archivers.cpio.CpioUtil.fileType, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setMode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.cpio.CpioArchiveEntry readOldAsciiEntry() throws java.io.IOException {
        // Байткод инструкций: 109
        // Строковые константы: "TRAILER!!!", "Mode 0 only allowed in the tra...", " Occured at byte: "
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readAsciiLong, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setDevice, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setInode, org.apache.commons.compress.archivers.cpio.CpioUtil.fileType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.cpio.CpioArchiveEntry readOldBinaryEntry(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "TRAILER!!!", "Mode 0 only allowed in the tra...", "Occured at byte: "
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readBinaryLong, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setDevice, org.apache.commons.compress.archivers.cpio.CpioArchiveEntry.setInode, org.apache.commons.compress.archivers.cpio.CpioUtil.fileType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String readCString(int arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.readFully, java.io.InputStream.read, org.apache.commons.compress.archivers.zip.ZipEncoding.decode
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.in, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 61
        // Строковые константы: "negative skip length"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.ensureOpen, java.lang.Math.min, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.read и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.tmpbuf, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.entryEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.getNextCPIOEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skipRemainderOfLastBlock() throws java.io.IOException {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.getBytesRead, org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.skip
        // Доступ к полям: org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 102
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
