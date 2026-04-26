package org.apache.commons.codec.net;

// Декомпилировано с демаппингом из: org/apache/commons/codec/net/QuotedPrintableCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QuotedPrintableCodec implements org.apache.commons.codec.BinaryEncoder, org.apache.commons.codec.BinaryDecoder, org.apache.commons.codec.StringEncoder, org.apache.commons.codec.StringDecoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;
    private final boolean strict;
    private static final java.util.BitSet PRINTABLE_CHARS;
    private static final byte ESCAPE_CHAR = 61;
    private static final byte TAB = 9;
    private static final byte SPACE = 32;
    private static final byte CR = 13;
    private static final byte LF = 10;
    private static final int SAFE_LENGTH = 73;

    // ========== МЕТОДЫ ==========

    public QuotedPrintableCodec() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QuotedPrintableCodec(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.<init>
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QuotedPrintableCodec(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QuotedPrintableCodec(java.nio.charset.Charset arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.net.QuotedPrintableCodec.charset, org.apache.commons.codec.net.QuotedPrintableCodec.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QuotedPrintableCodec(java.lang.String arg0) throws java.nio.charset.IllegalCharsetNameException, java.lang.IllegalArgumentException, java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.codec.net.QuotedPrintableCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final int encodeQuotedPrintable(int arg0, java.io.ByteArrayOutputStream arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ByteArrayOutputStream.write, java.lang.Character.forDigit, java.lang.Character.toUpperCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getUnsignedOctet(int arg0, byte[] arg1) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int encodeByte(int arg0, boolean arg1, java.io.ByteArrayOutputStream arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable, java.io.ByteArrayOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isWhitespace(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final byte[] encodeQuotedPrintable(java.util.BitSet arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final byte[] encodeQuotedPrintable(java.util.BitSet arg0, byte[] arg1, boolean arg2) {
        // Байткод инструкций: 215
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.codec.net.QuotedPrintableCodec.getUnsignedOctet, java.util.BitSet.get, org.apache.commons.codec.net.QuotedPrintableCodec.encodeByte, org.apache.commons.codec.net.QuotedPrintableCodec.isWhitespace и другие...
        // Доступ к полям: org.apache.commons.codec.net.QuotedPrintableCodec.PRINTABLE_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final byte[] decodeQuotedPrintable(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 79
        // Строковые константы: "Invalid quoted-printable encod..."
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.codec.net.Utils.digit16, java.io.ByteArrayOutputStream.write, org.apache.commons.codec.DecoderException.<init>, java.io.ByteArrayOutputStream.toByteArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] encode(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable
        // Доступ к полям: org.apache.commons.codec.net.QuotedPrintableCodec.PRINTABLE_CHARS, org.apache.commons.codec.net.QuotedPrintableCodec.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] decode(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.getCharset, org.apache.commons.codec.net.QuotedPrintableCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0, java.nio.charset.Charset arg1) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUsAscii, org.apache.commons.codec.net.QuotedPrintableCodec.decode, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.DecoderException, java.io.UnsupportedEncodingException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUsAscii, org.apache.commons.codec.net.QuotedPrintableCodec.decode, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String decode(java.lang.String arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.getCharset, org.apache.commons.codec.net.QuotedPrintableCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 40
        // Строковые константы: "Objects of type ", " cannot be quoted-printable en..."
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.encode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 40
        // Строковые константы: "Objects of type ", " cannot be quoted-printable de..."
        // Вызовы методов: org.apache.commons.codec.net.QuotedPrintableCodec.decode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.net.QuotedPrintableCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDefaultCharset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.name
        // Доступ к полям: org.apache.commons.codec.net.QuotedPrintableCodec.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.net.QuotedPrintableCodec.encode, org.apache.commons.codec.binary.StringUtils.newStringUsAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.net.QuotedPrintableCodec.encode, org.apache.commons.codec.binary.StringUtils.newStringUsAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
