package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CodePointTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CodePointTrie extends com.ibm.icu.util.CodePointMap {

    // ========== ПОЛЯ ==========
    private static final int MAX_UNICODE = 1114111;
    private static final int ASCII_LIMIT = 128;
    static final int FAST_SHIFT = 6;
    static final int FAST_DATA_BLOCK_LENGTH = 64;
    private static final int FAST_DATA_MASK = 63;
    private static final int SMALL_MAX = 4095;
    private static final int ERROR_VALUE_NEG_DATA_OFFSET = 1;
    private static final int HIGH_VALUE_NEG_DATA_OFFSET = 2;
    private static final int BMP_INDEX_LENGTH = 1024;
    static final int SMALL_LIMIT = 4096;
    private static final int SMALL_INDEX_LENGTH = 64;
    static final int SHIFT_3 = 4;
    private static final int SHIFT_2 = 9;
    private static final int SHIFT_1 = 14;
    static final int SHIFT_2_3 = 5;
    static final int SHIFT_1_2 = 5;
    private static final int OMITTED_BMP_INDEX_1_LENGTH = 4;
    static final int INDEX_2_BLOCK_LENGTH = 32;
    static final int INDEX_2_MASK = 31;
    static final int CP_PER_INDEX_2_ENTRY = 512;
    static final int INDEX_3_BLOCK_LENGTH = 32;
    private static final int INDEX_3_MASK = 31;
    static final int SMALL_DATA_BLOCK_LENGTH = 16;
    static final int SMALL_DATA_MASK = 15;
    private static final int OPTIONS_DATA_LENGTH_MASK = 61440;
    private static final int OPTIONS_DATA_NULL_OFFSET_MASK = 3840;
    private static final int OPTIONS_RESERVED_MASK = 56;
    private static final int OPTIONS_VALUE_BITS_MASK = 7;
    static final int NO_INDEX3_NULL_OFFSET = 32767;
    static final int NO_DATA_NULL_OFFSET = 1048575;
    private final int[] ascii;
    private final char[] index;
    protected final com.ibm.icu.util.CodePointTrie$Data data;
    protected final int dataLength;
    protected final int highStart;
    private final int index3NullOffset;
    private final int dataNullOffset;
    private final int nullValue;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private CodePointTrie(char[] arg0, com.ibm.icu.util.CodePointTrie$Data arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.util.CodePointMap.<init>, com.ibm.icu.util.CodePointTrie$Data.getDataLength, com.ibm.icu.util.CodePointTrie$Data.getFromIndex и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.ascii, com.ibm.icu.util.CodePointTrie.index, com.ibm.icu.util.CodePointTrie.data, com.ibm.icu.util.CodePointTrie.dataLength, com.ibm.icu.util.CodePointTrie.highStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.CodePointTrie fromBinary(com.ibm.icu.util.CodePointTrie$Type arg0, com.ibm.icu.util.CodePointTrie$ValueWidth arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 344
        // Строковые константы: "Buffer too short for a CodePoi...", "Buffer does not contain a seri...", "CodePointTrie data header has ..." и еще 5
        // Числовые константы: 1416784179, 61440
        // Вызовы методов: java.nio.ByteBuffer.order, java.nio.ByteBuffer.remaining, com.ibm.icu.util.ICUUncheckedIOException.<init>, java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.getChar и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN, java.nio.ByteOrder.LITTLE_ENDIAN, com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie$Type.SMALL, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.ibm.icu.util.CodePointTrie$Type getType();

    public final com.ibm.icu.util.CodePointTrie$ValueWidth getValueWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Data.getValueWidth
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int get(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.cpIndex, com.ibm.icu.util.CodePointTrie$Data.getFromIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int asciiGet(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.ascii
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

    public final boolean getRange(int arg0, com.ibm.icu.util.CodePointMap$ValueFilter arg1, com.ibm.icu.util.CodePointMap$Range arg2) {
        // Байткод инструкций: 487
        // Числовые константы: 1114111, 1114111, 65535, 65535, 32768 и еще 2
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Data.getFromIndex, com.ibm.icu.util.CodePointMap$ValueFilter.apply, com.ibm.icu.util.CodePointMap$Range.set, com.ibm.icu.util.CodePointTrie.getType, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.highStart, com.ibm.icu.util.CodePointTrie.dataLength, com.ibm.icu.util.CodePointTrie.data, com.ibm.icu.util.CodePointTrie.nullValue, com.ibm.icu.util.CodePointTrie$Type.FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int toBinary(java.io.OutputStream arg0) {
        // Байткод инструкций: 106
        // Числовые константы: 1416784179, 983040, 983040
        // Вызовы методов: java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeInt, com.ibm.icu.util.CodePointTrie.getType, com.ibm.icu.util.CodePointTrie$Type.ordinal, com.ibm.icu.util.CodePointTrie.getValueWidth и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.dataLength, com.ibm.icu.util.CodePointTrie.dataNullOffset, com.ibm.icu.util.CodePointTrie.index, com.ibm.icu.util.CodePointTrie.index3NullOffset, com.ibm.icu.util.CodePointTrie.highStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int fastIndex(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int smallIndex(com.ibm.icu.util.CodePointTrie$Type arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.internalSmallIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie.highStart, com.ibm.icu.util.CodePointTrie.dataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int internalSmallIndex(com.ibm.icu.util.CodePointTrie$Type arg0, int arg1) {
        // Байткод инструкций: 125
        // Числовые константы: 65535, 32768, 196608
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie.$assertionsDisabled, com.ibm.icu.util.CodePointTrie.highStart, com.ibm.icu.util.CodePointTrie.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int cpIndex(int arg0);

    CodePointTrie(char[] arg0, com.ibm.icu.util.CodePointTrie$Data arg1, int arg2, int arg3, int arg4, com.ibm.icu.util.CodePointTrie$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
