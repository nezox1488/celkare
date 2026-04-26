package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Normalizer2Impl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Normalizer2Impl {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.Normalizer2Impl$IsAcceptable IS_ACCEPTABLE;
    private static final int DATA_FORMAT = 1316121906;
    private static final com.ibm.icu.util.CodePointMap$ValueFilter segmentStarterMapper;
    public static final int MIN_YES_YES_WITH_CC = 65026;
    public static final int JAMO_VT = 65024;
    public static final int MIN_NORMAL_MAYBE_YES = 64512;
    public static final int JAMO_L = 2;
    public static final int INERT = 1;
    public static final int HAS_COMP_BOUNDARY_AFTER = 1;
    public static final int OFFSET_SHIFT = 1;
    public static final int DELTA_TCCC_0 = 0;
    public static final int DELTA_TCCC_1 = 2;
    public static final int DELTA_TCCC_GT_1 = 4;
    public static final int DELTA_TCCC_MASK = 6;
    public static final int DELTA_SHIFT = 3;
    public static final int MAX_DELTA = 64;
    public static final int IX_NORM_TRIE_OFFSET = 0;
    public static final int IX_EXTRA_DATA_OFFSET = 1;
    public static final int IX_SMALL_FCD_OFFSET = 2;
    public static final int IX_RESERVED3_OFFSET = 3;
    public static final int IX_TOTAL_SIZE = 7;
    public static final int IX_MIN_DECOMP_NO_CP = 8;
    public static final int IX_MIN_COMP_NO_MAYBE_CP = 9;
    public static final int IX_MIN_YES_NO = 10;
    public static final int IX_MIN_NO_NO = 11;
    public static final int IX_LIMIT_NO_NO = 12;
    public static final int IX_MIN_MAYBE_YES = 13;
    public static final int IX_MIN_YES_NO_MAPPINGS_ONLY = 14;
    public static final int IX_MIN_NO_NO_COMP_BOUNDARY_BEFORE = 15;
    public static final int IX_MIN_NO_NO_COMP_NO_MAYBE_CC = 16;
    public static final int IX_MIN_NO_NO_EMPTY = 17;
    public static final int IX_MIN_LCCC_CP = 18;
    public static final int IX_COUNT = 20;
    public static final int MAPPING_HAS_CCC_LCCC_WORD = 128;
    public static final int MAPPING_HAS_RAW_MAPPING = 64;
    public static final int MAPPING_LENGTH_MASK = 31;
    public static final int COMP_1_LAST_TUPLE = 32768;
    public static final int COMP_1_TRIPLE = 1;
    public static final int COMP_1_TRAIL_LIMIT = 13312;
    public static final int COMP_1_TRAIL_MASK = 32766;
    public static final int COMP_1_TRAIL_SHIFT = 9;
    public static final int COMP_2_TRAIL_SHIFT = 6;
    public static final int COMP_2_TRAIL_MASK = 65472;
    private com.ibm.icu.util.VersionInfo dataVersion;
    private int minDecompNoCP;
    private int minCompNoMaybeCP;
    private int minLcccCP;
    private int minYesNo;
    private int minYesNoMappingsOnly;
    private int minNoNo;
    private int minNoNoCompBoundaryBefore;
    private int minNoNoCompNoMaybeCC;
    private int minNoNoEmpty;
    private int limitNoNo;
    private int centerNoNoDelta;
    private int minMaybeYes;
    private com.ibm.icu.util.CodePointTrie$Fast16 normTrie;
    private java.lang.String maybeYesCompositions;
    private java.lang.String extraData;
    private byte[] smallFCD;
    private com.ibm.icu.util.CodePointTrie canonIterData;
    private java.util.ArrayList canonStartSets;
    private static final int CANON_NOT_SEGMENT_STARTER = -2147483648;
    private static final int CANON_HAS_COMPOSITIONS = 1073741824;
    private static final int CANON_HAS_SET = 2097152;
    private static final int CANON_VALUE_MASK = 2097151;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Normalizer2Impl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Normalizer2Impl load(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 212
        // Строковые константы: "Normalizer2 data: not enough i...", "Normalizer2 data: not enough b..."
        // Числовые константы: 1316121906, 64512
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeaderAndDataVersion, java.nio.ByteBuffer.getInt, com.ibm.icu.util.ICUUncheckedIOException.<init>, java.lang.AssertionError.<init>, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.IS_ACCEPTABLE, com.ibm.icu.impl.Normalizer2Impl.dataVersion, com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP, com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP, com.ibm.icu.impl.Normalizer2Impl.minLcccCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Normalizer2Impl load(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getRequiredData, com.ibm.icu.impl.Normalizer2Impl.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addLcccChars(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 63
        // Числовые константы: 64512, 65024
        // Вызовы методов: com.ibm.icu.util.CodePointMap$Range.<init>, com.ibm.icu.util.CodePointTrie$Fast16.getRange, com.ibm.icu.util.CodePointMap$Range.getEnd, com.ibm.icu.util.CodePointMap$Range.getValue, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.normTrie, com.ibm.icu.util.CodePointMap$RangeOption.FIXED_LEAD_SURROGATES, com.ibm.icu.impl.Normalizer2Impl.minNoNoCompNoMaybeCC, com.ibm.icu.impl.Normalizer2Impl.limitNoNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 93
        // Числовые константы: 44032, 55204, 55204
        // Вызовы методов: com.ibm.icu.util.CodePointMap$Range.<init>, com.ibm.icu.util.CodePointTrie$Fast16.getRange, com.ibm.icu.util.CodePointMap$Range.getEnd, com.ibm.icu.util.CodePointMap$Range.getValue, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.normTrie, com.ibm.icu.util.CodePointMap$RangeOption.FIXED_LEAD_SURROGATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addCanonIterPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.ensureCanonIterData, com.ibm.icu.util.CodePointMap$Range.<init>, com.ibm.icu.util.CodePointTrie.getRange, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.util.CodePointMap$Range.getEnd
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.canonIterData, com.ibm.icu.impl.Normalizer2Impl.segmentStarterMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.impl.Normalizer2Impl ensureCanonIterData() {
        // Байткод инструкций: 250
        // Числовые константы: -2147483648, 64512, 1073741824, 1073741824, -2147483648 и еще 2
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.<init>, java.util.ArrayList.<init>, com.ibm.icu.util.CodePointMap$Range.<init>, com.ibm.icu.util.CodePointTrie$Fast16.getRange, com.ibm.icu.util.CodePointMap$Range.getEnd и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.canonIterData, com.ibm.icu.impl.Normalizer2Impl.canonStartSets, com.ibm.icu.impl.Normalizer2Impl.normTrie, com.ibm.icu.util.CodePointMap$RangeOption.FIXED_LEAD_SURROGATES, com.ibm.icu.impl.Normalizer2Impl.minYesNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNorm16(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.isLeadSurrogate, com.ibm.icu.util.CodePointTrie$Fast16.get
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.normTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRawNorm16(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Fast16.get
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.normTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCompQuickCheck(int arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 65026
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isAlgorithmicNoNo(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.limitNoNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCompNo(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDecompYes(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getCC(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 64512
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getCCFromNormalYesOrMaybe, com.ibm.icu.impl.Normalizer2Impl.getCCFromNoNo
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNo, com.ibm.icu.impl.Normalizer2Impl.limitNoNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCCFromNormalYesOrMaybe(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCCFromYesOrMaybe(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 64512
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getCCFromNormalYesOrMaybe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCCFromYesOrMaybeCP(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.getCCFromYesOrMaybe
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFCD16(int arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.singleLeadMightHaveNonZeroFCD16, com.ibm.icu.impl.Normalizer2Impl.getFCD16FromNormData
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean singleLeadMightHaveNonZeroFCD16(int arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.smallFCD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getFCD16FromNormData(int arg0) {
        // Байткод инструкций: 93
        // Числовые константы: 64512, 65280
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.getCCFromNormalYesOrMaybe, com.ibm.icu.impl.Normalizer2Impl.mapAlgorithmic, com.ibm.icu.impl.Normalizer2Impl.getRawNorm16, com.ibm.icu.impl.Normalizer2Impl.isHangulLVT и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.limitNoNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes, com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getDecomposition(int arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.isMaybeOrNonZeroCC, com.ibm.icu.impl.Normalizer2Impl.isDecompNoAlgorithmic, com.ibm.icu.impl.Normalizer2Impl.mapAlgorithmic, com.ibm.icu.impl.Normalizer2Impl.getRawNorm16 и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP, com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRawDecomposition(int arg0) {
        // Байткод инструкций: 123
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.isDecompYes, com.ibm.icu.impl.Normalizer2Impl.isHangulLV, com.ibm.icu.impl.Normalizer2Impl.isHangulLVT, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCanonSegmentStarter(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.get
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.canonIterData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getCanonStartSet(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 79
        // Числовые константы: 2147483647, 2097151, 2097152, 1073741824, 44032
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.get, com.ibm.icu.text.UnicodeSet.clear, java.util.ArrayList.get, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.canonIterData, com.ibm.icu.impl.Normalizer2Impl.canonStartSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Appendable decompose(java.lang.CharSequence arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.decompose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void decompose(java.lang.CharSequence arg0, int arg1, int arg2, java.lang.StringBuilder arg3, int arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.setLength, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.<init>, com.ibm.icu.impl.Normalizer2Impl.decompose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int decompose(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg3) {
        // Байткод инструкций: 141
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CodePointTrie$Fast16.bmpGet, com.ibm.icu.impl.Normalizer2Impl.isMostDecompYesAndZeroCC, com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.isLeadSurrogate, java.lang.Character.isLowSurrogate и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP, com.ibm.icu.impl.Normalizer2Impl.normTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void decomposeAndAppend(java.lang.CharSequence arg0, boolean arg1, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg2) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.decompose, java.lang.Character.codePointAt, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.getCC и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean compose(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, boolean arg4, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg5) {
        // Байткод инструкций: 512
        // Числовые константы: 44032, 65024, 65026
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.append, java.lang.CharSequence.charAt, com.ibm.icu.util.CodePointTrie$Fast16.bmpGet, com.ibm.icu.impl.Normalizer2Impl.isCompYesAndZeroCC, com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.isLeadSurrogate и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP, com.ibm.icu.impl.Normalizer2Impl.normTrie, com.ibm.icu.impl.Normalizer2Impl.minNoNoCompBoundaryBefore, com.ibm.icu.impl.Normalizer2Impl.extraData, com.ibm.icu.impl.Normalizer2Impl.minNoNoEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int composeQuickCheck(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 202
        // Числовые константы: 65026
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.util.CodePointTrie$Fast16.bmpGet, com.ibm.icu.impl.Normalizer2Impl.isCompYesAndZeroCC, com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.isLeadSurrogate, java.lang.Character.isLowSurrogate и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP, com.ibm.icu.impl.Normalizer2Impl.normTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void composeAndAppend(java.lang.CharSequence arg0, boolean arg1, boolean arg2, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg3) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.isEmpty, com.ibm.icu.impl.Normalizer2Impl.findNextCompBoundary, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.getStringBuilder, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int makeFCD(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg3) {
        // Байткод инструкций: 247
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.Normalizer2Impl.singleLeadMightHaveNonZeroFCD16, com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.isLeadSurrogate, java.lang.Character.isLowSurrogate, java.lang.Character.toCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minLcccCP, com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void makeFCDAndAppend(java.lang.CharSequence arg0, boolean arg1, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg2) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.isEmpty, com.ibm.icu.impl.Normalizer2Impl.findNextFCDBoundary, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.getStringBuilder, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasDecompBoundaryBefore(int arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.singleLeadMightHaveNonZeroFCD16, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryBefore
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minLcccCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean norm16HasDecompBoundaryBefore(int arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 64512, 65024, 65280
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNoCompNoMaybeCC, com.ibm.icu.impl.Normalizer2Impl.limitNoNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasDecompBoundaryAfter(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.singleLeadMightHaveNonZeroFCD16, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryAfter
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean norm16HasDecompBoundaryAfter(int arg0) {
        // Байткод инструкций: 87
        // Числовые константы: 64512, 65024, 65280
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isHangulLVT, com.ibm.icu.impl.Normalizer2Impl.isMaybeOrNonZeroCC, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.limitNoNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDecompInert(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.isDecompYesAndZeroCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasCompBoundaryBefore(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryBefore
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasCompBoundaryAfter(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCompInert(int arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.isCompYesAndZeroCC, com.ibm.icu.impl.Normalizer2Impl.isInert, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasFCDBoundaryBefore(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.hasDecompBoundaryBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasFCDBoundaryAfter(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.hasDecompBoundaryAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFCDInert(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getFCD16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isMaybe(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65024
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isMaybeOrNonZeroCC(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isInert(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isJamoL(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isJamoVT(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 65024
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int hangulLVT() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNoMappingsOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isHangulLV(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isHangulLVT(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.hangulLVT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isCompYesAndZeroCC(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isDecompYesAndZeroCC(int arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 65024, 64512
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isMostDecompYesAndZeroCC(int arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 64512, 65024
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isDecompNoAlgorithmic(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.limitNoNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int getCCFromNoNo(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTrailCCFromCompYesAndZeroCC(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int mapAlgorithmic(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.centerNoNoDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCompositionsListForDecompYes(int arg0) {
        // Байткод инструкций: 26
        // Числовые константы: 64512, 64512
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCompositionsListForComposite(int arg0) {
        // Байткод инструкций: 22
        // Числовые константы: 64512
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minMaybeYes, com.ibm.icu.impl.Normalizer2Impl.maybeYesCompositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCompositionsListForMaybe(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minMaybeYes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCompositionsList(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isDecompYes, com.ibm.icu.impl.Normalizer2Impl.getCompositionsListForDecompYes, com.ibm.icu.impl.Normalizer2Impl.getCompositionsListForComposite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int decomposeShort(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, boolean arg4, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Character.codePointAt, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryBefore, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.decompose и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void decompose(int arg0, int arg1, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg2) {
        // Байткод инструкций: 99
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isMaybeOrNonZeroCC, com.ibm.icu.impl.Normalizer2Impl.getCCFromYesOrMaybe, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.append, com.ibm.icu.impl.Normalizer2Impl.mapAlgorithmic, com.ibm.icu.impl.Normalizer2Impl.getRawNorm16 и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.limitNoNo, com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int combine(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 131
        // Числовые константы: 65535, 32768, 65472, -65473
        // Вызовы методов: java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addComposites(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 66
        // Числовые константы: -65473, 32768
        // Вызовы методов: java.lang.String.charAt, com.ibm.icu.impl.Normalizer2Impl.getRawNorm16, com.ibm.icu.impl.Normalizer2Impl.getCompositionsListForComposite, com.ibm.icu.impl.Normalizer2Impl.addComposites, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.maybeYesCompositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recompose(com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 276
        // Числовые константы: 44032, 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.getStringBuilder, java.lang.StringBuilder.length, java.lang.StringBuilder.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.getNorm16 и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.maybeYesCompositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int composePair(int arg0, int arg1) {
        // Байткод инструкций: 118
        // Числовые константы: 44032, 64512, 64512, 1114111
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.isInert, com.ibm.icu.impl.Normalizer2Impl.isJamoL, com.ibm.icu.impl.Normalizer2Impl.isHangulLV, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minYesNoMappingsOnly, com.ibm.icu.impl.Normalizer2Impl.minMaybeYes, com.ibm.icu.impl.Normalizer2Impl.minYesNo, com.ibm.icu.impl.Normalizer2Impl.maybeYesCompositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean hasCompBoundaryBefore(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryBefore
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minCompNoMaybeCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean norm16HasCompBoundaryBefore(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isAlgorithmicNoNo
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minNoNoCompNoMaybeCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean hasCompBoundaryBefore(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Character.codePointAt, com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean norm16HasCompBoundaryAfter(int arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isTrailCC01ForCompBoundaryAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean hasCompBoundaryAfter(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Character.codePointBefore, com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isTrailCC01ForCompBoundaryAfter(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isInert, com.ibm.icu.impl.Normalizer2Impl.isDecompNoAlgorithmic, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findPreviousCompBoundary(java.lang.CharSequence arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Character.codePointBefore, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryAfter, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findNextCompBoundary(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Character.codePointAt, com.ibm.icu.util.CodePointTrie$Fast16.get, com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryBefore, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.norm16HasCompBoundaryAfter
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.normTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findPreviousFCDBoundary(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Character.codePointBefore, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryAfter, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryBefore
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minDecompNoCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findNextFCDBoundary(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Character.codePointAt, com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryBefore, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.norm16HasDecompBoundaryAfter
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.minLcccCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getPreviousTrailCC(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Character.codePointBefore, com.ibm.icu.impl.Normalizer2Impl.getFCD16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addToStartSet(com.ibm.icu.util.MutableCodePointTrie arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Числовые константы: 4194303, 2097152, 2097151, -2097152, 2097152 и еще 1
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.get, com.ibm.icu.util.MutableCodePointTrie.set, java.util.ArrayList.size, com.ibm.icu.text.UnicodeSet.<init>, java.util.ArrayList.add и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl.canonStartSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
