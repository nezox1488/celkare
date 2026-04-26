package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/Hex.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Hex implements org.apache.commons.codec.BinaryEncoder, org.apache.commons.codec.BinaryDecoder {

    // ========== ПОЛЯ ==========
    public static final java.nio.charset.Charset DEFAULT_CHARSET;
    public static final java.lang.String DEFAULT_CHARSET_NAME = "UTF-8";
    private static final char[] DIGITS_LOWER;
    private static final char[] DIGITS_UPPER;
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    public static byte[] decodeHex(char[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 56
        // Строковые константы: "Odd number of characters."
        // Вызовы методов: org.apache.commons.codec.DecoderException.<init>, org.apache.commons.codec.binary.Hex.toDigit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] encodeHex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.Hex.encodeHex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] encodeHex(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.binary.Hex.encodeHex
        // Доступ к полям: org.apache.commons.codec.binary.Hex.DIGITS_LOWER, org.apache.commons.codec.binary.Hex.DIGITS_UPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static char[] encodeHex(byte[] arg0, char[] arg1) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String encodeHexString(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Hex.encodeHex, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static int toDigit(char arg0, int arg1) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 26
        // Строковые константы: "Illegal hexadecimal character ", " at index "
        // Вызовы методов: java.lang.Character.digit, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public Hex() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET, org.apache.commons.codec.binary.Hex.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Hex(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.binary.Hex.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Hex(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.codec.binary.Hex.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] decode(byte[] arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.codec.binary.Hex.getCharset, java.lang.String.<init>, java.lang.String.toCharArray, org.apache.commons.codec.binary.Hex.decodeHex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.toCharArray, org.apache.commons.codec.binary.Hex.decodeHex, java.lang.ClassCastException.getMessage, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] encode(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Hex.encodeHexString, org.apache.commons.codec.binary.Hex.getCharset, java.lang.String.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.codec.binary.Hex.getCharset, java.lang.String.getBytes, org.apache.commons.codec.binary.Hex.encodeHex, java.lang.ClassCastException.getMessage, org.apache.commons.codec.EncoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.binary.Hex.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCharsetName() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.name
        // Доступ к полям: org.apache.commons.codec.binary.Hex.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "[charsetName=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.codec.binary.Hex.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
