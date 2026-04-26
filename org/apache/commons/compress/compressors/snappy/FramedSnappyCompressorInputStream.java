package org.apache.commons.compress.compressors.snappy;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/snappy/FramedSnappyCompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class FramedSnappyCompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    static final long MASK_OFFSET = 2726488792;
    private static final int STREAM_IDENTIFIER_TYPE = 255;
    private static final int COMPRESSED_CHUNK_TYPE = 0;
    private static final int UNCOMPRESSED_CHUNK_TYPE = 1;
    private static final int PADDING_CHUNK_TYPE = 254;
    private static final int MIN_UNSKIPPABLE_TYPE = 2;
    private static final int MAX_UNSKIPPABLE_TYPE = 127;
    private static final int MAX_SKIPPABLE_TYPE = 253;
    private static final byte[] SZ_SIGNATURE;
    private final java.io.PushbackInputStream field42;
    private org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream currentCompressedChunk;
    private final byte[] oneByte;
    private boolean endReached;
    private boolean inUncompressedChunk;
    private int uncompressedBytesRemaining;
    private long expectedChecksum;
    private final org.apache.commons.compress.compressors.snappy.PureJavaCrc32C checksum;

    // ========== МЕТОДЫ ==========

    public FramedSnappyCompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.<init>, java.io.PushbackInputStream.<init>, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readStreamIdentifier
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.oneByte, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.expectedChecksum, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.checksum, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.oneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.close, java.io.PushbackInputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.currentCompressedChunk, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readOnce, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readNextBlock
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.endReached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.PushbackInputStream.available, java.lang.Math.min, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.available
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.inUncompressedChunk, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.uncompressedBytesRemaining, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.currentCompressedChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readOnce(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Math.min, java.io.PushbackInputStream.read, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.count, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.getBytesRead, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.read и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.inUncompressedChunk, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.uncompressedBytesRemaining, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.currentCompressedChunk, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readNextBlock() throws java.io.IOException {
        // Байткод инструкций: 142
        // Строковые константы: "unskippable chunk with type ", " (hex ", ")" и еще 3
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.verifyLastChecksumAndReset, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readOneByte, java.io.PushbackInputStream.unread, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.pushedBackBytes, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readStreamIdentifier и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.inUncompressedChunk, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.endReached, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.uncompressedBytesRemaining, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.expectedChecksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long readCrc() throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "premature end of stream"
        // Числовые константы: 255
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.count, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long unmask(long arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 2726488792, 4294967295, 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int readSize() throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "premature end of stream"
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readOneByte, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void skipBlock() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "premature end of stream"
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.readSize, org.apache.commons.compress.utils.IOUtils.skip, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.count, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readStreamIdentifier() throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Not a framed Snappy stream"
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.count, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.matches, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readOneByte() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.PushbackInputStream.read, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.count
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void verifyLastChecksumAndReset() throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "Checksum verification failed"
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.getValue, java.io.IOException.<init>, org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.reset
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.expectedChecksum, org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.System.arraycopy, java.util.Arrays.equals
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream.SZ_SIGNATURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
