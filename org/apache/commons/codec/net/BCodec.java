package org.apache.commons.codec.net;

// Декомпилировано с демаппингом из: org/apache/commons/codec/net/BCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BCodec extends org.apache.commons.codec.net.RFC1522Codec implements org.apache.commons.codec.StringEncoder, org.apache.commons.codec.StringDecoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    public BCodec() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.net.BCodec.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BCodec(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.net.RFC1522Codec.<init>
        // Доступ к полям: org.apache.commons.codec.net.BCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BCodec(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.codec.net.BCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getEncoding() {
        // Байткод инструкций: 2
        // Строковые константы: "B"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] doEncoding(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] doDecoding(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.binary.Base64.decodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.nio.charset.Charset arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.net.BCodec.encodeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.codec.net.BCodec.encodeText, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.EncoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.codec.net.BCodec.getCharset, org.apache.commons.codec.net.BCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.codec.net.BCodec.decodeText, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 30
        // Строковые константы: "Objects of type ", " cannot be encoded using BCode..."
        // Вызовы методов: org.apache.commons.codec.net.BCodec.encode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 30
        // Строковые константы: "Objects of type ", " cannot be decoded using BCode..."
        // Вызовы методов: org.apache.commons.codec.net.BCodec.decode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.BCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDefaultCharset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.name
        // Доступ к полям: org.apache.commons.codec.net.BCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
