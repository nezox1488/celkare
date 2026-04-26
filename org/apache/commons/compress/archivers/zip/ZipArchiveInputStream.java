package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ZipArchiveInputStream extends org.apache.commons.compress.archivers.ArchiveInputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.zip.ZipEncoding zipEncoding;
    private final boolean useUnicodeExtraFields;
    private final java.io.InputStream field42;
    private final java.util.zip.Inflater inf;
    private final java.nio.ByteBuffer buf;
    private org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry current;
    private boolean closed;
    private boolean hitCentralDirectory;
    private java.io.ByteArrayInputStream lastStoredEntry;
    private boolean allowStoredEntriesWithDataDescriptor;
    private static final int LFH_LEN = 30;
    private static final int CFH_LEN = 46;
    private static final long TWO_EXP_32 = 4294967296;
    private final byte[] LFH_BUF;
    private final byte[] SKIP_BUF;
    private final byte[] SHORT_BUF;
    private final byte[] WORD_BUF;
    private final byte[] TWO_DWORD_BUF;
    private int entriesRead;
    private static final byte[] LFH;
    private static final byte[] CFH;
    private static final byte[] DD;

    // ========== МЕТОДЫ ==========

    public ZipArchiveInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UTF8"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipArchiveInputStream(java.io.InputStream arg0, java.lang.String arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 75
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.<init>, java.util.zip.Inflater.<init>, java.nio.ByteBuffer.allocate, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.getZipEncoding, java.nio.ByteBuffer.capacity и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.hitCentralDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipArchiveEntry getNextZipEntry() throws java.io.IOException {
        // Байткод инструкций: 308
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closeEntry, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFirstLocalFileHeader, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFully, org.apache.commons.compress.archivers.zip.ZipLong.<init>, org.apache.commons.compress.archivers.zip.ZipLong.equals и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.hitCentralDirectory, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.LFH_BUF, org.apache.commons.compress.archivers.zip.ZipLong.CFH_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readFirstLocalFileHeader(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFully, org.apache.commons.compress.archivers.zip.ZipLong.<init>, org.apache.commons.compress.archivers.zip.ZipLong.equals, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.DD_SIG, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature.SPLITTING, org.apache.commons.compress.archivers.zip.ZipLong.SINGLE_SEGMENT_SPLIT_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processZip64Extra(org.apache.commons.compress.archivers.zip.ZipLong arg0, org.apache.commons.compress.archivers.zip.ZipLong arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$402, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$200, org.apache.commons.compress.archivers.zip.ZipLong.equals и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID, org.apache.commons.compress.archivers.zip.ZipLong.ZIP64_MAGIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.getNextZipEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canReadEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.canHandleEntryData, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.supportsDataDescriptorFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 131
        // Строковые константы: "The stream is closed"
        // Вызовы методов: java.io.IOException.<init>, java.lang.ArrayIndexOutOfBoundsException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipUtil.checkRequestedFeatures, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.supportsDataDescriptorFor и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature.DATA_DESCRIPTOR, org.apache.commons.compress.archivers.zip.ZipMethod.UNSHRINKING, org.apache.commons.compress.archivers.zip.ZipMethod.IMPLODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readStored(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 110
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$200, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readStoredEntry, java.io.ByteArrayInputStream.read, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.lastStoredEntry, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readDeflated(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "This archive needs a preset di...", "Truncated ZIP file"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFromInflater, java.util.zip.Inflater.finished, java.util.zip.Inflater.needsDictionary, java.util.zip.ZipException.<init>, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readFromInflater(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.zip.Inflater.needsInput, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.fill, java.nio.ByteBuffer.limit, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$714, java.util.zip.Inflater.inflate и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.InputStream.close, java.util.zip.Inflater.end
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.read, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.SKIP_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.checksig, org.apache.commons.compress.archivers.zip.ZipLong.getBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.LFH_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EOCD_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.DD_SIG, org.apache.commons.compress.archivers.zip.ZipLong.SINGLE_SEGMENT_SPLIT_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean checksig(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void closeEntry() throws java.io.IOException {
        // Байткод инструкций: 96
        // Строковые константы: "The stream is closed"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$700, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$200 и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.lastStoredEntry, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drainCurrentEntryData() throws java.io.IOException {
        // Байткод инструкций: 60
        // Строковые константы: "Truncated ZIP entry: "
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$700, java.nio.ByteBuffer.array, java.nio.ByteBuffer.capacity и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long getBytesInflated() {
        // Байткод инструкций: 27
        // Числовые константы: 4294967296, 4294967296, 4294967296
        // Вызовы методов: java.util.zip.Inflater.getBytesRead, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$700
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int fill() throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "The stream is closed"
        // Вызовы методов: java.io.IOException.<init>, java.nio.ByteBuffer.array, java.io.InputStream.read, java.nio.ByteBuffer.limit, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.closed, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.inf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readFully(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count, java.io.EOFException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readDataDescriptor() throws java.io.IOException {
        // Байткод инструкций: 91
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFully, org.apache.commons.compress.archivers.zip.ZipLong.<init>, org.apache.commons.compress.archivers.zip.ZipLong.equals, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$100, org.apache.commons.compress.archivers.zip.ZipLong.getValue и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipLong.DD_SIG, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.TWO_DWORD_BUF, org.apache.commons.compress.archivers.zip.ZipLong.CFH_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean supportsDataDescriptorFor(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getGeneralPurposeBit, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.usesDataDescriptor, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.allowStoredEntriesWithDataDescriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void readStoredEntry() throws java.io.IOException {
        // Байткод инструкций: 80
        // Строковые константы: "Truncated ZIP file"
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.access$400, java.nio.ByteBuffer.array, java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.lastStoredEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean bufferContainsSignature(java.io.ByteArrayOutputStream arg0, int arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 149
        // Вызовы методов: java.nio.ByteBuffer.array, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.pushback, java.io.ByteArrayOutputStream.write, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readDataDescriptor и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.LFH, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.CFH, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.DD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int cacheBytesRead(java.io.ByteArrayOutputStream arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: java.nio.ByteBuffer.array, java.io.ByteArrayOutputStream.write, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void pushback(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.PushbackInputStream.unread, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.pushedBackBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipRemainderOfArchive() throws java.io.IOException {
        // Байткод инструкций: 25
        // Числовые константы: 16
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.realSkip, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.findEocdRecord, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readFully, org.apache.commons.compress.archivers.zip.ZipShort.getValue
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.entriesRead, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.SHORT_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void findEocdRecord() throws java.io.IOException {
        // Байткод инструкций: 80
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.readOneByte, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.isFirstByteOfEocdSig и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EOCD_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void realSkip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.SKIP_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readOneByte() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isFirstByteOfEocdSig(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EOCD_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$800(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry access$900(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1000(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
