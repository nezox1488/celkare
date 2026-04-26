package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/Base64.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Base64 extends org.apache.commons.codec.binary.BaseNCodec {

    // ========== ПОЛЯ ==========
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    static final byte[] CHUNK_SEPARATOR;
    private static final byte[] STANDARD_ENCODE_TABLE;
    private static final byte[] URL_SAFE_ENCODE_TABLE;
    private static final byte[] DECODE_TABLE;
    private static final int MASK_6BITS = 63;
    private final byte[] encodeTable;
    private final byte[] decodeTable;
    private final byte[] lineSeparator;
    private final int decodeSize;
    private final int encodeSize;

    // ========== МЕТОДЫ ==========

    public Base64() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>
        // Доступ к полям: org.apache.commons.codec.binary.Base64.CHUNK_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>
        // Доступ к полям: org.apache.commons.codec.binary.Base64.CHUNK_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64(int arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64(int arg0, byte[] arg1, boolean arg2) {
        // Байткод инструкций: 94
        // Строковые константы: "lineSeparator must not contain...", "]"
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.<init>, org.apache.commons.codec.binary.Base64.containsAlphabetOrPad, org.apache.commons.codec.binary.StringUtils.newStringUtf8, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.codec.binary.Base64.DECODE_TABLE, org.apache.commons.codec.binary.Base64.decodeTable, org.apache.commons.codec.binary.Base64.encodeSize, org.apache.commons.codec.binary.Base64.lineSeparator, org.apache.commons.codec.binary.Base64.decodeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isUrlSafe() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.codec.binary.Base64.encodeTable, org.apache.commons.codec.binary.Base64.URL_SAFE_ENCODE_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void encode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3) {
        // Байткод инструкций: 370
        // Строковые константы: "Impossible modulus "
        // Вызовы методов: org.apache.commons.codec.binary.Base64.ensureBufferSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.eof, org.apache.commons.codec.binary.BaseNCodec$Context.modulus, org.apache.commons.codec.binary.Base64.lineLength, org.apache.commons.codec.binary.Base64.encodeSize, org.apache.commons.codec.binary.BaseNCodec$Context.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3) {
        // Байткод инструкций: 211
        // Строковые константы: "Impossible modulus "
        // Вызовы методов: org.apache.commons.codec.binary.Base64.ensureBufferSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.eof, org.apache.commons.codec.binary.Base64.decodeSize, org.apache.commons.codec.binary.Base64.pad, org.apache.commons.codec.binary.Base64.DECODE_TABLE, org.apache.commons.codec.binary.BaseNCodec$Context.modulus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isArrayByteBase64(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.binary.Base64.isBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBase64(byte arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: org.apache.commons.codec.binary.Base64.DECODE_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBase64(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.binary.Base64.isBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBase64(byte[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.codec.binary.Base64.isBase64, org.apache.commons.codec.binary.Base64.isWhiteSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte[] encodeBase64(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String encodeBase64String(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64, org.apache.commons.codec.binary.StringUtils.newStringUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeBase64URLSafe(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String encodeBase64URLSafeString(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64, org.apache.commons.codec.binary.StringUtils.newStringUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeBase64Chunked(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeBase64(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeBase64(byte[] arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeBase64(byte[] arg0, boolean arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 55
        // Строковые константы: "Input array too big, the outpu...", ") than the specified maximum s..."
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>, org.apache.commons.codec.binary.Base64.getEncodedLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.codec.binary.Base64.CHUNK_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] decodeBase64(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>, org.apache.commons.codec.binary.Base64.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] decodeBase64(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.Base64.<init>, org.apache.commons.codec.binary.Base64.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.math.BigInteger decodeInteger(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.binary.Base64.decodeBase64, java.math.BigInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] encodeInteger(java.math.BigInteger arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "encodeInteger called with null..."
        // Вызовы методов: java.lang.NullPointerException.<init>, org.apache.commons.codec.binary.Base64.toIntegerBytes, org.apache.commons.codec.binary.Base64.encodeBase64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] toIntegerBytes(java.math.BigInteger arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.math.BigInteger.bitLength, java.math.BigInteger.toByteArray, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isInAlphabet(byte arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: org.apache.commons.codec.binary.Base64.decodeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
