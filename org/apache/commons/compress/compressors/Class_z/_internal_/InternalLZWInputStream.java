package org.apache.commons.compress.compressors.z._internal_;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/z/_internal_/InternalLZWInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class InternalLZWInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    private final byte[] oneByte;
    protected final java.io.InputStream field42;
    protected int clearCode;
    protected int codeSize;
    protected int bitsCached;
    protected int bitsCachedSize;
    protected int previousCode;
    protected int tableSize;
    protected int[] prefixes;
    protected byte[] characters;
    private byte[] outputStack;
    private int outputStackLocation;

    // ========== МЕТОДЫ ==========

    protected InternalLZWInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.oneByte, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.clearCode, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.codeSize, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.bitsCached, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.bitsCachedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.read
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.oneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.readFromStack, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.decompressNextSymbol, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int decompressNextSymbol() throws java.io.IOException;

    protected abstract int addEntry(int arg0, byte arg1) throws java.io.IOException;

    protected void setClearCode(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.clearCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void initializeTables(int arg0) {
        // Байткод инструкций: 42
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.prefixes, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.characters, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStack, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStackLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int readNextCode() throws java.io.IOException {
        // Байткод инструкций: 60
        // Вызовы методов: java.io.InputStream.read и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.bitsCachedSize, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.codeSize, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.in, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.bitsCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int addEntry(int arg0, byte arg1, int arg2) {
        // Байткод инструкций: 30
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.tableSize, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.prefixes, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.characters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int addRepeatOfPreviousCode() throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "The first code can't be a refe..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.addEntry
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.previousCode, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.characters, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.prefixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int expandCodeToOutputStack(int arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.addEntry
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStack, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStackLocation, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.characters, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.prefixes, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.previousCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readFromStack(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Math.min, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStack, org.apache.commons.compress.compressors.z._internal_.InternalLZWInputStream.outputStackLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
