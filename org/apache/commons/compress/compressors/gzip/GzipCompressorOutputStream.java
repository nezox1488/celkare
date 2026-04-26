package org.apache.commons.compress.compressors.gzip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/gzip/GzipCompressorOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GzipCompressorOutputStream extends org.apache.commons.compress.compressors.CompressorOutputStream {

    // ========== ПОЛЯ ==========
    private static final int FNAME = 8;
    private static final int FCOMMENT = 16;
    private final java.io.OutputStream out;
    private final java.util.zip.Deflater deflater;
    private final byte[] deflateBuffer;
    private boolean closed;
    private final java.util.zip.CRC32 crc;

    // ========== МЕТОДЫ ==========

    public GzipCompressorOutputStream(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipParameters.<init>, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GzipCompressorOutputStream(java.io.OutputStream arg0, org.apache.commons.compress.compressors.gzip.GzipParameters arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorOutputStream.<init>, java.util.zip.CRC32.<init>, org.apache.commons.compress.compressors.gzip.GzipParameters.getCompressionLevel, java.util.zip.Deflater.<init>, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.writeHeader
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflateBuffer, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.crc, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeHeader(org.apache.commons.compress.compressors.gzip.GzipParameters arg0) throws java.io.IOException {
        // Байткод инструкций: 112
        // Строковые константы: "ISO-8859-1", "ISO-8859-1"
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipParameters.getFilename, org.apache.commons.compress.compressors.gzip.GzipParameters.getComment, java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order, java.nio.ByteBuffer.putShort и другие...
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeTrailer() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order, java.util.zip.CRC32.getValue, java.nio.ByteBuffer.putInt, java.util.zip.Deflater.getTotalIn
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.crc, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Cannot write more data, the en..."
        // Вызовы методов: java.util.zip.Deflater.finished, java.io.IOException.<init>, java.util.zip.Deflater.setInput, java.util.zip.Deflater.needsInput, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflate
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void deflate() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.zip.Deflater.deflate, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflateBuffer, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.zip.Deflater.finished, java.util.zip.Deflater.finish, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflate, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.writeTrailer
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.finish, java.util.zip.Deflater.end, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.closed, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.deflater, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
