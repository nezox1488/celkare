package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/AlphabeticIndex.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class AlphabeticIndex implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String BASE = "?";
    private static final char CGJ = 847;
    private static final java.util.Comparator binaryCmp;
    private final com.ibm.icu.text.RuleBasedCollator collatorOriginal;
    private final com.ibm.icu.text.RuleBasedCollator collatorPrimaryOnly;
    private com.ibm.icu.text.RuleBasedCollator collatorExternal;
    private final java.util.Comparator recordComparator;
    private final java.util.List firstCharsInScripts;
    private final com.ibm.icu.text.UnicodeSet initialLabels;
    private java.util.List inputList;
    private com.ibm.icu.text.AlphabeticIndex$BucketList buckets;
    private java.lang.String overflowLabel;
    private java.lang.String underflowLabel;
    private java.lang.String inflowLabel;
    private int maxLabelCount;
    private static final int GC_LU_MASK = 2;
    private static final int GC_LL_MASK = 4;
    private static final int GC_LT_MASK = 8;
    private static final int GC_LM_MASK = 16;
    private static final int GC_LO_MASK = 32;
    private static final int GC_L_MASK = 62;
    private static final int GC_CN_MASK = 1;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public AlphabeticIndex(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AlphabeticIndex(java.util.Locale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.AlphabeticIndex.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AlphabeticIndex(com.ibm.icu.text.RuleBasedCollator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private AlphabeticIndex(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.RuleBasedCollator arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "…", "…", "…" и еще 3
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.AlphabeticIndex$1.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.Collator.getInstance, com.ibm.icu.text.RuleBasedCollator.cloneAsThawed и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.recordComparator, com.ibm.icu.text.AlphabeticIndex.initialLabels, com.ibm.icu.text.AlphabeticIndex.overflowLabel, com.ibm.icu.text.AlphabeticIndex.underflowLabel, com.ibm.icu.text.AlphabeticIndex.inflowLabel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.AlphabeticIndex addLabels(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.initialLabels, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex addLabels(com.ibm.icu.util.ULocale[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.addIndexExemplars
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex addLabels(java.util.Locale[] arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.AlphabeticIndex.addIndexExemplars
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex setOverflowLabel(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.overflowLabel, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUnderflowLabel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.underflowLabel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex setUnderflowLabel(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.underflowLabel, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getOverflowLabel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.overflowLabel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex setInflowLabel(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.inflowLabel, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getInflowLabel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.inflowLabel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxLabelCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.maxLabelCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.AlphabeticIndex setMaxLabelCount(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.maxLabelCount, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List initLabels() {
        // Байткод инструкций: 180
        // Вызовы методов: com.ibm.icu.text.Normalizer2.getNFKDInstance, java.util.ArrayList.<init>, java.util.List.get, java.util.List.size, com.ibm.icu.text.UnicodeSet.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.firstCharsInScripts, com.ibm.icu.text.AlphabeticIndex.initialLabels, com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly, com.ibm.icu.text.AlphabeticIndex.maxLabelCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String fixLabel(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "?", "?", "?" и еще 1
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addIndexExemplars(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "[?????????????????????????????..."
        // Числовые константы: 44032, 55203, 44032, 55203, 44032 и еще 13
        // Вызовы методов: com.ibm.icu.util.LocaleData.getExemplarSet, com.ibm.icu.text.UnicodeSet.isEmpty, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.cloneAsThawed, com.ibm.icu.text.UnicodeSet.containsSome и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.initialLabels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean addChineseIndexCharacters() {
        // Байткод инструкций: 77
        // Строковые константы: "?", "?"
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, java.lang.String.charAt, com.ibm.icu.text.RuleBasedCollator.internalAddContractions, com.ibm.icu.text.UnicodeSet.isEmpty, com.ibm.icu.text.UnicodeSet.addAll и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly, com.ibm.icu.text.AlphabeticIndex.initialLabels, com.ibm.icu.text.AlphabeticIndex.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String separated(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.String.length, com.ibm.icu.lang.UCharacter.isHighSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex$ImmutableIndex buildImmutableIndex() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.List.isEmpty, com.ibm.icu.text.AlphabeticIndex.createBucketList, com.ibm.icu.text.AlphabeticIndex$ImmutableIndex.<init>
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.inputList, com.ibm.icu.text.AlphabeticIndex.buckets, com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBucketLabels() {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.initBuckets, java.util.ArrayList.<init>, com.ibm.icu.text.AlphabeticIndex$BucketList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RuleBasedCollator getCollator() {
        // Байткод инструкций: 25
        // Строковые константы: "Collator cannot be cloned"
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.clone, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.collatorExternal, com.ibm.icu.text.AlphabeticIndex.collatorOriginal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.AlphabeticIndex addRecord(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.AlphabeticIndex$Record.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets, com.ibm.icu.text.AlphabeticIndex.inputList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBucketIndex(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.initBuckets, com.ibm.icu.text.AlphabeticIndex$BucketList.access$300
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets, com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.AlphabeticIndex clearRecords() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.isEmpty, java.util.List.clear
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.inputList, com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBucketCount() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.initBuckets, com.ibm.icu.text.AlphabeticIndex$BucketList.access$200
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRecordCount() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.inputList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.initBuckets, com.ibm.icu.text.AlphabeticIndex$BucketList.iterator
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initBuckets() {
        // Байткод инструкций: 116
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.createBucketList, java.util.List.isEmpty, java.util.Collections.sort, com.ibm.icu.text.AlphabeticIndex$BucketList.access$700, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.buckets, com.ibm.icu.text.AlphabeticIndex.inputList, com.ibm.icu.text.AlphabeticIndex.recordComparator, com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isOneLabelBetterThanOther(com.ibm.icu.text.Normalizer2 arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.Normalizer2.normalize, java.lang.String.length, java.lang.String.codePointCount, java.util.Comparator.compare и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.binaryCmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.ibm.icu.text.AlphabeticIndex$BucketList createBucketList() {
        // Байткод инструкций: 390
        // Строковые константы: "", "", "?" и еще 6
        // Числовые константы: 4294967295
        // Вызовы методов: com.ibm.icu.text.AlphabeticIndex.initLabels, com.ibm.icu.text.RuleBasedCollator.isAlternateHandlingShifted, com.ibm.icu.text.RuleBasedCollator.getVariableTop, java.util.ArrayList.<init>, com.ibm.icu.text.AlphabeticIndex.getUnderflowLabel и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly, com.ibm.icu.text.AlphabeticIndex$Bucket$LabelType.UNDERFLOW, com.ibm.icu.text.AlphabeticIndex.firstCharsInScripts, com.ibm.icu.text.AlphabeticIndex$Bucket$LabelType.INFLOW, com.ibm.icu.text.AlphabeticIndex$Bucket$LabelType.NORMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean hasMultiplePrimaryWeights(com.ibm.icu.text.RuleBasedCollator arg0, long arg1, java.lang.String arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.internalGetCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List getFirstCharactersInScripts() {
        // Байткод инструкций: 55
        // Строковые константы: "AlphabeticIndex requires scrip..."
        // Числовые константы: 64977
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.RuleBasedCollator.internalAddContractions, com.ibm.icu.text.UnicodeSet.isEmpty, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.collatorPrimaryOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.RuleBasedCollator access$100(com.ibm.icu.text.AlphabeticIndex arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.AlphabeticIndex.collatorOriginal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
