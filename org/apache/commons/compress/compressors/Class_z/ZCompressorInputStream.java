package org.apache.commons.compress.compressors.z;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/z/ZCompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ZCompressorInputStream extends org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream {

    // ========== ПОЛЯ ==========
    private static final int MAGIC_1 = 31;
    private static final int MAGIC_2 = 157;
    private static final int BLOCK_MODE_MASK = 128;
    private static final int MAX_CODE_SIZE_MASK = 31;
    private final boolean blockMode;
    private final int maxCodeSize;
    private long totalCodesRead;

    // ========== МЕТОДЫ ==========

    public ZCompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 64
        // Строковые константы: "Input is not in .Z format"
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.<init>, java.io.InputStream.read, java.io.IOException.<init>, org.apache.commons.compress.compressors.z.ZCompressorInputStream.setClearCode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.initializeTables и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.totalCodesRead, org.apache.commons.compress.compressors.z.ZCompressorInputStream.in, org.apache.commons.compress.compressors.z.ZCompressorInputStream.blockMode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.maxCodeSize, org.apache.commons.compress.compressors.z.ZCompressorInputStream.codeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearEntries() {
        // Байткод инструкций: 14
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.tableSize, org.apache.commons.compress.compressors.z.ZCompressorInputStream.blockMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int readNextCode() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.readNextCode
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.totalCodesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void reAlignReading() throws java.io.IOException {
        // Байткод инструкций: 37
        // Числовые константы: 8, 8, 8
        // Вызовы методов: org.apache.commons.compress.compressors.z.ZCompressorInputStream.readNextCode
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.totalCodesRead, org.apache.commons.compress.compressors.z.ZCompressorInputStream.bitsCached, org.apache.commons.compress.compressors.z.ZCompressorInputStream.bitsCachedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int addEntry(int arg0, byte arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.compress.compressors.z.ZCompressorInputStream.addEntry, org.apache.commons.compress.compressors.z.ZCompressorInputStream.reAlignReading
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.codeSize, org.apache.commons.compress.compressors.z.ZCompressorInputStream.tableSize, org.apache.commons.compress.compressors.z.ZCompressorInputStream.maxCodeSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int decompressNextSymbol() throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "Invalid %d bit code 0x%x"
        // Вызовы методов: org.apache.commons.compress.compressors.z.ZCompressorInputStream.readNextCode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.clearEntries, org.apache.commons.compress.compressors.z.ZCompressorInputStream.reAlignReading, org.apache.commons.compress.compressors.z.ZCompressorInputStream.addRepeatOfPreviousCode, java.lang.Integer.valueOf и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.z.ZCompressorInputStream.blockMode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.clearCode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.codeSize, org.apache.commons.compress.compressors.z.ZCompressorInputStream.previousCode, org.apache.commons.compress.compressors.z.ZCompressorInputStream.tableSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
