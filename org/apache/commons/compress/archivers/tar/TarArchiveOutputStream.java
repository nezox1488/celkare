package org.apache.commons.compress.archivers.tar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/tar/TarArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class TarArchiveOutputStream extends org.apache.commons.compress.archivers.ArchiveOutputStream {

    // ========== ПОЛЯ ==========
    public static final int LONGFILE_ERROR = 0;
    public static final int LONGFILE_TRUNCATE = 1;
    public static final int LONGFILE_GNU = 2;
    public static final int LONGFILE_POSIX = 3;
    public static final int BIGNUMBER_ERROR = 0;
    public static final int BIGNUMBER_STAR = 1;
    public static final int BIGNUMBER_POSIX = 2;
    private long currSize;
    private java.lang.String currName;
    private long currBytes;
    private final byte[] recordBuf;
    private int assemLen;
    private final byte[] assemBuf;
    private int longFileMode;
    private int bigNumberMode;
    private int recordsWritten;
    private final int recordsPerBlock;
    private final int recordSize;
    private boolean closed;
    private boolean haveUnclosedEntry;
    private boolean finished;
    private final java.io.OutputStream out;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding encoding;
    private boolean addPaxHeadersForNonAsciiNames;
    private static final org.apache.commons.compress.archivers.zip.ZipEncoding ASCII;

    // ========== МЕТОДЫ ==========

    public TarArchiveOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveOutputStream(java.io.OutputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveOutputStream(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveOutputStream(java.io.OutputStream arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveOutputStream(java.io.OutputStream arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TarArchiveOutputStream(java.io.OutputStream arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.<init>, org.apache.commons.compress.utils.CountingOutputStream.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.longFileMode, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.bigNumberMode, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.closed, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLongFileMode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.longFileMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBigNumberMode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.bigNumberMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAddPaxHeadersForNonAsciiNames(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.addPaxHeadersForNonAsciiNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.getBytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getBytesWritten() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.utils.CountingOutputStream.getBytesWritten
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "This archive has already been ...", "This archives contains unclose..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.writeEOFRecord, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.padAsNeeded, java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finish, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.closed, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRecordSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 154
        // Строковые константы: "Stream has already been finish...", "path", "file name" и еще 4
        // Вызовы методов: java.io.IOException.<init>, java.util.HashMap.<init>, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getName, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.handleLongName, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getLinkName и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.bigNumberMode, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.addPaxHeadersForNonAsciiNames, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.ASCII, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeArchiveEntry() throws java.io.IOException {
        // Байткод инструкций: 90
        // Строковые константы: "Stream has already been finish...", "No current entry to close", "entry '" и еще 3
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.writeRecord, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.assemLen, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.assemBuf, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.currBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 174
        // Строковые константы: "No current tar entry", "request to write '", "' bytes exceeds size in header..." и еще 2
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.haveUnclosedEntry, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.currBytes, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.currSize, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.currName, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.assemLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writePaxHeaders(java.lang.String arg0, java.util.Map arg1) throws java.io.IOException {
        // Байткод инструкций: 137
        // Строковые константы: "./PaxHeaders.X/", " ", "=" и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.stripTo7Bits, java.lang.StringBuilder.toString, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String stripTo7Bits(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "_"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.shouldBeReplaced, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean shouldBeReplaced(char arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeEOFRecord() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Arrays.fill, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.writeRecord
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Stream has already been finish..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.tar.TarArchiveEntry.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeRecord(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "record to write has length '", "' which is not the record size...", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init>, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordSize, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordsWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRecord(byte[] arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "record has length '", "' with offset '", "' which is less than the recor..." и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init>, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordSize, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.out, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordsWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void padAsNeeded() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.writeEOFRecord
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordsWritten, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.recordsPerBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPaxHeadersForBigNumbers(java.util.Map arg0, org.apache.commons.compress.archivers.tar.TarArchiveEntry arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "size", "gid", "mtime" и еще 4
        // Числовые константы: 8589934591, 2097151, 1000, 8589934591, 2097151 и еще 3
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveEntry.getSize, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.addPaxHeaderForBigNumber, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getGroupId, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getModTime, java.util.Date.getTime и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPaxHeaderForBigNumber(java.util.Map arg0, java.lang.String arg1, long arg2, long arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.valueOf, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failForBigNumbers(org.apache.commons.compress.archivers.tar.TarArchiveEntry arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "entry size", "group id", "last modification time" и еще 4
        // Числовые константы: 8589934591, 2097151, 1000, 8589934591, 2097151 и еще 3
        // Вызовы методов: org.apache.commons.compress.archivers.tar.TarArchiveEntry.getSize, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.failForBigNumber, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getGroupId, org.apache.commons.compress.archivers.tar.TarArchiveEntry.getModTime, java.util.Date.getTime и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failForBigNumber(java.lang.String arg0, long arg1, long arg2) {
        // Байткод инструкций: 31
        // Строковые константы: " '", "' is too big ( > ", " )"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleLongName(java.lang.String arg0, java.util.Map arg1, java.lang.String arg2, byte arg3, java.lang.String arg4) throws java.io.IOException {
        // Байткод инструкций: 86
        // Строковые константы: "././@LongLink", " '", "' is too long ( > " и еще 1
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEncoding.encode, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.position, java.util.Map.put, org.apache.commons.compress.archivers.tar.TarArchiveEntry.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.encoding, org.apache.commons.compress.archivers.tar.TarArchiveOutputStream.longFileMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
