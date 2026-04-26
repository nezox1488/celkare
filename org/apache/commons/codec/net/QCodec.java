package org.apache.commons.codec.net;

// Декомпилировано с демаппингом из: org/apache/commons/codec/net/QCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QCodec extends org.apache.commons.codec.net.RFC1522Codec implements org.apache.commons.codec.StringEncoder, org.apache.commons.codec.StringDecoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;
    private static final java.util.BitSet PRINTABLE_CHARS;
    private static final byte BLANK = 32;
    private static final byte UNDERSCORE = 95;
    private boolean encodeBlanks;

    // ========== МЕТОДЫ ==========

    public QCodec() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.net.QCodec.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QCodec(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.codec.net.RFC1522Codec.<init>
        // Доступ к полям: org.apache.commons.codec.net.QCodec.encodeBlanks, org.apache.commons.codec.net.QCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QCodec(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.codec.net.QCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getEncoding() {
        // Байткод инструкций: 2
        // Строковые константы: "Q"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] doEncoding(byte[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable
        // Доступ к полям: org.apache.commons.codec.net.QCodec.PRINTABLE_CHARS, org.apache.commons.codec.net.QCodec.encodeBlanks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] doDecoding(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 73
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.nio.charset.Charset arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.net.QCodec.encodeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.codec.net.QCodec.encodeText, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.EncoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.codec.net.QCodec.getCharset, org.apache.commons.codec.net.QCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.codec.net.QCodec.decodeText, java.io.UnsupportedEncodingException.getMessage, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 30
        // Строковые константы: "Objects of type ", " cannot be encoded using Q cod..."
        // Вызовы методов: org.apache.commons.codec.net.QCodec.encode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 30
        // Строковые константы: "Objects of type ", " cannot be decoded using Q cod..."
        // Вызовы методов: org.apache.commons.codec.net.QCodec.decode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.QCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDefaultCharset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.name
        // Доступ к полям: org.apache.commons.codec.net.QCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEncodeBlanks() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.QCodec.encodeBlanks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEncodeBlanks(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.codec.net.QCodec.encodeBlanks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
