package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Trie2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Trie2 implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static com.ibm.icu.impl.Trie2$ValueMapper defaultValueMapper;
    com.ibm.icu.impl.Trie2$UTrie2Header header;
    char[] index;
    int data16;
    int[] data32;
    int indexLength;
    int dataLength;
    int index2NullOffset;
    int initialValue;
    int errorValue;
    int highStart;
    int highValueIndex;
    int dataNullOffset;
    int fHash;
    static final int UTRIE2_OPTIONS_VALUE_BITS_MASK = 15;
    static final int UTRIE2_SHIFT_1 = 11;
    static final int UTRIE2_SHIFT_2 = 5;
    static final int UTRIE2_SHIFT_1_2 = 6;
    static final int UTRIE2_OMITTED_BMP_INDEX_1_LENGTH = 32;
    static final int UTRIE2_CP_PER_INDEX_1_ENTRY = 2048;
    static final int UTRIE2_INDEX_2_BLOCK_LENGTH = 64;
    static final int UTRIE2_INDEX_2_MASK = 63;
    static final int UTRIE2_DATA_BLOCK_LENGTH = 32;
    static final int UTRIE2_DATA_MASK = 31;
    static final int UTRIE2_INDEX_SHIFT = 2;
    static final int UTRIE2_DATA_GRANULARITY = 4;
    static final int UTRIE2_INDEX_2_OFFSET = 0;
    static final int UTRIE2_LSCP_INDEX_2_OFFSET = 2048;
    static final int UTRIE2_LSCP_INDEX_2_LENGTH = 32;
    static final int UTRIE2_INDEX_2_BMP_LENGTH = 2080;
    static final int UTRIE2_UTF8_2B_INDEX_2_OFFSET = 2080;
    static final int UTRIE2_UTF8_2B_INDEX_2_LENGTH = 32;
    static final int UTRIE2_INDEX_1_OFFSET = 2112;
    static final int UTRIE2_MAX_INDEX_1_LENGTH = 512;
    static final int UTRIE2_BAD_UTF8_DATA_OFFSET = 128;
    static final int UTRIE2_DATA_START_OFFSET = 192;
    static final int UNEWTRIE2_INDEX_GAP_OFFSET = 2080;
    static final int UNEWTRIE2_INDEX_GAP_LENGTH = 576;
    static final int UNEWTRIE2_MAX_INDEX_2_LENGTH = 35488;
    static final int UNEWTRIE2_INDEX_1_LENGTH = 544;
    static final int UNEWTRIE2_MAX_DATA_LENGTH = 1115264;

    // ========== МЕТОДЫ ==========

    public Trie2() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.Trie2 createFromSerialized(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 252
        // Строковые константы: "Buffer does not contain a seri...", "UTrie2 serialized format error...", "UTrie2 serialized format error..."
        // Числовые константы: 1416784178
        // Вызовы методов: java.nio.ByteBuffer.order, com.ibm.icu.impl.Trie2$UTrie2Header.<init>, java.nio.ByteBuffer.getInt, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.getChar и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2$UTrie2Header.signature, java.nio.ByteOrder.BIG_ENDIAN, java.nio.ByteOrder.LITTLE_ENDIAN, com.ibm.icu.impl.Trie2$UTrie2Header.options, com.ibm.icu.impl.Trie2$UTrie2Header.indexLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getVersion(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 124
        // Строковые константы: "Input stream must support mark..."
        // Вызовы методов: java.io.InputStream.markSupported, java.lang.IllegalArgumentException.<init>, java.io.InputStream.mark, java.io.InputStream.read, java.io.InputStream.reset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int get(int arg0);

    public abstract int getFromU16SingleLead(char arg0);

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.impl.Trie2.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.Trie2$Range.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2.errorValue, com.ibm.icu.impl.Trie2.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.impl.Trie2.initHash, com.ibm.icu.impl.Trie2.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.Trie2$Range.hashCode
        // Доступ к полям: com.ibm.icu.impl.Trie2.fHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Trie2.iterator
        // Доступ к полям: com.ibm.icu.impl.Trie2.defaultValueMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator(com.ibm.icu.impl.Trie2$ValueMapper arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Trie2$Trie2Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iteratorForLeadSurrogate(char arg0, com.ibm.icu.impl.Trie2$ValueMapper arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2$Trie2Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iteratorForLeadSurrogate(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2$Trie2Iterator.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie2.defaultValueMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int serializeHeader(java.io.DataOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.io.DataOutputStream.writeInt, java.io.DataOutputStream.writeShort, java.io.DataOutputStream.writeChar и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2.header, com.ibm.icu.impl.Trie2$UTrie2Header.signature, com.ibm.icu.impl.Trie2$UTrie2Header.options, com.ibm.icu.impl.Trie2$UTrie2Header.indexLength, com.ibm.icu.impl.Trie2$UTrie2Header.shiftedDataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.Trie2$CharSequenceIterator charSequenceIterator(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2$CharSequenceIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int rangeEnd(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Math.min, com.ibm.icu.impl.Trie2.get
        // Доступ к полям: com.ibm.icu.impl.Trie2.highStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int initHash() {
        // Байткод инструкций: 2
        // Числовые константы: -2128831035
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashByte(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 16777619
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashUChar32(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.Trie2.hashByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashInt(int arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.Trie2.hashByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.Trie2.initHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Trie2.hashUChar32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Trie2.hashInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Trie2.hashByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
