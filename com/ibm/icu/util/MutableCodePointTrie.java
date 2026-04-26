package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/MutableCodePointTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MutableCodePointTrie extends com.ibm.icu.util.CodePointMap implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final int MAX_UNICODE = 1114111;
    private static final int UNICODE_LIMIT = 1114112;
    private static final int BMP_LIMIT = 65536;
    private static final int ASCII_LIMIT = 128;
    private static final int I_LIMIT = 69632;
    private static final int BMP_I_LIMIT = 4096;
    private static final int ASCII_I_LIMIT = 8;
    private static final int SMALL_DATA_BLOCKS_PER_BMP_BLOCK = 4;
    private static final byte ALL_SAME = 0;
    private static final byte MIXED = 1;
    private static final byte SAME_AS = 2;
    private static final int INITIAL_DATA_LENGTH = 16384;
    private static final int MEDIUM_DATA_LENGTH = 131072;
    private static final int MAX_DATA_LENGTH = 1114112;
    private static final byte I3_NULL = 0;
    private static final byte I3_BMP = 1;
    private static final byte I3_16 = 2;
    private static final byte I3_18 = 3;
    private static final int INDEX_3_18BIT_BLOCK_LENGTH = 36;
    private int[] index;
    private int index3NullOffset;
    private int[] data;
    private int dataLength;
    private int dataNullOffset;
    private int origInitialValue;
    private int initialValue;
    private int errorValue;
    private int highStart;
    private int highValue;
    private char[] index16;
    private byte[] flags;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public MutableCodePointTrie(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 69632
        // Вызовы методов: com.ibm.icu.util.CodePointMap.<init>
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.index3NullOffset, com.ibm.icu.util.MutableCodePointTrie.data, com.ibm.icu.util.MutableCodePointTrie.dataNullOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.MutableCodePointTrie clone() {
        // Байткод инструкций: 108
        // Числовые константы: 65536, 69632, 69632
        // Вызовы методов: java.lang.Object.clone, [I.clone, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index3NullOffset, com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.MutableCodePointTrie fromCodePointMap(com.ibm.icu.util.CodePointMap arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.util.CodePointMap.get, com.ibm.icu.util.MutableCodePointTrie.<init>, com.ibm.icu.util.CodePointMap$Range.<init>, com.ibm.icu.util.CodePointMap.getRange, com.ibm.icu.util.CodePointMap$Range.getEnd и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clear() {
        // Байткод инструкций: 23
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.dataNullOffset, com.ibm.icu.util.MutableCodePointTrie.index3NullOffset, com.ibm.icu.util.MutableCodePointTrie.dataLength, com.ibm.icu.util.MutableCodePointTrie.origInitialValue, com.ibm.icu.util.MutableCodePointTrie.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int get(int arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 1114111
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.errorValue, com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.highValue, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int maybeFilterValue(int arg0, int arg1, int arg2, com.ibm.icu.util.CodePointMap$ValueFilter arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.CodePointMap$ValueFilter.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getRange(int arg0, com.ibm.icu.util.CodePointMap$ValueFilter arg1, com.ibm.icu.util.CodePointMap$Range arg2) {
        // Байткод инструкций: 249
        // Числовые константы: 1114111, 1114111, 1114111
        // Вызовы методов: com.ibm.icu.util.CodePointMap$ValueFilter.apply, com.ibm.icu.util.CodePointMap$Range.set, com.ibm.icu.util.MutableCodePointTrie.maybeFilterValue, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.highValue, com.ibm.icu.util.MutableCodePointTrie.initialValue, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeBlock(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "invalid code point"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.MutableCodePointTrie.ensureHighStart, com.ibm.icu.util.MutableCodePointTrie.getDataBlock
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillBlock(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRange(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 127
        // Строковые константы: "invalid code point range"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.MutableCodePointTrie.ensureHighStart, com.ibm.icu.util.MutableCodePointTrie.getDataBlock, com.ibm.icu.util.MutableCodePointTrie.fillBlock и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.CodePointTrie buildImmutable(com.ibm.icu.util.CodePointTrie$Type arg0, com.ibm.icu.util.CodePointTrie$ValueWidth arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "The type and valueWidth must b..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.MutableCodePointTrie.build, com.ibm.icu.util.MutableCodePointTrie.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void ensureHighStart(int arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 69632
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int allocDataBlock(int arg0) {
        // Байткод инструкций: 64
        // Числовые константы: 131072, 131072, 1114112, 1114112
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.dataLength, com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getDataBlock(int arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.allocDataBlock, java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.writeBlock и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void maskValues(int arg0) {
        // Байткод инструкций: 65
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.initialValue, com.ibm.icu.util.MutableCodePointTrie.errorValue, com.ibm.icu.util.MutableCodePointTrie.highValue, com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean equalBlocks(int[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean equalBlocks(char[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean equalBlocks(char[] arg0, int arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean allValuesSameAs(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int findSameBlock(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findAllSameBlock(int[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getOverlap(int[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getOverlap(char[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getOverlap(char[] arg0, int arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getAllSameOverlap(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isStartOfSomeFastBlock(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findHighStart() {
        // Байткод инструкций: 73
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.highValue, com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compactWholeDataBlocks(int arg0, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks arg1) {
        // Байткод инструкций: 230
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.allValuesSameAs, java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.getDataBlock, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.findOrAdd, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.add и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.data, com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compactData(int arg0, int[] arg1, int arg2, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks arg3) {
        // Байткод инструкций: 247
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.init, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.extend, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findAllSameBlock, com.ibm.icu.util.MutableCodePointTrie.isStartOfSomeFastBlock, com.ibm.icu.util.MutableCodePointTrie.findAllSameBlock и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.flags, com.ibm.icu.util.MutableCodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compactIndex(int arg0, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks arg1) {
        // Байткод инструкций: 888
        // Строковые константы: "The trie data exceeds limitati..."
        // Числовые константы: 65535, 65535, 65535, 196608, 196608 и еще 9
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.init, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.extend, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findBlock, java.util.Arrays.copyOf, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.index3NullOffset, com.ibm.icu.util.MutableCodePointTrie.index, com.ibm.icu.util.MutableCodePointTrie.dataNullOffset, com.ibm.icu.util.MutableCodePointTrie.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compactTrie(int arg0) {
        // Байткод инструкций: 175
        // Строковые константы: "The trie data exceeds limitati..."
        // Числовые константы: 1114111, 1114112, 262159, 1048575
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie.get, com.ibm.icu.util.MutableCodePointTrie.findHighStart, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.<init>, com.ibm.icu.util.MutableCodePointTrie.compactWholeDataBlocks и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie.$assertionsDisabled, com.ibm.icu.util.MutableCodePointTrie.highStart, com.ibm.icu.util.MutableCodePointTrie.highValue, com.ibm.icu.util.MutableCodePointTrie.initialValue, com.ibm.icu.util.MutableCodePointTrie.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.util.CodePointTrie build(com.ibm.icu.util.CodePointTrie$Type arg0, com.ibm.icu.util.CodePointTrie$ValueWidth arg1) {
        // Байткод инструкций: 524
        // Числовые константы: 65535, 65536, 65518
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$ValueWidth.ordinal, com.ibm.icu.util.MutableCodePointTrie.maskValues, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.MutableCodePointTrie.compactTrie, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$1.$SwitchMap$com$ibm$icu$util$CodePointTrie$ValueWidth, com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_32, com.ibm.icu.util.MutableCodePointTrie.index16, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(int[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100(char[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(char[] arg0, int arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.equalBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$300(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.allValuesSameAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
