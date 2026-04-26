package org.apache.commons.compress.compressors.snappy;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/snappy/PureJavaCrc32C.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class PureJavaCrc32C implements java.util.zip.Checksum {

    // ========== ПОЛЯ ==========
    private int crc;
    private static final int T8_0_start = 0;
    private static final int T8_1_start = 256;
    private static final int T8_2_start = 512;
    private static final int T8_3_start = 768;
    private static final int T8_4_start = 1024;
    private static final int T8_5_start = 1280;
    private static final int T8_6_start = 1536;
    private static final int T8_7_start = 1792;
    private static final int[] field66;

    // ========== МЕТОДЫ ==========

    public PureJavaCrc32C() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getValue() {
        // Байткод инструкций: 10
        // Числовые константы: -1, 4294967295
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 278
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.crc, org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void update(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.crc, org.apache.commons.compress.compressors.snappy.PureJavaCrc32C.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
