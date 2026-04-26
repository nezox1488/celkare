package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipLong.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ZipLong implements java.lang.Cloneable, java.io.Serializable {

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
    private final long value;
    public static final org.apache.commons.compress.archivers.zip.ZipLong CFH_SIG;
    public static final org.apache.commons.compress.archivers.zip.ZipLong LFH_SIG;
    public static final org.apache.commons.compress.archivers.zip.ZipLong DD_SIG;
    static final org.apache.commons.compress.archivers.zip.ZipLong ZIP64_MAGIC;
    public static final org.apache.commons.compress.archivers.zip.ZipLong SINGLE_SEGMENT_SPLIT_MARKER;
    public static final org.apache.commons.compress.archivers.zip.ZipLong AED_SIG;

    // ========== МЕТОДЫ ==========

    public ZipLong(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipLong(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZipLong(byte[] arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.zip.ZipLong.getValue
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static byte[] getBytes(long arg0) {
        // Байткод инструкций: 43
        // Числовые константы: 255, 65280, 16711680, 4278190080
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getValue(byte[] arg0, int arg1) {
        // Байткод инструкций: 48
        // Числовые константы: 4278190080, 16711680, 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getValue(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "ZipLong value: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
