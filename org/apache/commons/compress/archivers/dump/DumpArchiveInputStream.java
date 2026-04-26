package org.apache.commons.compress.archivers.dump;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/dump/DumpArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DumpArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream {

    // ========== ПОЛЯ ==========
    private org.apache.commons.compress.archivers.dump.DumpArchiveSummary summary;
    private org.apache.commons.compress.archivers.dump.DumpArchiveEntry active;
    private boolean isClosed;
    private boolean hasHitEOF;
    private long entrySize;
    private long entryOffset;
    private int readIdx;
    private final byte[] readBuf;
    private byte[] blockBuffer;
    private int recordOffset;
    private long filepos;
    protected org.apache.commons.compress.archivers.dump.TapeInputStream raw;
    private final java.util.Map names;
    private final java.util.Map pending;
    private java.util.Queue queue;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding encoding;

    // ========== МЕТОДЫ ==========

    public DumpArchiveInputStream(java.io.InputStream arg0) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DumpArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 105
        // Строковые константы: "."
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>, java.util.HashMap.<init>, org.apache.commons.compress.archivers.dump.TapeInputStream.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding, org.apache.commons.compress.archivers.dump.TapeInputStream.readRecord и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.readBuf, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.names, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.pending, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.hasHitEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.getBytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getBytesRead() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.getBytesRead
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.apache.commons.compress.archivers.dump.DumpArchiveSummary getSummary() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.summary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readCLRI() throws java.io.IOException {
        // Байткод инструкций: 49
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.readRecord, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.verify, org.apache.commons.compress.archivers.dump.InvalidFormatException.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.parse, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getHeaderType
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.active, org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE.CLRI, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.readIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readBITS() throws java.io.IOException {
        // Байткод инструкций: 49
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.readRecord, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.verify, org.apache.commons.compress.archivers.dump.InvalidFormatException.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.parse, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getHeaderType
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.active, org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE.BITS, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.readIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.dump.DumpArchiveEntry getNextDumpEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.getNextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.dump.DumpArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 206
        // Числовые константы: 1024, -1, -1
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.remove, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getHeaderCount, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.isSparseRecord, org.apache.commons.compress.archivers.dump.TapeInputStream.skip и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.queue, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.hasHitEOF, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.readIdx, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.active, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readDirectoryEntry(org.apache.commons.compress.archivers.dump.DumpArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 243
        // Строковые константы: ".", ".."
        // Числовые константы: 8, 1024
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getEntrySize, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getHeaderType, org.apache.commons.compress.archivers.dump.TapeInputStream.readRecord, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getIno, java.lang.Integer.valueOf и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE.ADDR, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.names, org.apache.commons.compress.archivers.dump.DumpArchiveConstants$SEGMENT_TYPE.INODE, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getPath(org.apache.commons.compress.archivers.dump.DumpArchiveEntry arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: java.util.Stack.<init>, org.apache.commons.compress.archivers.dump.DumpArchiveEntry.getIno, java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Stack.clear и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.names, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 179
        // Строковые константы: "No current dump entry"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.arraycopy, org.apache.commons.compress.archivers.dump.TapeInputStream.readRecord, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.verify, org.apache.commons.compress.archivers.dump.InvalidFormatException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.hasHitEOF, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.isClosed, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.entryOffset, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.entrySize, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.isClosed, org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.raw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 24
        // Числовые константы: 60012
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveUtil.verify, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.convert32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.getNextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
