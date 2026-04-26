package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipEncodingHelper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class ZipEncodingHelper {

    // ========== ПОЛЯ ==========
    private static final java.util.Map simpleEncodings;
    private static final byte[] HEX_DIGITS;
    static final java.lang.String UTF8 = "UTF8";
    static final org.apache.commons.compress.archivers.zip.ZipEncoding UTF8_ZIP_ENCODING;

    // ========== МЕТОДЫ ==========

    public ZipEncodingHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.nio.ByteBuffer growBuffer(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.rewind, java.nio.ByteBuffer.capacity, java.nio.ByteBuffer.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void appendSurrogate(java.nio.ByteBuffer arg0, char arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.nio.ByteBuffer.put
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.HEX_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.compress.archivers.zip.ZipEncoding getZipEncoding(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.isUTF8, org.apache.commons.compress.archivers.zip.FallbackZipEncoding.<init>, java.util.Map.get, org.apache.commons.compress.archivers.zip.ZipEncodingHelper$SimpleEncodingHolder.getEncoding, java.nio.charset.Charset.forName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING, org.apache.commons.compress.archivers.zip.ZipEncodingHelper.simpleEncodings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isUTF8(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "file.encoding"
        // Вызовы методов: java.lang.System.getProperty, java.nio.charset.Charset.name, java.lang.String.equalsIgnoreCase, java.nio.charset.Charset.aliases, java.util.Set.iterator
        // Доступ к полям: org.apache.commons.compress.utils.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
