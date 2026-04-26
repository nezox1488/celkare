package org.apache.commons.codec.net;

// Декомпилировано с демаппингом из: org/apache/commons/codec/net/RFC1522Codec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class RFC1522Codec {

    // ========== ПОЛЯ ==========
    protected static final char SEP = 63;
    protected static final java.lang.String POSTFIX = "?=";
    protected static final java.lang.String PREFIX = "=?";

    // ========== МЕТОДЫ ==========

    RFC1522Codec() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String encodeText(java.lang.String arg0, java.nio.charset.Charset arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 48
        // Строковые константы: "=?", "?="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.codec.net.RFC1522Codec.getEncoding, java.lang.String.getBytes, org.apache.commons.codec.net.RFC1522Codec.doEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String encodeText(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.EncoderException, java.io.UnsupportedEncodingException {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.codec.net.RFC1522Codec.encodeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String decodeText(java.lang.String arg0) throws org.apache.commons.codec.DecoderException, java.io.UnsupportedEncodingException {
        // Байткод инструкций: 124
        // Строковые константы: "=?", "?=", "RFC 1522 violation: malformed ..." и еще 6
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.endsWith, org.apache.commons.codec.DecoderException.<init>, java.lang.String.length, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.String getEncoding();

    protected abstract byte[] doEncoding(byte[] arg0) throws org.apache.commons.codec.EncoderException;

    protected abstract byte[] doDecoding(byte[] arg0) throws org.apache.commons.codec.DecoderException;

}
