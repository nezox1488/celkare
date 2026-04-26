package org.apache.commons.compress.compressors;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/CompressorStreamFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CompressorStreamFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String BZIP2 = "bzip2";
    public static final java.lang.String GZIP = "gz";
    public static final java.lang.String PACK200 = "pack200";
    public static final java.lang.String XZ = "xz";
    public static final java.lang.String LZMA = "lzma";
    public static final java.lang.String SNAPPY_FRAMED = "snappy-framed";
    public static final java.lang.String SNAPPY_RAW = "snappy-raw";
    public static final java.lang.String field191 = "z";
    private boolean decompressConcatenated;

    // ========== МЕТОДЫ ==========

    public CompressorStreamFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.CompressorStreamFactory.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDecompressConcatenated(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.compressors.CompressorStreamFactory.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.compressors.CompressorInputStream createCompressorInputStream(java.io.InputStream arg0) throws org.apache.commons.compress.compressors.CompressorException {
        // Байткод инструкций: 120
        // Строковые константы: "Stream must not be null.", "Mark is not supported.", "Failed to detect Compressor fr..." и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.InputStream.markSupported, java.io.InputStream.mark, org.apache.commons.compress.utils.IOUtils.readFully, java.io.InputStream.reset и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.CompressorStreamFactory.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.compressors.CompressorInputStream createCompressorInputStream(java.lang.String arg0, java.io.InputStream arg1) throws org.apache.commons.compress.compressors.CompressorException {
        // Байткод инструкций: 129
        // Строковые константы: "Compressor name and stream mus...", "gz", "bzip2" и еще 9
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.equalsIgnoreCase, org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.<init>, org.apache.commons.compress.compressors.xz.XZCompressorInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.CompressorStreamFactory.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.compressors.CompressorOutputStream createCompressorOutputStream(java.lang.String arg0, java.io.OutputStream arg1) throws org.apache.commons.compress.compressors.CompressorException {
        // Байткод инструкций: 79
        // Строковые константы: "Compressor name and stream mus...", "gz", "bzip2" и еще 5
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.equalsIgnoreCase, org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.<init>, org.apache.commons.compress.compressors.xz.XZCompressorOutputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
