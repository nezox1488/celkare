package org.apache.commons.codec.net;

// Декомпилировано с демаппингом из: org/apache/commons/codec/net/URLCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class URLCodec implements org.apache.commons.codec.BinaryEncoder, org.apache.commons.codec.BinaryDecoder, org.apache.commons.codec.StringEncoder, org.apache.commons.codec.StringDecoder {

    // ========== ПОЛЯ ==========
    static final int RADIX = 16;
    protected java.lang.String charset;
    protected static final byte ESCAPE_CHAR = 37;
    protected static final java.util.BitSet WWW_FORM_URL;

    // ========== МЕТОДЫ ==========

    public URLCodec() {
        // Байткод инструкций: 4
        // Строковые константы: "UTF-8"
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public URLCodec(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.net.URLCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final byte[] encodeUrl(java.util.BitSet arg0, byte[] arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.util.BitSet.get, java.io.ByteArrayOutputStream.write, java.lang.Character.forDigit, java.lang.Character.toUpperCase и другие...
        // Доступ к полям: org.apache.commons.codec.net.URLCodec.WWW_FORM_URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final byte[] decodeUrl(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 73
        // Строковые константы: "Invalid URL encoding: "
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.ByteArrayOutputStream.write, org.apache.commons.codec.net.Utils.digit16, org.apache.commons.codec.DecoderException.<init>, java.io.ByteArrayOutputStream.toByteArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] encode(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.encodeUrl
        // Доступ к полям: org.apache.commons.codec.net.URLCodec.WWW_FORM_URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] decode(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.decodeUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.net.URLCodec.encode, org.apache.commons.codec.binary.StringUtils.newStringUsAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.getDefaultCharset, org.apache.commons.codec.net.URLCodec.encode, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.EncoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.DecoderException, java.io.UnsupportedEncodingException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUsAscii, org.apache.commons.codec.net.URLCodec.decode, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.getDefaultCharset, org.apache.commons.codec.net.URLCodec.decode, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 40
        // Строковые константы: "Objects of type ", " cannot be URL encoded"
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.encode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 40
        // Строковые константы: "Objects of type ", " cannot be URL decoded"
        // Вызовы методов: org.apache.commons.codec.net.URLCodec.decode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDefaultCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.URLCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.URLCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
