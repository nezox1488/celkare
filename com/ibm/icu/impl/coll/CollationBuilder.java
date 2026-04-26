package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationBuilder extends com.ibm.icu.impl.coll.CollationRuleParser$Sink {

    // ========== ПОЛЯ ==========
    private static final boolean DEBUG = 0;
    private static final com.ibm.icu.text.UnicodeSet COMPOSITES;
    private static final int MAX_INDEX = 1048575;
    private static final int HAS_BEFORE2 = 64;
    private static final int HAS_BEFORE3 = 32;
    private static final int IS_TAILORED = 8;
    private com.ibm.icu.text.Normalizer2 nfd;
    private com.ibm.icu.text.Normalizer2 fcd;
    private com.ibm.icu.impl.Normalizer2Impl nfcImpl;
    private com.ibm.icu.impl.coll.CollationTailoring base;
    private com.ibm.icu.impl.coll.CollationData baseData;
    private com.ibm.icu.impl.coll.CollationRootElements rootElements;
    private long variableTop;
    private com.ibm.icu.impl.coll.CollationDataBuilder dataBuilder;
    private boolean fastLatinEnabled;
    private com.ibm.icu.text.UnicodeSet optimizeSet;
    private long[] ces;
    private int cesLength;
    private com.ibm.icu.impl.coll.UVector32 rootPrimaryIndexes;
    private com.ibm.icu.impl.coll.UVector64 nodes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationBuilder(com.ibm.icu.impl.coll.CollationTailoring arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser$Sink.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.Normalizer2.getNFDInstance, com.ibm.icu.impl.Norm2AllModes.getFCDNormalizer2, com.ibm.icu.impl.Norm2AllModes.getNFCInstance и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.optimizeSet, com.ibm.icu.impl.coll.CollationBuilder.ces, com.ibm.icu.impl.coll.CollationBuilder.nfd, com.ibm.icu.impl.coll.CollationBuilder.fcd, com.ibm.icu.impl.Norm2AllModes.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.coll.CollationTailoring parseAndBuild(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 124
        // Строковые константы: "missing root elements data, ta..."
        // Числовые константы: 44032, 55203
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.coll.CollationTailoring.<init>, com.ibm.icu.impl.coll.CollationRuleParser.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationRuleParser.setSink и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.baseData, com.ibm.icu.impl.coll.CollationData.rootElements, com.ibm.icu.impl.coll.CollationBuilder.base, com.ibm.icu.impl.coll.CollationTailoring.settings, com.ibm.icu.impl.coll.CollationSettings.variableTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addReset(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 352
        // Строковые константы: "reset position maps to too man...", "reset primary-before ignorable...", "reset primary-before first non..." и еще 3
        // Числовые константы: 65534, 49344, 4278321664
        // Вызовы методов: java.lang.CharSequence.length, java.lang.AssertionError.<init>, java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationBuilder.getSpecialResetPosition, com.ibm.icu.text.Normalizer2.normalize и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.ces, com.ibm.icu.impl.coll.CollationBuilder.cesLength, com.ibm.icu.impl.coll.CollationBuilder.nfd, com.ibm.icu.impl.coll.CollationBuilder.dataBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getWeight16Before(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 111
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.strengthFromNode, com.ibm.icu.impl.coll.CollationBuilder.isTailoredNode, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.weight16FromNode, com.ibm.icu.impl.coll.CollationBuilder.previousIndexFromNode и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nodes, com.ibm.icu.impl.coll.CollationBuilder.rootElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long getSpecialResetPosition(java.lang.CharSequence arg0) {
        // Байткод инструкций: 419
        // Строковые константы: "reset to [last implicit] not s...", "LDML forbids tailoring to U+FF..."
        // Числовые константы: 4278321664
        // Вызовы методов: java.lang.CharSequence.length, java.lang.AssertionError.<init>, java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationRuleParser$Position.ordinal, com.ibm.icu.impl.coll.CollationBuilder.findOrInsertNodeForRootCE и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRuleParser.POSITION_VALUES, com.ibm.icu.impl.coll.CollationBuilder$1.$SwitchMap$com$ibm$icu$impl$coll$CollationRuleParser$Position, com.ibm.icu.impl.coll.CollationBuilder.nodes, com.ibm.icu.impl.coll.CollationBuilder.rootElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void addRelation(int arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 225
        // Строковые константы: "", "contractions starting with con...", "contractions ending with conjo..." и еще 3
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.Normalizer2.normalize, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.Normalizer2Impl$Hangul.isJamoL и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.nfd, com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.cesLength, com.ibm.icu.impl.coll.CollationBuilder.ces, com.ibm.icu.impl.coll.CollationBuilder.dataBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findOrInsertNodeForCEs(int arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "tailoring relative to an unass..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.ceStrength, com.ibm.icu.impl.coll.CollationBuilder.isTempCE, com.ibm.icu.impl.coll.CollationBuilder.indexFromTempCE, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.cesLength, com.ibm.icu.impl.coll.CollationBuilder.ces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findOrInsertNodeForRootCE(long arg0, int arg1) {
        // Байткод инструкций: 60
        // Числовые константы: 192
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.findOrInsertNodeForPrimary, com.ibm.icu.impl.coll.CollationBuilder.findOrInsertWeakNode и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int binarySearchForRootPrimaryNode(int[] arg0, int arg1, long[] arg2, long arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findOrInsertNodeForPrimary(long arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.getBuffer, com.ibm.icu.impl.coll.UVector32.size, com.ibm.icu.impl.coll.UVector64.getBuffer, com.ibm.icu.impl.coll.CollationBuilder.binarySearchForRootPrimaryNode, com.ibm.icu.impl.coll.UVector32.elementAti
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.rootPrimaryIndexes, com.ibm.icu.impl.coll.CollationBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findOrInsertWeakNode(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 182
        // Числовые константы: 32, -33
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.size, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.findCommonNode, com.ibm.icu.impl.coll.UVector64.elementAti, com.ibm.icu.impl.coll.CollationBuilder.strengthFromNode и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int insertTailoredNodeAfter(int arg0, int arg1) {
        // Байткод инструкций: 70
        // Числовые константы: 8
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.size, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.findCommonNode, com.ibm.icu.impl.coll.UVector64.elementAti, com.ibm.icu.impl.coll.CollationBuilder.nextIndexFromNode и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int insertNodeBetween(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 79
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.previousIndexFromNode, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationBuilder.nextIndexFromNode, com.ibm.icu.impl.coll.UVector64.elementAti, com.ibm.icu.impl.coll.UVector64.size и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findCommonNode(int arg0, int arg1) {
        // Байткод инструкций: 111
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.UVector64.elementAti, com.ibm.icu.impl.coll.CollationBuilder.strengthFromNode, com.ibm.icu.impl.coll.CollationBuilder.nodeHasBefore2, com.ibm.icu.impl.coll.CollationBuilder.nodeHasBefore3 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setCaseBits(java.lang.CharSequence arg0) {
        // Байткод инструкций: 204
        // Числовые константы: 4311744768, -49153, 3, 32768
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.ceStrength, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.UTF16CollationIterator.<init>, com.ibm.icu.impl.coll.UTF16CollationIterator.fetchCEs, com.ibm.icu.impl.coll.UTF16CollationIterator.getCE и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.cesLength, com.ibm.icu.impl.coll.CollationBuilder.ces, com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void suppressContractions(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.coll.CollationDataBuilder.suppressContractions
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.dataBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void optimize(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.optimizeSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int addWithClosure(java.lang.CharSequence arg0, java.lang.CharSequence arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.addIfDifferent, com.ibm.icu.impl.coll.CollationBuilder.addOnlyClosure, com.ibm.icu.impl.coll.CollationBuilder.addTailComposites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addOnlyClosure(java.lang.CharSequence arg0, java.lang.CharSequence arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 107
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, com.ibm.icu.text.CanonicalIterator.<init>, com.ibm.icu.text.CanonicalIterator.next, com.ibm.icu.impl.coll.CollationBuilder.ignoreString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addTailComposites(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 129
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointBefore, com.ibm.icu.text.Normalizer2.getCombiningClass, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl$Hangul.isJamoL и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.nfd, com.ibm.icu.impl.coll.CollationBuilder.nfcImpl, com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.IS_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean mergeCompositeIntoString(java.lang.CharSequence arg0, int arg1, int arg2, java.lang.CharSequence arg3, java.lang.StringBuilder arg4, java.lang.StringBuilder arg5) {
        // Байткод инструкций: 237
        // Вызовы методов: java.lang.Character.codePointBefore, java.lang.Character.codePointAt, java.lang.AssertionError.<init>, java.lang.Character.offsetByCodePoints, java.lang.CharSequence.length и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.nfd, com.ibm.icu.impl.coll.CollationBuilder.fcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean equalSubSequences(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean ignorePrefix(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.isFCD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean ignoreString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.isFCD, java.lang.CharSequence.charAt, com.ibm.icu.impl.Normalizer2Impl$Hangul.isHangul
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isFCD(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer2.isNormalized
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.fcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void closeOverComposites() {
        // Байткод инструкций: 59
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.UnicodeSetIterator.<init>, com.ibm.icu.text.UnicodeSetIterator.next, java.lang.AssertionError.<init>, com.ibm.icu.text.Normalizer2.getDecomposition, com.ibm.icu.impl.coll.CollationDataBuilder.getCEs и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.COMPOSITES, com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.IS_STRING, com.ibm.icu.impl.coll.CollationBuilder.nfd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int addIfDifferent(java.lang.CharSequence arg0, java.lang.CharSequence arg1, long[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.coll.CollationDataBuilder.getCEs, com.ibm.icu.impl.coll.CollationBuilder.sameCEs, com.ibm.icu.impl.coll.CollationDataBuilder.encodeCEs, com.ibm.icu.impl.coll.CollationDataBuilder.addCE32
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.dataBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean sameCEs(long[] arg0, int arg1, long[] arg2, int arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final int alignWeightRight(int arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void makeTailoredCEs() {
        // Байткод инструкций: 445
        // Строковые константы: "quaternary tailoring gap too s...", "tertiary tailoring gap too sma...", "secondary tailoring gap too sm..." и еще 1
        // Числовые константы: 4294967295
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.<init>, com.ibm.icu.impl.coll.UVector64.getBuffer, com.ibm.icu.impl.coll.UVector32.size, com.ibm.icu.impl.coll.UVector32.elementAti, com.ibm.icu.impl.coll.CollationBuilder.weight32FromNode и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.nodes, com.ibm.icu.impl.coll.CollationBuilder.rootPrimaryIndexes, com.ibm.icu.impl.coll.CollationBuilder.rootElements, com.ibm.icu.impl.coll.CollationBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationBuilder.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int countTailoredNodes(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.strengthFromNode, com.ibm.icu.impl.coll.CollationBuilder.isTailoredNode, com.ibm.icu.impl.coll.CollationBuilder.nextIndexFromNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void finalizeCEs() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.coll.CollationDataBuilder.<init>, com.ibm.icu.impl.coll.CollationDataBuilder.initForTailoring, com.ibm.icu.impl.coll.UVector64.getBuffer, com.ibm.icu.impl.coll.CollationBuilder$CEFinalizer.<init>, com.ibm.icu.impl.coll.CollationDataBuilder.copyFrom
        // Доступ к полям: com.ibm.icu.impl.coll.CollationBuilder.baseData, com.ibm.icu.impl.coll.CollationBuilder.nodes, com.ibm.icu.impl.coll.CollationBuilder.dataBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long tempCEFromIndexAndStrength(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 4629700417037541376, 1040384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int indexFromTempCE(long arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 4629700417037541376, 1040384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strengthFromTempCE(long arg0) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isTempCE(long arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int indexFromTempCE32(int arg0) {
        // Байткод инструкций: 22
        // Числовые константы: 1077937696, 1040384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isTempCE32(int arg0) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int ceStrength(long arg0) {
        // Байткод инструкций: 34
        // Числовые константы: -72057594037927936, -16777216
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.isTempCE, com.ibm.icu.impl.coll.CollationBuilder.strengthFromTempCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long nodeFromWeight32(long arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long nodeFromWeight16(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long nodeFromPreviousIndex(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long nodeFromNextIndex(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long nodeFromStrength(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long weight32FromNode(long arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int weight16FromNode(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int previousIndexFromNode(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 1048575
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int nextIndexFromNode(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 1048575
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int strengthFromNode(long arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean nodeHasBefore2(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean nodeHasBefore3(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean nodeHasAnyBefore(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 96
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isTailoredNode(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static long changeNodePreviousIndex(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -281474708275201
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.nodeFromPreviousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long changeNodeNextIndex(long arg0, int arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -268435201
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.nodeFromNextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.isTempCE32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.indexFromTempCE32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$200(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.isTempCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$300(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationBuilder.indexFromTempCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
