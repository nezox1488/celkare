package org.apache.commons.compress.compressors.snappy;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/snappy/SnappyCompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SnappyCompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    private static final int TAG_MASK = 3;
    public static final int DEFAULT_BLOCK_SIZE = 32768;
    private final byte[] decompressBuf;
    private int writeIndex;
    private int readIndex;
    private final int blockSize;
    private final java.io.InputStream field42;
    private final int size;
    private int uncompressedBytesRemaining;
    private final byte[] oneByte;
    private boolean endReached;

    // ========== МЕТОДЫ ==========

    public SnappyCompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Числовые константы: 32768
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SnappyCompressorInputStream(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readSize
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.oneByte, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.endReached, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.in, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.blockSize, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.decompressBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.oneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() {
        // Байткод инструкций: 6
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.writeIndex, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.available, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.fill, java.lang.Math.min, java.lang.System.arraycopy, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.slideBuffer
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.endReached, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.decompressBuf, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readIndex, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void fill(int arg0) throws java.io.IOException {
        // Байткод инструкций: 144
        // Вызовы методов: java.lang.Math.min, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readOneByte, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readLiteralLength, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.expandLiteral, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.expandCopy и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.uncompressedBytesRemaining, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.endReached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void slideBuffer() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.decompressBuf, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.blockSize, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.writeIndex, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readLiteralLength(int arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readOneByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean expandLiteral(int arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Строковые константы: "Premature end of stream"
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.count, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.in, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.decompressBuf, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.writeIndex, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean expandCopy(long arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 139
        // Строковые константы: "Offset is larger than block si..."
        // Вызовы методов: java.io.IOException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.blockSize, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.decompressBuf, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.writeIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int readOneByte() throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "Premature end of stream"
        // Вызовы методов: java.io.InputStream.read, java.io.IOException.<init>, org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.count
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long readSize() throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.readOneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
