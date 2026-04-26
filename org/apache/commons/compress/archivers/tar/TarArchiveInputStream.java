package org.apache.commons.compress.archivers.tar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/tar/TarArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class TarArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream {

    // ========== ПОЛЯ ==========
    private static final int SMALL_BUFFER_SIZE = 256;
    private final byte[] SMALL_BUF;
    private final int recordSize;
    private final int blockSize;
    private boolean hasHitEOF;
    private long entrySize;
    private long entryOffset;
    private final java.io.InputStream field14;
    private org.apache.commons.compress.archivers.tar.TarArchiveEntry currEntry;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding encoding;

    // ========== МЕТОДЫ ==========

    public TarArchiveInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveInputStream(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveInputStream(java.io.InputStream arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveInputStream(java.io.InputStream arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveInputStream(java.io.InputStream arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.SMALL_BUF, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.encoding, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRecordSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 18
        // Числовые константы: 2147483647, 2147483647
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entrySize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entryOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.skip, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entrySize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void reset() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.tar.TarArchiveEntry getNextTarEntry() throws java.io.IOException {
        // Байткод инструкций: 121
        // Строковые константы: "Error detected parsing the hea..."
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.skip, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.skipRecordPadding, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getRecord, org.apache.commons.compress.archivers.tar.TarArchiveEntry.<init>, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.encoding, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entrySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skipRecordPadding() throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.skip, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entrySize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte[] getLongNameData() throws java.io.IOException {
        // Байткод инструкций: 67
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.read, java.io.ByteArrayOutputStream.write, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getNextEntry, java.io.ByteArrayOutputStream.toByteArray и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.SMALL_BUF, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] getRecord() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.readRecord, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.isEOFRecord, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.tryToConsumeSecondEOFRecord, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.consumeRemainderOfLastBlock
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isEOFRecord(byte[] arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.utils.ArchiveUtils.isArrayZero
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected byte[] readRecord() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void paxHeaders() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.parsePaxHeaders, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getNextEntry, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.applyPaxHeadersToCurrentEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map parsePaxHeaders(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 118
        // Строковые константы: "UTF-8", "Failed to read Paxheader. Expe...", " bytes, read " и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.io.InputStream.read, java.io.ByteArrayOutputStream.<init>, java.io.ByteArrayOutputStream.toString, org.apache.commons.compress.utils.IOUtils.readFully и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void applyPaxHeadersToCurrentEntry(java.util.Map arg0) {
        // Байткод инструкций: 131
        // Строковые константы: "path", "linkpath", "gid" и еще 7
        // Числовые константы: 1000.0
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readGNUSparse() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveEntry.isExtended, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getRecord, org.apache.commons.compress.archivers.tar.TarArchiveSparseEntry.<init>, org.apache.commons.compress.archivers.tar.TarArchiveSparseEntry.isExtended
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getNextTarEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void tryToConsumeSecondEOFRecord() throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.InputStream.markSupported, java.io.InputStream.mark, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.readRecord, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.isEOFRecord, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.pushedBackBytes и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.recordSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 65
        // Строковые константы: "No current tar entry", "Truncated TAR archive"
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.available, java.lang.Math.min, java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.entrySize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean canReadEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveEntry.isGNUSparse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.compress.archivers.tar.TarArchiveEntry getCurrentEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setCurrentEntry(org.apache.commons.compress.archivers.tar.TarArchiveEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.currEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean isAtEOF() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void setAtEOF(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.hasHitEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void consumeRemainderOfLastBlock() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.getBytesRead, org.apache.commons.compress.utils.IOUtils.skip, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveInputStream.blockSize, org.apache.commons.compress.archivers.tar.TarArchiveInputStream.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "ustar ", "00", "ustar " и еще 4
        // Вызовы методов: org.apache.commons.compress.utils.ArchiveUtils.matchAsciiBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
