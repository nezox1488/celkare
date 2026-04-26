package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationDataReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationDataReader {

    // ========== ПОЛЯ ==========
    static final int IX_INDEXES_LENGTH = 0;
    static final int IX_OPTIONS = 1;
    static final int IX_RESERVED2 = 2;
    static final int IX_RESERVED3 = 3;
    static final int IX_JAMO_CE32S_START = 4;
    static final int IX_REORDER_CODES_OFFSET = 5;
    static final int IX_REORDER_TABLE_OFFSET = 6;
    static final int IX_TRIE_OFFSET = 7;
    static final int IX_RESERVED8_OFFSET = 8;
    static final int IX_CES_OFFSET = 9;
    static final int IX_RESERVED10_OFFSET = 10;
    static final int IX_CE32S_OFFSET = 11;
    static final int IX_ROOT_ELEMENTS_OFFSET = 12;
    static final int IX_CONTEXTS_OFFSET = 13;
    static final int IX_UNSAFE_BWD_OFFSET = 14;
    static final int IX_FAST_LATIN_TABLE_OFFSET = 15;
    static final int IX_SCRIPTS_OFFSET = 16;
    static final int IX_COMPRESSIBLE_BYTES_OFFSET = 17;
    static final int IX_RESERVED18_OFFSET = 18;
    static final int IX_TOTAL_SIZE = 19;
    private static final com.ibm.icu.impl.coll.CollationDataReader$IsAcceptable IS_ACCEPTABLE;
    private static final int DATA_FORMAT = 1430482796;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static void read(com.ibm.icu.impl.coll.CollationTailoring arg0, java.nio.ByteBuffer arg1, com.ibm.icu.impl.coll.CollationTailoring arg2) throws java.io.IOException {
        // Байткод инструкций: 1233
        // Строковые константы: "Tailoring UCA version differs ...", "not enough bytes", "not enough indexes" и еще 24
        // Числовые константы: 1430482796, -65536, 4278190080, 4278190080, 4294967295 и еще 9
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeader, com.ibm.icu.impl.coll.CollationTailoring.getUCAVersion, com.ibm.icu.util.ICUException.<init>, java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataReader.IS_ACCEPTABLE, com.ibm.icu.impl.coll.CollationTailoring.version, com.ibm.icu.impl.coll.CollationTailoring.data, com.ibm.icu.impl.coll.CollationDataReader.$assertionsDisabled, com.ibm.icu.impl.coll.CollationData.numericPrimary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CollationDataReader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
