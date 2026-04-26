package org.apache.commons.compress.compressors.gzip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/gzip/GzipCompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GzipCompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    private static final int FHCRC = 2;
    private static final int FEXTRA = 4;
    private static final int FNAME = 8;
    private static final int FCOMMENT = 16;
    private static final int FRESERVED = 224;
    private final java.io.InputStream field42;
    private final boolean decompressConcatenated;
    private final byte[] buf;
    private int bufUsed;
    private java.util.zip.Inflater inf;
    private final java.util.zip.CRC32 crc;
    private int memberSize;
    private boolean endReached;
    private final byte[] oneByte;
    private final org.apache.commons.compress.compressors.gzip.GzipParameters parameters;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public GzipCompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GzipCompressorInputStream(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, java.util.zip.Inflater.<init>, java.util.zip.CRC32.<init>, org.apache.commons.compress.compressors.gzip.GzipParameters.<init>, java.io.InputStream.markSupported и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.buf, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.bufUsed, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.inf, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.crc, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.endReached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.compressors.gzip.GzipParameters getMetaData() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean init(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 189
        // Строковые константы: "Input is not in the .gz format", "Garbage after a valid .gz stre...", "Unsupported compression method..." и еще 4
        // Вызовы методов: java.lang.AssertionError.<init>, java.io.InputStream.read, java.io.IOException.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readUnsignedByte и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.$assertionsDisabled, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.decompressConcatenated, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.in, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.parameters, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.inf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private byte[] readToNull(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.DataInputStream.readUnsignedByte, java.io.ByteArrayOutputStream.write, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int readLittleEndianInt(java.io.DataInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataInputStream.readUnsignedByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.oneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 220
        // Строковые константы: "Gzip-compressed data is corrup...", "Gzip-compressed data is corrup...", "Gzip-compressed data is corrup..."
        // Вызовы методов: java.util.zip.Inflater.needsInput, java.io.InputStream.mark, java.io.InputStream.read, java.io.EOFException.<init>, java.util.zip.Inflater.setInput и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.endReached, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.inf, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.in, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.buf, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.bufUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.zip.Inflater.end, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.inf, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.in, java.lang.System.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
