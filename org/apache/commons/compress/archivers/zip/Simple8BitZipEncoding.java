package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/Simple8BitZipEncoding.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class Simple8BitZipEncoding implements org.apache.commons.compress.archivers.zip.ZipEncoding {

    // ========== ПОЛЯ ==========
    private final char[] highChars;
    private final java.util.List reverseMapping;

    // ========== МЕТОДЫ ==========

    public Simple8BitZipEncoding(char[] arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, [C.clone, java.util.ArrayList.<init>, org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding$Simple8BitChar.<init>, java.util.List.add и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.highChars, org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.reverseMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char decodeByte(byte arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.highChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean canEncodeChar(char arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.encodeHighChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean pushEncodedChar(java.nio.ByteBuffer arg0, char arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.nio.ByteBuffer.put, org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.encodeHighChar
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding$Simple8BitChar.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding$Simple8BitChar encodeHighChar(char arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.reverseMapping, org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding$Simple8BitChar.unicode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canEncode(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.canEncodeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.ByteBuffer encode(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.length, java.nio.ByteBuffer.allocate, java.lang.String.charAt, java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.position и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.compress.archivers.zip.Simple8BitZipEncoding.decodeByte, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
