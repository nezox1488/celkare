package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LocaleDistance.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocaleDistance {

    // ========== ПОЛЯ ==========
    public static final int END_OF_SUBTAG = 128;
    public static final int DISTANCE_SKIP_SCRIPT = 128;
    private static final int DISTANCE_IS_FINAL = 256;
    private static final int DISTANCE_IS_FINAL_OR_SKIP_SCRIPT = 384;
    public static final int IX_DEF_LANG_DISTANCE = 0;
    public static final int IX_DEF_SCRIPT_DISTANCE = 1;
    public static final int IX_DEF_REGION_DISTANCE = 2;
    public static final int IX_MIN_REGION_DISTANCE = 3;
    public static final int IX_LIMIT = 4;
    private static final int ABOVE_THRESHOLD = 100;
    private static final boolean DEBUG_OUTPUT = 0;
    private final com.ibm.icu.util.BytesTrie trie;
    private final byte[] regionToPartitionsIndex;
    private final java.lang.String[] partitionArrays;
    private final java.util.Set paradigmLSRs;
    private final int defaultLanguageDistance;
    private final int defaultScriptDistance;
    private final int defaultRegionDistance;
    private final int minRegionDistance;
    private final int defaultDemotionPerDesiredLocale;
    public static final com.ibm.icu.impl.locale.LocaleDistance INSTANCE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private LocaleDistance(com.ibm.icu.impl.locale.LocaleDistance$Data arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "en", "Latn", "US" и еще 3
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.impl.locale.LSR.<init>, com.ibm.icu.impl.locale.LocaleDistance.getBestIndexAndDistance и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance$Data.trie, com.ibm.icu.impl.locale.LocaleDistance.trie, com.ibm.icu.impl.locale.LocaleDistance$Data.regionToPartitionsIndex, com.ibm.icu.impl.locale.LocaleDistance.regionToPartitionsIndex, com.ibm.icu.impl.locale.LocaleDistance$Data.partitionArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int testOnlyDistance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1, int arg2, com.ibm.icu.util.LocaleMatcher$FavorSubtag arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.locale.XLikelySubtags.makeMaximizedLsrFrom, com.ibm.icu.impl.locale.LocaleDistance.getBestIndexAndDistance
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBestIndexAndDistance(com.ibm.icu.impl.locale.LSR arg0, com.ibm.icu.impl.locale.LSR[] arg1, int arg2, com.ibm.icu.util.LocaleMatcher$FavorSubtag arg3) {
        // Байткод инструкций: 251
        // Вызовы методов: com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.impl.locale.LocaleDistance.trieNext, com.ibm.icu.util.BytesTrie.getState64, java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.resetToState64 и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.trie, com.ibm.icu.impl.locale.LSR.language, com.ibm.icu.impl.locale.LocaleDistance.$assertionsDisabled, com.ibm.icu.impl.locale.LocaleDistance.defaultLanguageDistance, com.ibm.icu.util.LocaleMatcher$FavorSubtag.SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getDesSuppScriptDistance(com.ibm.icu.util.BytesTrie arg0, long arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleDistance.trieNext, com.ibm.icu.util.BytesTrie.resetToState64, com.ibm.icu.util.BytesTrie.next, com.ibm.icu.util.BytesTrie$Result.hasValue, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.$assertionsDisabled, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getRegionPartitionsDistance(com.ibm.icu.util.BytesTrie arg0, long arg1, java.lang.String arg2, java.lang.String arg3, int arg4) {
        // Байткод инструкций: 160
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.util.BytesTrie.next, com.ibm.icu.util.BytesTrie$Result.hasNext, com.ibm.icu.util.BytesTrie$Result.hasValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getFallbackRegionDistance(com.ibm.icu.util.BytesTrie arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.BytesTrie.resetToState64, com.ibm.icu.util.BytesTrie.next, com.ibm.icu.util.BytesTrie$Result.hasValue, java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrie.getValue
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int trieNext(com.ibm.icu.util.BytesTrie arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.util.BytesTrie.next, com.ibm.icu.util.BytesTrie$Result.hasNext и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleDistance.testOnlyGetDistanceTable, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String partitionsForRegion(com.ibm.icu.impl.locale.LSR arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.regionToPartitionsIndex, com.ibm.icu.impl.locale.LSR.regionIndex, com.ibm.icu.impl.locale.LocaleDistance.partitionArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isParadigmLSR(com.ibm.icu.impl.locale.LSR arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.paradigmLSRs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getDefaultScriptDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.defaultScriptDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getDefaultRegionDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.defaultRegionDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDefaultDemotionPerDesiredLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.defaultDemotionPerDesiredLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map testOnlyGetDistanceTable() {
        // Байткод инструкций: 104
        // Строковые константы: "*-*-"
        // Вызовы методов: java.util.TreeMap.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.util.BytesTrie.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.trie, com.ibm.icu.impl.locale.LocaleDistance.$assertionsDisabled, com.ibm.icu.util.BytesTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void testOnlyPrintDistanceTable() {
        // Байткод инструкций: 50
        // Строковые константы: "", " skip script"
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleDistance.testOnlyGetDistanceTable, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
