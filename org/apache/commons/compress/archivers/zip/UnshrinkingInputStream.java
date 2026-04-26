package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/UnshrinkingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class UnshrinkingInputStream extends org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream {

    // ========== ПОЛЯ ==========
    private static final int MAX_CODE_SIZE = 13;
    private static final int MAX_TABLE_SIZE = 8192;
    private final boolean[] isUsed;

    // ========== МЕТОДЫ ==========

    public UnshrinkingInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.<init>, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.setClearCode, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.initializeTables
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.codeSize, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.prefixes, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.isUsed, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.clearCode, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.tableSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int addEntry(int arg0, byte arg1) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.addEntry
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.tableSize, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.isUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void partialClear() {
        // Байткод инструкций: 62
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.isUsed, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.prefixes, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.clearCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int decompressNextSymbol() throws java.io.IOException {
        // Байткод инструкций: 93
        // Строковые константы: "Unexpected EOF;", "Attempt to increase code size ...", "Invalid clear code subcode "
        // Вызовы методов: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.readNextCode, java.io.IOException.<init>, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.partialClear, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.clearCode, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.codeSize, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.tableSize, org.apache.commons.compress.archivers.zip.UnshrinkingInputStream.isUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
