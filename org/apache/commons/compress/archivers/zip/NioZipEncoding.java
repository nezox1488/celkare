package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/NioZipEncoding.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NioZipEncoding implements org.apache.commons.compress.archivers.zip.ZipEncoding {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    public NioZipEncoding(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.NioZipEncoding.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canEncode(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, java.nio.charset.CharsetEncoder.canEncode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.NioZipEncoding.charset, java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.ByteBuffer encode(java.lang.String arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, java.nio.CharBuffer.wrap, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.NioZipEncoding.charset, java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onMalformedInput, java.nio.charset.CharsetDecoder.onUnmappableCharacter, java.nio.ByteBuffer.wrap, java.nio.charset.CharsetDecoder.decode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.NioZipEncoding.charset, java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
