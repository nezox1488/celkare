package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/LocaleMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LocaleMatcher {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.locale.LSR UND_LSR;
    private static final com.ibm.icu.util.ULocale UND_ULOCALE;
    private static final java.util.Locale UND_LOCALE;
    private static final java.util.Locale EMPTY_LOCALE;
    private static final boolean TRACE_MATCHER = 0;
    private final int thresholdDistance;
    private final int demotionPerDesiredLocale;
    private final com.ibm.icu.util.LocaleMatcher$FavorSubtag favorSubtag;
    private final com.ibm.icu.util.ULocale[] supportedULocales;
    private final java.util.Locale[] supportedLocales;
    private final java.util.Map supportedLsrToIndex;
    private final com.ibm.icu.impl.locale.LSR[] supportedLSRs;
    private final int[] supportedIndexes;
    private final com.ibm.icu.util.ULocale defaultULocale;
    private final java.util.Locale defaultLocale;
    private final int defaultLocaleIndex;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.util.LocaleMatcher$Builder builder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public LocaleMatcher(com.ibm.icu.util.LocalePriorityList arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.builder, com.ibm.icu.util.LocalePriorityList.getULocales, com.ibm.icu.util.LocaleMatcher$Builder.setSupportedULocales, com.ibm.icu.util.LocaleMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocaleMatcher(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.builder, com.ibm.icu.util.LocaleMatcher$Builder.setSupportedLocales, com.ibm.icu.util.LocaleMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LocaleMatcher(com.ibm.icu.util.LocaleMatcher$Builder arg0) {
        // Байткод инструкций: 294
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.LocaleMatcher$Builder.access$200, com.ibm.icu.impl.locale.LocaleDistance.getDefaultScriptDistance, com.ibm.icu.util.LocaleMatcher$Builder.access$300, java.util.List.size и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.INSTANCE, com.ibm.icu.util.LocaleMatcher.thresholdDistance, com.ibm.icu.util.LocaleMatcher.supportedULocales, com.ibm.icu.util.LocaleMatcher.supportedLocales, com.ibm.icu.util.LocaleMatcher.supportedLsrToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void putIfAbsent(java.util.Map arg0, com.ibm.icu.impl.locale.LSR arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, java.lang.Integer.valueOf, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final com.ibm.icu.impl.locale.LSR getMaximalLsrOrUnd(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.equals, com.ibm.icu.impl.locale.XLikelySubtags.makeMaximizedLsrFrom
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.UND_ULOCALE, com.ibm.icu.util.LocaleMatcher.UND_LSR, com.ibm.icu.impl.locale.XLikelySubtags.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.impl.locale.LSR getMaximalLsrOrUnd(java.util.Locale arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Locale.equals, com.ibm.icu.impl.locale.XLikelySubtags.makeMaximizedLsrFrom
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.UND_LOCALE, com.ibm.icu.util.LocaleMatcher.EMPTY_LOCALE, com.ibm.icu.util.LocaleMatcher.UND_LSR, com.ibm.icu.impl.locale.XLikelySubtags.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getBestMatch(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.supportedULocales, com.ibm.icu.util.LocaleMatcher.defaultULocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getBestMatch(java.lang.Iterable arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.<init>, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.next, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.defaultULocale, com.ibm.icu.util.LocaleMatcher.supportedULocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getBestMatch(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.LocalePriorityList.add, com.ibm.icu.util.LocalePriorityList$Builder.build, com.ibm.icu.util.LocaleMatcher.getBestMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getBestLocale(java.util.Locale arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.supportedLocales, com.ibm.icu.util.LocaleMatcher.defaultLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getBestLocale(java.lang.Iterable arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.<init>, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.next, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.defaultLocale, com.ibm.icu.util.LocaleMatcher.supportedLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.LocaleMatcher$Result defaultResult() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher$Result.<init>
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.defaultULocale, com.ibm.icu.util.LocaleMatcher.defaultLocale, com.ibm.icu.util.LocaleMatcher.defaultLocaleIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.LocaleMatcher$Result makeResult(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator arg1, int arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.defaultResult, com.ibm.icu.util.LocaleMatcher$Result.<init>, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.access$1100
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.supportedULocales, com.ibm.icu.util.LocaleMatcher.supportedLocales, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.bestDesiredIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.LocaleMatcher$Result makeResult(java.util.Locale arg0, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator arg1, int arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.defaultResult, com.ibm.icu.util.LocaleMatcher$Result.<init>, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.access$1200
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.supportedULocales, com.ibm.icu.util.LocaleMatcher.supportedLocales, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.bestDesiredIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.LocaleMatcher$Result getBestMatchResult(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex, com.ibm.icu.util.LocaleMatcher.makeResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.LocaleMatcher$Result getBestMatchResult(java.lang.Iterable arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.ibm.icu.util.LocaleMatcher.defaultResult, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.<init>, com.ibm.icu.util.LocaleMatcher$ULocaleLsrIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.LocaleMatcher$Result getBestLocaleResult(java.util.Locale arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd, com.ibm.icu.util.LocaleMatcher.getBestSuppIndex, com.ibm.icu.util.LocaleMatcher.makeResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.LocaleMatcher$Result getBestLocaleResult(java.lang.Iterable arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.ibm.icu.util.LocaleMatcher.defaultResult, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.<init>, com.ibm.icu.util.LocaleMatcher$LocaleLsrIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getBestSuppIndex(com.ibm.icu.impl.locale.LSR arg0, com.ibm.icu.util.LocaleMatcher$LsrIterator arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: java.util.Map.get, java.lang.Integer.intValue, com.ibm.icu.util.LocaleMatcher$LsrIterator.rememberCurrent, com.ibm.icu.impl.locale.LocaleDistance.getBestIndexAndDistance, com.ibm.icu.util.LocaleMatcher$LsrIterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.thresholdDistance, com.ibm.icu.util.LocaleMatcher.supportedLsrToIndex, com.ibm.icu.impl.locale.LocaleDistance.INSTANCE, com.ibm.icu.util.LocaleMatcher.supportedLSRs, com.ibm.icu.util.LocaleMatcher.favorSubtag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double match(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1, com.ibm.icu.util.ULocale arg2, com.ibm.icu.util.ULocale arg3) {
        // Байткод инструкций: 25
        // Числовые константы: 100.0
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd, com.ibm.icu.impl.locale.LocaleDistance.getBestIndexAndDistance
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance.INSTANCE, com.ibm.icu.util.LocaleMatcher.thresholdDistance, com.ibm.icu.util.LocaleMatcher.favorSubtag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.ibm.icu.util.ULocale canonicalize(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.locale.XLikelySubtags.canonicalize
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 101
        // Строковые константы: "{LocaleMatcher", " supported={", ", " и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.ULocale.toString, java.util.Objects.toString, com.ibm.icu.util.LocaleMatcher$FavorSubtag.toString и другие...
        // Доступ к полям: com.ibm.icu.util.LocaleMatcher.supportedULocales, com.ibm.icu.util.LocaleMatcher.defaultULocale, com.ibm.icu.util.LocaleMatcher.favorSubtag, com.ibm.icu.util.LocaleMatcher.thresholdDistance, com.ibm.icu.util.LocaleMatcher.demotionPerDesiredLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    LocaleMatcher(com.ibm.icu.util.LocaleMatcher$Builder arg0, com.ibm.icu.util.LocaleMatcher$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.impl.locale.LSR access$800(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.locale.LSR access$900(java.util.Locale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.LocaleMatcher.getMaximalLsrOrUnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
