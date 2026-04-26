package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationData {

    // ========== ПОЛЯ ==========
    static final int REORDER_RESERVED_BEFORE_LATIN = 4110;
    static final int REORDER_RESERVED_AFTER_LATIN = 4111;
    static final int MAX_NUM_SPECIAL_REORDER_CODES = 8;
    private static final int[] EMPTY_INT_ARRAY;
    static final int JAMO_CE32S_LENGTH = 67;
    com.ibm.icu.impl.Trie2_32 trie;
    int[] ce32s;
    long[] ces;
    java.lang.String contexts;
    public com.ibm.icu.impl.coll.CollationData base;
    int[] jamoCE32s;
    public com.ibm.icu.impl.Normalizer2Impl nfcImpl;
    long numericPrimary;
    public boolean[] compressibleBytes;
    com.ibm.icu.text.UnicodeSet unsafeBackwardSet;
    public char[] fastLatinTable;
    char[] fastLatinTableHeader;
    int numScripts;
    char[] scriptsIndex;
    char[] scriptStarts;
    public long[] rootElements;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationData(com.ibm.icu.impl.Normalizer2Impl arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 301989888
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.jamoCE32s, com.ibm.icu.impl.coll.CollationData.numericPrimary, com.ibm.icu.impl.coll.CollationData.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCE32(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Trie2_32.get
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getCE32FromSupplementary(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Trie2_32.get
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isDigit(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.Collation.hasCE32Tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isUnsafeBackward(int arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.impl.coll.CollationData.isDigit
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.unsafeBackwardSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCompressibleLeadByte(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.compressibleBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCompressiblePrimary(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.isCompressibleLeadByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getCE32FromContexts(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.contexts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getIndirectCE32(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.isSpecialCE32, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.Collation.tagFromCE32, com.ibm.icu.impl.coll.Collation.indexFromCE32
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.$assertionsDisabled, com.ibm.icu.impl.coll.CollationData.ce32s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getFinalCE32(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.isSpecialCE32, com.ibm.icu.impl.coll.CollationData.getIndirectCE32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getCEFromOffsetCE32(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.Collation.getThreeBytePrimaryForOffsetData, com.ibm.icu.impl.coll.Collation.makeCE
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.ces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getSingleCE(int arg0) {
        // Байткод инструкций: 173
        // Строковые константы: "there is not exactly one colla...", "unexpected CE32 tag for U+%04X...", "there is not exactly one colla..." и еще 1
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.Collation.isSpecialCE32, com.ibm.icu.impl.coll.Collation.tagFromCE32, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.impl.coll.CollationData.ce32s, com.ibm.icu.impl.coll.CollationData.ces, com.ibm.icu.impl.coll.CollationData.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int getFCD16(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getFCD16
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getFirstPrimaryForGroup(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getScriptIndex
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLastPrimaryForGroup(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getScriptIndex
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getGroupForPrimary(long arg0) {
        // Байткод инструкций: 88
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts, com.ibm.icu.impl.coll.CollationData.numScripts, com.ibm.icu.impl.coll.CollationData.scriptsIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getScriptIndex(int arg0) {
        // Байткод инструкций: 36
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.numScripts, com.ibm.icu.impl.coll.CollationData.scriptsIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getEquivalentScripts(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getScriptIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.EMPTY_INT_ARRAY, com.ibm.icu.impl.coll.CollationData.numScripts, com.ibm.icu.impl.coll.CollationData.scriptsIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void makeReorderRanges(int[] arg0, com.ibm.icu.impl.coll.UVector32 arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.makeReorderRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void makeReorderRanges(int[] arg0, boolean arg1, com.ibm.icu.impl.coll.UVector32 arg2) {
        // Байткод инструкций: 491
        // Строковые константы: "setReorderCodes(): duplicate U...", "setReorderCodes(): UScript.DEF...", "setReorderCodes(): duplicate o..." и еще 3
        // Числовые константы: 65280, 65280, 65535
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.removeAllElements, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationData.addLowScriptRange, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.coll.CollationData.getScriptIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts, com.ibm.icu.impl.coll.CollationData.scriptsIndex, com.ibm.icu.impl.coll.CollationData.numScripts, com.ibm.icu.impl.coll.CollationData.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int addLowScriptRange(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // Числовые константы: 65280, 65280, 65280
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addHighScriptRange(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // Числовые константы: 65280, 65280, 65280
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.scriptStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String scriptCodeString(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "0x"
        // Вызовы методов: java.lang.Integer.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
