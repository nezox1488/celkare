package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/SevenZOutputFile.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SevenZOutputFile implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final java.io.RandomAccessFile file;
    private final java.util.List files;
    private int numNonEmptyStreams;
    private final java.util.zip.CRC32 crc32;
    private final java.util.zip.CRC32 compressedCrc32;
    private long fileBytesWritten;
    private boolean finished;
    private org.apache.commons.compress.utils.CountingOutputStream currentOutputStream;
    private org.apache.commons.compress.utils.CountingOutputStream[] additionalCountingStreams;
    private java.lang.Iterable contentMethods;
    private final java.util.Map additionalSizes;

    // ========== МЕТОДЫ ==========

    public SevenZOutputFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 50
        // Строковые константы: "rw"
        // Числовые константы: 32
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.zip.CRC32.<init>, org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration.<init>, java.util.Collections.singletonList
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.numNonEmptyStreams, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.crc32, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.compressedCrc32, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.fileBytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentCompression(org.apache.commons.compress.archivers.sevenz.SevenZMethod arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration.<init>, java.util.Collections.singletonList, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.setContentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentMethods(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.reverse
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.contentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.finish, java.io.RandomAccessFile.close
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.finished, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.<init>, java.io.File.isDirectory, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.setDirectory, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.setName, java.io.File.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeArchiveEntry() throws java.io.IOException {
        // Байткод инструкций: 120
        // Вызовы методов: org.apache.commons.compress.utils.CountingOutputStream.flush, org.apache.commons.compress.utils.CountingOutputStream.close, java.util.List.size, java.util.List.get, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.setHasStream и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.currentOutputStream, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.fileBytesWritten, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.numNonEmptyStreams, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.crc32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.getCurrentOutputStream, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.getCurrentOutputStream, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "This archive has already been ..."
        // Числовые константы: 32, 4294967295
        // Вызовы методов: java.io.IOException.<init>, java.io.RandomAccessFile.getFilePointer, java.io.ByteArrayOutputStream.<init>, java.io.DataOutputStream.<init>, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeHeader и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.finished, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.file, org.apache.commons.compress.archivers.sevenz.SevenZFile.sevenZSignature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.OutputStream getCurrentOutputStream() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.setupFileOutputStream
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.currentOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.compress.utils.CountingOutputStream setupFileOutputStream() throws java.io.IOException {
        // Байткод инструкций: 86
        // Строковые константы: "No current 7z entry"
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalStateException.<init>, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile$OutputStreamWrapper.<init>, java.util.ArrayList.<init>, java.util.List.size и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.additionalCountingStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Iterable getContentMethods(org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getContentMethods
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.contentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeHeader(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.DataOutput.write, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeStreamsInfo, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeFilesInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeStreamsInfo(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writePackInfo, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeUnpackInfo, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeSubStreamsInfo, java.io.DataOutput.write
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.numNonEmptyStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePackInfo(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 75
        // Числовые константы: 4294967295
        // Вызовы методов: java.io.DataOutput.write, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeUint64, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.numNonEmptyStreams, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeUnpackInfo(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 127
        // Вызовы методов: java.io.DataOutput.write, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeUint64, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.numNonEmptyStreams, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.additionalSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFolder(java.io.DataOutput arg0, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.getContentMethods, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSingleCodec(org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration.getMethod, org.apache.commons.compress.archivers.sevenz.SevenZMethod.getId, org.apache.commons.compress.archivers.sevenz.Coders.findByMethod, org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration.getOptions, org.apache.commons.compress.archivers.sevenz.CoderBase.getOptionsAsProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSubStreamsInfo(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataOutput.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFilesInfo(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: java.io.DataOutput.write, java.util.List.size, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeUint64, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeFileEmptyStreams, org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.writeFileEmptyFiles
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileEmptyStreams(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 93
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream, java.io.DataOutput.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileEmptyFiles(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 91
        // Вызовы методов: java.util.BitSet.<init>, java.util.List.size, java.util.List.get, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isDirectory и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileAntiItems(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: java.util.BitSet.<init>, java.util.List.size, java.util.List.get, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.hasStream, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.isAntiItem и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileNames(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 53
        // Строковые константы: "UTF-16LE"
        // Вызовы методов: java.io.DataOutput.write, java.io.ByteArrayOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.write, java.util.List.iterator и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileCTimes(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 126
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getHasCreationDate, java.io.DataOutput.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileATimes(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 126
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getHasAccessDate, java.io.DataOutput.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileMTimes(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 126
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getHasLastModifiedDate, java.io.DataOutput.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeFileWindowsAttributes(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 125
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry.getHasWindowsAttributes, java.io.DataOutput.write и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeUint64(java.io.DataOutput arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 63
        // Числовые константы: 255
        // Вызовы методов: java.io.DataOutput.write и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeBits(java.io.DataOutput arg0, java.util.BitSet arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.BitSet.get, java.io.DataOutput.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Iterable reverse(java.lang.Iterable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.LinkedList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.LinkedList.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.zip.CRC32 access$100(org.apache.commons.compress.archivers.sevenz.SevenZOutputFile arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.crc32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.RandomAccessFile access$200(org.apache.commons.compress.archivers.sevenz.SevenZOutputFile arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.zip.CRC32 access$300(org.apache.commons.compress.archivers.sevenz.SevenZOutputFile arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.compressedCrc32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$408(org.apache.commons.compress.archivers.sevenz.SevenZOutputFile arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.fileBytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$414(org.apache.commons.compress.archivers.sevenz.SevenZOutputFile arg0, long arg1) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.SevenZOutputFile.fileBytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
