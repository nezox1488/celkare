package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipFile.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ZipFile implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private static final int HASH_SIZE = 509;
    static final int NIBLET_MASK = 15;
    static final int BYTE_SHIFT = 8;
    private static final int POS_0 = 0;
    private static final int POS_1 = 1;
    private static final int POS_2 = 2;
    private static final int POS_3 = 3;
    private final java.util.List entries;
    private final java.util.Map nameMap;
    private final java.lang.String encoding;
    private final org.apache.commons.compress.archivers.zip.ZipEncoding zipEncoding;
    private final java.lang.String archiveName;
    private final java.io.RandomAccessFile archive;
    private final boolean useUnicodeExtraFields;
    private boolean closed;
    private final byte[] DWORD_BUF;
    private final byte[] WORD_BUF;
    private final byte[] CFH_BUF;
    private final byte[] SHORT_BUF;
    private static final int CFH_LEN = 42;
    private static final long CFH_SIG;
    static final int MIN_EOCD_SIZE = 22;
    private static final int MAX_EOCD_SIZE = 65557;
    private static final int CFD_LOCATOR_OFFSET = 16;
    private static final int ZIP64_EOCDL_LENGTH = 20;
    private static final int ZIP64_EOCDL_LOCATOR_OFFSET = 8;
    private static final int ZIP64_EOCD_CFD_LOCATOR_OFFSET = 48;
    private static final long LFH_OFFSET_FOR_FILENAME_LENGTH = 26;
    private final java.util.Comparator OFFSET_COMPARATOR;

    // ========== МЕТОДЫ ==========

    public ZipFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "UTF8"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipFile(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Строковые константы: "UTF8"
        // Вызовы методов: java.io.File.<init>, org.apache.commons.compress.archivers.zip.ZipFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipFile(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.compress.archivers.zip.ZipFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipFile(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipFile(java.io.File arg0, java.lang.String arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 93
        // Строковые константы: "r"
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedList.<init>, java.util.HashMap.<init>, org.apache.commons.compress.archivers.zip.ZipFile$2.<init>, java.io.File.getAbsolutePath и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.entries, org.apache.commons.compress.archivers.zip.ZipFile.nameMap, org.apache.commons.compress.archivers.zip.ZipFile.DWORD_BUF, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipFile.CFH_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.RandomAccessFile.close
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.closed, org.apache.commons.compress.archivers.zip.ZipFile.archive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(org.apache.commons.compress.archivers.zip.ZipFile arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Enumeration getEntries() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.enumeration
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getEntriesInPhysicalOrder() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.toArray, java.util.Arrays.sort, java.util.Arrays.asList, java.util.Collections.enumeration
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.entries, org.apache.commons.compress.archivers.zip.ZipFile.OFFSET_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipArchiveEntry getEntry(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.get, java.util.LinkedList.getFirst
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.nameMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable getEntries(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.get, java.util.Collections.emptyList
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.nameMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable getEntriesInPhysicalOrder(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, java.util.LinkedList.toArray, java.util.Arrays.sort, java.util.Arrays.asList
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.nameMap, org.apache.commons.compress.archivers.zip.ZipFile.OFFSET_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canReadEntryData(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.canHandleEntryData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.InputStream getInputStream(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException, java.util.zip.ZipException {
        // Байткод инструкций: 84
        // Строковые константы: "Found unsupported compression ..."
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile$Entry.getOffsetEntry, org.apache.commons.compress.archivers.zip.ZipUtil.checkRequestedFeatures, org.apache.commons.compress.archivers.zip.ZipFile$OffsetEntry.access$000, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile$3.$SwitchMap$org$apache$commons$compress$archivers$zip$ZipMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUnixSymlink(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.isUnixSymlink, org.apache.commons.compress.archivers.zip.ZipFile.getInputStream, org.apache.commons.compress.utils.IOUtils.toByteArray, org.apache.commons.compress.archivers.zip.ZipEncoding.decode, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.zipEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 30
        // Строковые константы: "Cleaning up unclosed ZipFile f..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println, org.apache.commons.compress.archivers.zip.ZipFile.close
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.closed, java.lang.System.err, org.apache.commons.compress.archivers.zip.ZipFile.archiveName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map populateFromCentralDirectory() throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "central directory is empty, ca..."
        // Вызовы методов: java.util.HashMap.<init>, org.apache.commons.compress.archivers.zip.ZipFile.positionAtCentralDirectory, java.io.RandomAccessFile.readFully, org.apache.commons.compress.archivers.zip.ZipLong.getValue, org.apache.commons.compress.archivers.zip.ZipFile.startsWithLocalFileHeader
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipFile.CFH_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readCentralDirectoryEntry(java.util.Map arg0) throws java.io.IOException {
        // Байткод инструкций: 197
        // Вызовы методов: java.io.RandomAccessFile.readFully, org.apache.commons.compress.archivers.zip.ZipFile$OffsetEntry.<init>, org.apache.commons.compress.archivers.zip.ZipFile$Entry.<init>, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.ZipFile$Entry.setPlatform и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.CFH_BUF, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING, org.apache.commons.compress.archivers.zip.ZipFile.zipEncoding, org.apache.commons.compress.archivers.zip.ZipFile.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setSizesAndOffsetFromZip64Extra(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, org.apache.commons.compress.archivers.zip.ZipFile$OffsetEntry arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 101
        // Числовые константы: 4294967295, 4294967295, 4294967295, 65535
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getSize, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getCompressedSize, org.apache.commons.compress.archivers.zip.ZipFile$OffsetEntry.access$200, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.reparseCentralDirectoryData и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void positionAtCentralDirectory() throws java.io.IOException {
        // Байткод инструкций: 53
        // Числовые константы: 20, 20
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.positionAtEndOfCentralDirectoryRecord, java.io.RandomAccessFile.getFilePointer, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.readFully, java.util.Arrays.equals и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.ZIP64_EOCD_LOC_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void positionAtCentralDirectory64() throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "archive's ZIP64 end of central..."
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.skipBytes, java.io.RandomAccessFile.readFully, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getLongValue, java.io.RandomAccessFile.seek, java.util.Arrays.equals
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.DWORD_BUF, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.ZIP64_EOCD_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void positionAtCentralDirectory32() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.skipBytes, java.io.RandomAccessFile.readFully, org.apache.commons.compress.archivers.zip.ZipLong.getValue, java.io.RandomAccessFile.seek
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void positionAtEndOfCentralDirectoryRecord() throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "archive is not a ZIP archive"
        // Числовые константы: 22, 65557
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.tryToLocateSignature, java.util.zip.ZipException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.EOCD_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean tryToLocateSignature(long arg0, long arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 89
        // Вызовы методов: java.io.RandomAccessFile.length, java.lang.Math.max, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.RandomAccessFile.skipBytes, java.io.EOFException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resolveLocalFileHeaderData(java.util.Map arg0) throws java.io.IOException {
        // Байткод инструкций: 139
        // Строковые константы: "failed to skip file name in lo..."
        // Числовые константы: 26, 26, 2, 2
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.zip.ZipFile$Entry.getOffsetEntry, org.apache.commons.compress.archivers.zip.ZipFile$OffsetEntry.access$200 и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.entries, org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.SHORT_BUF, org.apache.commons.compress.archivers.zip.ZipFile.nameMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean startsWithLocalFileHeader() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.RandomAccessFile.seek, java.io.RandomAccessFile.readFully, java.util.Arrays.equals
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive, org.apache.commons.compress.archivers.zip.ZipFile.WORD_BUF, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.LFH_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.io.RandomAccessFile access$600(org.apache.commons.compress.archivers.zip.ZipFile arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile.archive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
