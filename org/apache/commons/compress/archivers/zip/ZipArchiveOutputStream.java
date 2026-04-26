package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ZipArchiveOutputStream extends org.apache.commons.compress.archivers.ArchiveOutputStream {

    // ========== ПОЛЯ ==========
    static final int BUFFER_SIZE = 512;
    protected boolean finished;
    private static final int DEFLATER_BLOCK_SIZE = 8192;
    public static final int DEFLATED = 8;
    public static final int DEFAULT_COMPRESSION = -1;
    public static final int STORED = 0;
    static final java.lang.String DEFAULT_ENCODING = "UTF8";
    public static final int EFS_FLAG = 2048;
    private static final byte[] EMPTY;
    private org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry entry;
    private java.lang.String comment;
    private int level;
    private boolean hasCompressionLevelChanged;
    private int method;
    private final java.util.List entries;
    private final java.util.zip.CRC32 crc;
    private long written;
    private long cdOffset;
    private long cdLength;
    private static final byte[] ZERO;
    private static final byte[] LZERO;
    private final java.util.Map offsets;
    private java.lang.String encoding;
    private org.apache.commons.compress.archivers.zip.ZipEncoding zipEncoding;
    protected final java.util.zip.Deflater def;
    private final byte[] buf;
    private final java.io.RandomAccessFile raf;
    private final java.io.OutputStream out;
    private boolean useUTF8Flag;
    private boolean fallbackToUTF8;
    private org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$UnicodeExtraFieldPolicy createUnicodeExtraFields;
    private boolean hasUsedZip64;
    private org.apache.commons.compress.archivers.zip.Zip64Mode zip64Mode;
    static final byte[] LFH_SIG;
    static final byte[] DD_SIG;
    static final byte[] CFH_SIG;
    static final byte[] EOCD_SIG;
    static final byte[] ZIP64_EOCD_SIG;
    static final byte[] ZIP64_EOCD_LOC_SIG;
    private static final byte[] ONE;

    // ========== МЕТОДЫ ==========

    public ZipArchiveOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "", "UTF8", "UTF8"
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.<init>, java.util.LinkedList.<init>, java.util.zip.CRC32.<init>, java.util.HashMap.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.comment, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.level, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasCompressionLevelChanged, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveOutputStream(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 110
        // Строковые константы: "", "UTF8", "UTF8" и еще 1
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.<init>, java.util.LinkedList.<init>, java.util.zip.CRC32.<init>, java.util.HashMap.<init>, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.comment, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.level, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasCompressionLevelChanged, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSeekable() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEncoding(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.isUTF8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.encoding, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zipEncoding, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.useUTF8Flag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseLanguageEncodingFlag(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.isUTF8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.encoding, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.useUTF8Flag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCreateUnicodeExtraFields(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$UnicodeExtraFieldPolicy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.createUnicodeExtraFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFallbackToUTF8(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.fallbackToUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUseZip64(org.apache.commons.compress.archivers.zip.Zip64Mode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zip64Mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 63
        // Строковые константы: "This archive has already been ...", "This archive contains unclosed..."
        // Вызовы методов: java.io.IOException.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeCentralFileHeader и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.cdOffset, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeArchiveEntry() throws java.io.IOException {
        // Байткод инструкций: 72
        // Строковые константы: "Stream has already been finish...", "No current entry to close"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$000, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.write, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.flushDeflater, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100 и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EMPTY, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushDeflater() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, java.util.zip.Deflater.finish, java.util.zip.Deflater.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.deflate
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.def
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleSizesAndCrc(long arg0, long arg1, org.apache.commons.compress.archivers.zip.Zip64Mode arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 157
        // Строковые константы: "bad CRC checksum for entry ", ": ", " instead of " и еще 3
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$300, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setSize, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setCompressedSize и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.def, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.Zip64Mode.Always, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void rewriteSizesAndCrc(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 127
        // Числовые константы: 12, 4, 4, 10
        // Вызовы методов: java.io.RandomAccessFile.getFilePointer, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$400, java.io.RandomAccessFile.seek, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCrc и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipLong.ZIP64_MAGIC, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasUsedZip64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 115
        // Строковые константы: "Stream has already been finish..."
        // Числовые константы: -1
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.closeArchiveEntry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, java.util.List.add и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entries, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.ZERO, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasCompressionLevelChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDefaults(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 19
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setMethod, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getTime, java.lang.System.currentTimeMillis, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setTime
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validateSizeInformation(org.apache.commons.compress.archivers.zip.Zip64Mode arg0) throws java.util.zip.ZipException {
        // Байткод инструкций: 71
        // Строковые константы: "uncompressed size is required ...", "crc checksum is required for S..."
        // Числовые константы: -1, -1, 4294967295, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize, java.util.zip.ZipException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCrc и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean shouldAddZip64Extra(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, org.apache.commons.compress.archivers.zip.Zip64Mode arg1) {
        // Байткод инструкций: 31
        // Числовые константы: 4294967295, 4294967295, -1
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64Mode.Always, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setComment(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLevel(int arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Invalid compression level: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.level, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasCompressionLevelChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMethod(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canWriteEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipMethod.getCode, org.apache.commons.compress.archivers.zip.ZipUtil.canHandleEntryData
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipMethod.IMPLODING, org.apache.commons.compress.archivers.zip.ZipMethod.UNSHRINKING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "No current entry"
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipUtil.checkRequestedFeatures, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$002, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeDeflated(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.zip.Deflater.finished, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$314, java.util.zip.Deflater.setInput, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.deflateUntilInputIsNeeded и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.def, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finish, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.destroy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void deflate() throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.zip.Deflater.deflate, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.def, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeLocalFileHeader(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 215
        // Числовые константы: 4, 4, 2, 4, 12 и еще 2
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, org.apache.commons.compress.archivers.zip.ZipEncoding.canEncode, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.getName, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.addUnicodeExtraFields, java.lang.Long.valueOf и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zipEncoding, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.createUnicodeExtraFields, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$UnicodeExtraFieldPolicy.NEVER, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.offsets, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addUnicodeExtraFields(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, boolean arg1, java.nio.ByteBuffer arg2) throws java.io.IOException {
        // Байткод инструкций: 68
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.createUnicodeExtraFields, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$UnicodeExtraFieldPolicy.ALWAYS, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zipEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeDataDescriptor(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 61
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCrc, org.apache.commons.compress.archivers.zip.ZipLong.getBytes, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasZip64Extra и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.DD_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeCentralFileHeader(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 320
        // Строковые константы: "archive's size exceeds the lim...", ""
        // Числовые константы: 4, 4294967295, 4294967295, 4294967295, 2 и еще 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut, java.util.Map.get, java.lang.Long.longValue, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasZip64Extra, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.CFH_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.written, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.offsets, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zip64Mode, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleZip64Extra(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 55
        // Числовые константы: 4294967295, 4294967295, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.getZip64Extra, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init>, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.setCompressedSize и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeCentralDirectoryEnd() throws java.io.IOException {
        // Байткод инструкций: 89
        // Строковые константы: "archive contains more than 655...", "archive's size exceeds the lim..."
        // Числовые константы: 65535, 4294967295, 65535, 4294967295, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut, java.util.List.size, org.apache.commons.compress.archivers.zip.Zip64RequiredException.<init>, java.lang.Math.min, org.apache.commons.compress.archivers.zip.ZipShort.getBytes и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EOCD_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.ZERO, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entries, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zip64Mode, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeZip64CentralDirectory() throws java.io.IOException {
        // Байткод инструкций: 94
        // Числовые константы: 4294967295, 4294967295, 65535, 44
        // Вызовы методов: java.util.List.size, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getBytes, org.apache.commons.compress.archivers.zip.ZipShort.getBytes и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zip64Mode, org.apache.commons.compress.archivers.zip.Zip64Mode.Never, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasUsedZip64, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.cdOffset, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.cdLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void writeOut(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void writeOut(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.RandomAccessFile.write, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void deflateUntilInputIsNeeded() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.zip.Deflater.needsInput, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.deflate
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.def
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeVersionNeededToExtractAndGeneralPurposeBits(int arg0, boolean arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.commons.compress.archivers.zip.GeneralPurposeBit.<init>, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useUTF8ForNames, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.useDataDescriptor, org.apache.commons.compress.archivers.zip.ZipShort.getBytes, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.writeOut
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.useUTF8Flag, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Stream has already been finish..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField getZip64Extra(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.access$502, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.addAsFirstExtraField
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.entry, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.hasUsedZip64, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasZip64Extra(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.commons.compress.archivers.zip.Zip64Mode getEffectiveZip64Mode(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zip64Mode, org.apache.commons.compress.archivers.zip.Zip64Mode.AsNeeded, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.Zip64Mode.Never
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.zip.ZipEncoding getEntryEncoding(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, org.apache.commons.compress.archivers.zip.ZipEncoding.canEncode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.zipEncoding, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.fallbackToUTF8, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer getName(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.getEntryEncoding, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, org.apache.commons.compress.archivers.zip.ZipEncoding.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void destroy() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.RandomAccessFile.close, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.raf, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
