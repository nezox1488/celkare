package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipEightByteInteger.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ZipEightByteInteger implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final int BYTE_1 = 1;
    private static final int BYTE_1_MASK = 65280;
    private static final int BYTE_1_SHIFT = 8;
    private static final int BYTE_2 = 2;
    private static final int BYTE_2_MASK = 16711680;
    private static final int BYTE_2_SHIFT = 16;
    private static final int BYTE_3 = 3;
    private static final long BYTE_3_MASK = 4278190080;
    private static final int BYTE_3_SHIFT = 24;
    private static final int BYTE_4 = 4;
    private static final long BYTE_4_MASK = 1095216660480;
    private static final int BYTE_4_SHIFT = 32;
    private static final int BYTE_5 = 5;
    private static final long BYTE_5_MASK = 280375465082880;
    private static final int BYTE_5_SHIFT = 40;
    private static final int BYTE_6 = 6;
    private static final long BYTE_6_MASK = 71776119061217280;
    private static final int BYTE_6_SHIFT = 48;
    private static final int BYTE_7 = 7;
    private static final long BYTE_7_MASK = 9151314442816847872;
    private static final int BYTE_7_SHIFT = 56;
    private static final int LEFTMOST_BIT_SHIFT = 63;
    private static final byte LEFTMOST_BIT = -128;
    private final java.math.BigInteger value;
    public static final org.apache.commons.compress.archivers.zip.ZipEightByteInteger ZERO;

    // ========== МЕТОДЫ ==========

    public ZipEightByteInteger(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.math.BigInteger.valueOf, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipEightByteInteger(java.math.BigInteger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipEightByteInteger(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipEightByteInteger(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getValue
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLongValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.longValue
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.math.BigInteger getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytes(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.valueOf, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytes(java.math.BigInteger arg0) {
        // Байткод инструкций: 99
        // Числовые константы: 255, 65280, 16711680, 4278190080, 1095216660480 и еще 3
        // Вызовы методов: java.math.BigInteger.longValue, java.math.BigInteger.testBit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getLongValue(byte[] arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getValue, java.math.BigInteger.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.math.BigInteger getValue(byte[] arg0, int arg1) {
        // Байткод инструкций: 118
        // Числовые константы: 9151314442816847872, 71776119061217280, 280375465082880, 1095216660480, 4278190080 и еще 3
        // Вызовы методов: java.math.BigInteger.valueOf, java.math.BigInteger.setBit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getLongValue(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getLongValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.math.BigInteger getValue(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getValue, java.math.BigInteger.equals
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.hashCode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "ZipEightByteInteger value: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
