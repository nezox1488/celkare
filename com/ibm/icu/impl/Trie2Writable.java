package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Trie2Writable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Trie2Writable extends com.ibm.icu.impl.Trie2 {

    // ========== ПОЛЯ ==========
    private static final int UTRIE2_MAX_INDEX_LENGTH = 65535;
    private static final int UTRIE2_MAX_DATA_LENGTH = 262140;
    private static final int UNEWTRIE2_INITIAL_DATA_LENGTH = 16384;
    private static final int UNEWTRIE2_MEDIUM_DATA_LENGTH = 131072;
    private static final int UNEWTRIE2_INDEX_2_NULL_OFFSET = 2656;
    private static final int UNEWTRIE2_INDEX_2_START_OFFSET = 2720;
    private static final int UNEWTRIE2_DATA_NULL_OFFSET = 192;
    private static final int UNEWTRIE2_DATA_START_OFFSET = 256;
    private static final int UNEWTRIE2_DATA_0800_OFFSET = 2176;
    private int[] index1;
    private int[] index2;
    private int[] data;
    private int index2Length;
    private int dataCapacity;
    private int firstFreeBlock;
    private int index2NullOffset;
    private boolean isCompacted;
    private int[] map;
    private boolean UTRIE2_DEBUG;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Trie2Writable(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Числовые константы: 35488, 34852
        // Вызовы методов: com.ibm.icu.impl.Trie2.<init>, com.ibm.icu.impl.Trie2Writable.init
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.UTRIE2_DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(int arg0, int arg1) {
        // Байткод инструкций: 229
        // Числовые константы: 1114112, 1114112, 34845
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.set и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.initialValue, com.ibm.icu.impl.Trie2Writable.errorValue, com.ibm.icu.impl.Trie2Writable.highStart, com.ibm.icu.impl.Trie2Writable.data, com.ibm.icu.impl.Trie2Writable.dataCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Trie2Writable(com.ibm.icu.impl.Trie2 arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 35488, 34852
        // Вызовы методов: com.ibm.icu.impl.Trie2.<init>, com.ibm.icu.impl.Trie2Writable.init, com.ibm.icu.impl.Trie2.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.UTRIE2_DEBUG, com.ibm.icu.impl.Trie2.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isInNullBlock(int arg0, boolean arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Character.isHighSurrogate
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.dataNullOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int allocIndex2Block() {
        // Байткод инструкций: 32
        // Строковые константы: "Internal error in Trie2 creati..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index2Length, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.index2NullOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getIndex2Block(int arg0, boolean arg1) {
        // Байткод инструкций: 35
        // Числовые константы: 55296, 56320
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.allocIndex2Block
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2NullOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int allocDataBlock(int arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "Internal error in Trie2 creati..."
        // Числовые константы: 131072, 131072, 1115264, 1115264
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.firstFreeBlock, com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.dataLength, com.ibm.icu.impl.Trie2Writable.dataCapacity, com.ibm.icu.impl.Trie2Writable.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void releaseDataBlock(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.firstFreeBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isWritableBlock(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.dataNullOffset, com.ibm.icu.impl.Trie2Writable.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setIndex2Entry(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.releaseDataBlock
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getDataBlock(int arg0, boolean arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.getIndex2Block, com.ibm.icu.impl.Trie2Writable.isWritableBlock, com.ibm.icu.impl.Trie2Writable.allocDataBlock, com.ibm.icu.impl.Trie2Writable.setIndex2Entry
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.Trie2Writable set(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid code point."
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Trie2Writable.set
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.fHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.Trie2Writable set(int arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.uncompact, com.ibm.icu.impl.Trie2Writable.getDataBlock
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.isCompacted, com.ibm.icu.impl.Trie2Writable.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void uncompact() {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.data, com.ibm.icu.impl.Trie2Writable.index2Length, com.ibm.icu.impl.Trie2Writable.dataCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeBlock(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillBlock(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 46
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Trie2Writable setRange(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 228
        // Строковые константы: "Invalid code point range."
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Trie2Writable.uncompact, com.ibm.icu.impl.Trie2Writable.getDataBlock, com.ibm.icu.impl.Trie2Writable.fillBlock, com.ibm.icu.impl.Trie2Writable.isInNullBlock и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.initialValue, com.ibm.icu.impl.Trie2Writable.fHash, com.ibm.icu.impl.Trie2Writable.isCompacted, com.ibm.icu.impl.Trie2Writable.dataNullOffset, com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Trie2Writable setRange(com.ibm.icu.impl.Trie2$Range arg0, boolean arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.getFromU16SingleLead, com.ibm.icu.impl.Trie2Writable.setForLeadSurrogateCodeUnit, com.ibm.icu.impl.Trie2Writable.setRange
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.fHash, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint, com.ibm.icu.impl.Trie2$Range.endCodePoint, com.ibm.icu.impl.Trie2Writable.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Trie2Writable setForLeadSurrogateCodeUnit(char arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.set
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.fHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int get(int arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.get
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.errorValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int get(int arg0, boolean arg1) {
        // Байткод инструкций: 66
        // Числовые константы: 55296, 56320, 55296, 56320
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.highStart, com.ibm.icu.impl.Trie2Writable.data, com.ibm.icu.impl.Trie2Writable.dataLength, com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFromU16SingleLead(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean equal_int(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findSameIndex2Block(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.equal_int
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findSameDataBlock(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.equal_int
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findHighStart(int arg0) {
        // Байткод инструкций: 113
        // Числовые константы: 1114112
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.initialValue, com.ibm.icu.impl.Trie2Writable.index2NullOffset, com.ibm.icu.impl.Trie2Writable.dataNullOffset, com.ibm.icu.impl.Trie2Writable.index1, com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void compactData() {
        // Байткод инструкций: 258
        // Строковые константы: "compacting UTrie2: count of 32..."
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.findSameDataBlock, com.ibm.icu.impl.Trie2Writable.equal_int, java.lang.Integer.valueOf, java.io.PrintStream.printf и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.dataLength, com.ibm.icu.impl.Trie2Writable.data, com.ibm.icu.impl.Trie2Writable.index2Length, com.ibm.icu.impl.Trie2Writable.index2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void compactIndex2() {
        // Байткод инструкций: 192
        // Строковые константы: "compacting UTrie2: count of 16..."
        // Числовые константы: 65536, 262140
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.findSameIndex2Block, com.ibm.icu.impl.Trie2Writable.equal_int, java.lang.Integer.valueOf, java.io.PrintStream.printf и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.map, com.ibm.icu.impl.Trie2Writable.highStart, com.ibm.icu.impl.Trie2Writable.index2Length, com.ibm.icu.impl.Trie2Writable.index2, com.ibm.icu.impl.Trie2Writable.index1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void compactTrie() {
        // Байткод инструкций: 147
        // Строковые константы: "UTrie2: highStart U+%04x  high...", "UTrie2: highStart U+%04x  coun..."
        // Числовые константы: 1114111, 1114112, 1114112, 65536, 65536 и еще 2
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.get, com.ibm.icu.impl.Trie2Writable.findHighStart, java.lang.Integer.valueOf, java.io.PrintStream.printf, com.ibm.icu.impl.Trie2Writable.setRange и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.errorValue, com.ibm.icu.impl.Trie2Writable.highStart, com.ibm.icu.impl.Trie2Writable.UTRIE2_DEBUG, java.lang.System.out, com.ibm.icu.impl.Trie2Writable.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Trie2_16 toTrie2_16() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.<init>, com.ibm.icu.impl.Trie2Writable.freeze
        // Доступ к полям: com.ibm.icu.impl.Trie2$ValueWidth.BITS_16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Trie2_32 toTrie2_32() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.Trie2_32.<init>, com.ibm.icu.impl.Trie2Writable.freeze
        // Доступ к полям: com.ibm.icu.impl.Trie2$ValueWidth.BITS_32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void freeze(com.ibm.icu.impl.Trie2 arg0, com.ibm.icu.impl.Trie2$ValueWidth arg1) {
        // Байткод инструкций: 422
        // Строковые константы: "Trie2 data is too large.", "\n\nIndex2 for BMP limit is ", "Index2 for UTF-8 2byte values ..." и еще 2
        // Числовые константы: 65536, 65535, 65535, 65535, 262140 и еще 5
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.compactTrie, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.Trie2$UTrie2Header.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2Writable.isCompacted, com.ibm.icu.impl.Trie2Writable.highStart, com.ibm.icu.impl.Trie2Writable.index2Length, com.ibm.icu.impl.Trie2$ValueWidth.BITS_16, com.ibm.icu.impl.Trie2Writable.dataNullOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
