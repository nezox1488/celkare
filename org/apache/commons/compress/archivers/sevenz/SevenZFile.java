package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/SevenZFile.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SevenZFile implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    static final int SIGNATURE_HEADER_SIZE = 32;
    private java.io.RandomAccessFile file;
    private final org.apache.commons.compress.archivers.sevenz.Archive archive;
    private int currentEntryIndex;
    private int currentFolderIndex;
    private java.io.InputStream currentFolderInputStream;
    private java.io.InputStream currentEntryInputStream;
    private byte[] password;
    static final byte[] sevenZSignature;

    // ========== МЕТОДЫ ==========

    public SevenZFile(java.io.File arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 72
        // Строковые константы: "r"
        // Вызовы методов: java.lang.Object.<init>, java.io.RandomAccessFile.<init>, org.apache.commons.compress.archivers.sevenz.SevenZFile.readHeaders, java.lang.System.arraycopy, java.io.RandomAccessFile.close и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryIndex, org.apache.commons.compress.archivers.sevenz.SevenZFile.currentFolderIndex, org.apache.commons.compress.archivers.sevenz.SevenZFile.currentFolderInputStream, org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryInputStream, org.apache.commons.compress.archivers.sevenz.SevenZFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SevenZFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.RandomAccessFile.close, java.util.Arrays.fill
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.file, org.apache.commons.compress.archivers.sevenz.SevenZFile.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.buildDecodingStream
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryIndex, org.apache.commons.compress.archivers.sevenz.SevenZFile.archive, org.apache.commons.compress.archivers.sevenz.Archive.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.sevenz.Archive readHeaders(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 168
        // Строковые константы: "Bad 7z signature", "Unsupported 7z version (%d,%d)", "cannot handle nextHeaderSize " и еще 2
        // Числовые константы: 4294967295, 32
        // Вызовы методов: java.io.RandomAccessFile.readFully, java.util.Arrays.equals, java.io.IOException.<init>, java.io.RandomAccessFile.readByte, java.lang.Byte.valueOf и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.file, org.apache.commons.compress.archivers.sevenz.SevenZFile.sevenZSignature, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderSize, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderOffset, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.archivers.sevenz.StartHeader readStartHeader(long arg0) throws java.io.IOException {
        // Байткод инструкций: 60
        // Числовые константы: 20, 20, 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.StartHeader.<init>, org.apache.commons.compress.archivers.sevenz.BoundedRandomAccessFileInputStream.<init>, org.apache.commons.compress.utils.CRC32VerifyingInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readLong и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.file, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderOffset, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderSize, org.apache.commons.compress.archivers.sevenz.StartHeader.nextHeaderCrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readHeader(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 53
        // Строковые константы: "Additional streams unsupported", "Badly terminated header"
        // Вызовы методов: java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readArchiveProperties, java.io.IOException.<init>, org.apache.commons.compress.archivers.sevenz.SevenZFile.readStreamsInfo, org.apache.commons.compress.archivers.sevenz.SevenZFile.readFilesInfo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readArchiveProperties(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readUint64, java.io.DataInput.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.DataInputStream readEncodedHeader(java.io.DataInputStream arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 115
        // Строковые константы: "Multi input/output stream code..."
        // Числовые константы: 32
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.readStreamsInfo, java.io.RandomAccessFile.seek, org.apache.commons.compress.archivers.sevenz.BoundedRandomAccessFileInputStream.<init>, org.apache.commons.compress.archivers.sevenz.Folder.getOrderedCoders, java.lang.Iterable.iterator и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.folders, org.apache.commons.compress.archivers.sevenz.Archive.packPos, org.apache.commons.compress.archivers.sevenz.SevenZFile.file, org.apache.commons.compress.archivers.sevenz.Archive.packSizes, org.apache.commons.compress.archivers.sevenz.Coder.numInStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readStreamsInfo(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "Badly terminated StreamsInfo"
        // Вызовы методов: java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readPackInfo, org.apache.commons.compress.archivers.sevenz.SevenZFile.readUnpackInfo, org.apache.commons.compress.archivers.sevenz.SevenZFile.readSubStreamsInfo, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.folders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readPackInfo(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 102
        // Строковые константы: "Badly terminated PackInfo (", ")"
        // Числовые константы: 4294967295
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.readUint64, java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readAllOrBits, java.util.BitSet.get, java.io.DataInput.readInt и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.packPos, org.apache.commons.compress.archivers.sevenz.Archive.packSizes, org.apache.commons.compress.archivers.sevenz.Archive.packCrcsDefined, org.apache.commons.compress.archivers.sevenz.Archive.packCrcs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readUnpackInfo(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 179
        // Строковые константы: "Expected kFolder, got ", "External unsupported", "Expected kCodersUnpackSize, go..." и еще 1
        // Числовые константы: 4294967295
        // Вызовы методов: java.io.DataInput.readUnsignedByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.folders, org.apache.commons.compress.archivers.sevenz.Folder.totalOutputStreams, org.apache.commons.compress.archivers.sevenz.Folder.unpackSizes, org.apache.commons.compress.archivers.sevenz.Folder.hasCrc, org.apache.commons.compress.archivers.sevenz.Folder.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readSubStreamsInfo(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 316
        // Строковые константы: "Badly terminated SubStreamsInf..."
        // Числовые константы: 4294967295
        // Вызовы методов: java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readUint64, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.<init>, java.util.BitSet.<init>, org.apache.commons.compress.archivers.sevenz.Folder.getUnpackSize и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.folders, org.apache.commons.compress.archivers.sevenz.Folder.numUnpackSubStreams, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.unpackSizes, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.hasCrc, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.crcs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.commons.compress.archivers.sevenz.Folder readFolder(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 281
        // Строковые константы: "Alternative methods are unsupp...", "Total output streams can't be ...", "Total input streams can't be l..." и еще 1
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.Folder.<init>, org.apache.commons.compress.archivers.sevenz.SevenZFile.readUint64, org.apache.commons.compress.archivers.sevenz.Coder.<init>, java.io.DataInput.readUnsignedByte, java.io.DataInput.readFully и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Coder.decompressionMethodId, org.apache.commons.compress.archivers.sevenz.Coder.numInStreams, org.apache.commons.compress.archivers.sevenz.Coder.numOutStreams, org.apache.commons.compress.archivers.sevenz.Coder.properties, org.apache.commons.compress.archivers.sevenz.Folder.coders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.BitSet readAllOrBits(java.io.DataInput arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.DataInput.readUnsignedByte, java.util.BitSet.<init>, java.util.BitSet.set, org.apache.commons.compress.archivers.sevenz.SevenZFile.readBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.BitSet readBits(java.io.DataInput arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.BitSet.<init>, java.io.DataInput.readUnsignedByte, java.util.BitSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readFilesInfo(java.io.DataInput arg0, org.apache.commons.compress.archivers.sevenz.Archive arg1) throws java.io.IOException {
        // Байткод инструкций: 527
        // Строковые константы: "Header format error: kEmptyStr...", "Header format error: kEmptyStr...", "Not implemented" и еще 10
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.readUint64, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.<init>, java.io.DataInput.readUnsignedByte, org.apache.commons.compress.archivers.sevenz.SevenZFile.readBits, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.subStreamsInfo, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.hasCrc, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.crcs, org.apache.commons.compress.archivers.sevenz.SubStreamsInfo.unpackSizes, org.apache.commons.compress.archivers.sevenz.Archive.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateStreamMap(org.apache.commons.compress.archivers.sevenz.Archive arg0) throws java.io.IOException {
        // Байткод инструкций: 186
        // Строковые константы: "Too few folders in archive"
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.StreamMap.<init>, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Archive.folders, org.apache.commons.compress.archivers.sevenz.StreamMap.folderFirstPackStreamIndex, org.apache.commons.compress.archivers.sevenz.Folder.packedStreams, org.apache.commons.compress.archivers.sevenz.Archive.packSizes, org.apache.commons.compress.archivers.sevenz.StreamMap.packStreamOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void buildDecodingStream() throws java.io.IOException {
        // Байткод инструкций: 125
        // Числовые константы: 32
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, org.apache.commons.compress.utils.BoundedInputStream.<init>, org.apache.commons.compress.archivers.sevenz.SevenZFile.drainPreviousEntry, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getContentMethods, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.setContentMethods и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.archive, org.apache.commons.compress.archivers.sevenz.Archive.streamMap, org.apache.commons.compress.archivers.sevenz.StreamMap.fileFolderIndex, org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryIndex, org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drainPreviousEntry() throws java.io.IOException {
        // Байткод инструкций: 16
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.skip, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.InputStream buildDecoderStack(org.apache.commons.compress.archivers.sevenz.Folder arg0, long arg1, int arg2, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry arg3) throws java.io.IOException {
        // Байткод инструкций: 89
        // Строковые константы: "Multi input/output stream code..."
        // Вызовы методов: java.io.RandomAccessFile.seek, org.apache.commons.compress.archivers.sevenz.BoundedRandomAccessFileInputStream.<init>, java.util.LinkedList.<init>, org.apache.commons.compress.archivers.sevenz.Folder.getOrderedCoders, java.lang.Iterable.iterator и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.file, org.apache.commons.compress.archivers.sevenz.SevenZFile.archive, org.apache.commons.compress.archivers.sevenz.Archive.packSizes, org.apache.commons.compress.archivers.sevenz.Coder.numInStreams, org.apache.commons.compress.archivers.sevenz.Coder.numOutStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "No current 7z entry"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZFile.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "No current 7z entry"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.currentEntryInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long readUint64(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: java.io.DataInput.readUnsignedByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 29
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZFile.sevenZSignature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
