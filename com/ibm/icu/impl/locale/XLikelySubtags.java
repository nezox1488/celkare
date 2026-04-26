package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/XLikelySubtags.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class XLikelySubtags {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PSEUDO_ACCENTS_PREFIX = "'";
    private static final java.lang.String PSEUDO_BIDI_PREFIX = "+";
    private static final java.lang.String PSEUDO_CRACKED_PREFIX = ",";
    public static final int SKIP_SCRIPT = 1;
    private static final boolean DEBUG_OUTPUT = 0;
    public static final com.ibm.icu.impl.locale.XLikelySubtags INSTANCE;
    private final java.util.Map languageAliases;
    private final java.util.Map regionAliases;
    private final com.ibm.icu.util.BytesTrie trie;
    private final long trieUndState;
    private final long trieUndZzzzState;
    private final int defaultLsrIndex;
    private final long[] trieFirstLetterStates;
    private final com.ibm.icu.impl.locale.LSR[] lsrs;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private XLikelySubtags(com.ibm.icu.impl.locale.XLikelySubtags$Data arg0) {
        // Байткод инструкций: 126
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.util.BytesTrie.next, com.ibm.icu.util.BytesTrie$Result.hasNext, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.trieFirstLetterStates, com.ibm.icu.impl.locale.XLikelySubtags$Data.languageAliases, com.ibm.icu.impl.locale.XLikelySubtags.languageAliases, com.ibm.icu.impl.locale.XLikelySubtags$Data.regionAliases, com.ibm.icu.impl.locale.XLikelySubtags.regionAliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale canonicalize(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, java.util.Map.get, com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.languageAliases, com.ibm.icu.impl.locale.XLikelySubtags.regionAliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getCanonical(java.util.Map arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.LSR makeMaximizedLsrFrom(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "@x=", "x-", "" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, java.lang.String.startsWith, com.ibm.icu.util.ULocale.toLanguageTag, java.lang.AssertionError.<init>, com.ibm.icu.impl.locale.LSR.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.LSR makeMaximizedLsrFrom(java.util.Locale arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "x-", "", ""
        // Вызовы методов: java.util.Locale.toLanguageTag, java.lang.String.startsWith, com.ibm.icu.impl.locale.LSR.<init>, java.util.Locale.getLanguage, java.util.Locale.getScript
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.locale.LSR makeMaximizedLsr(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 221
        // Строковые константы: "'", "'", "+" и еще 16
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.languageAliases, com.ibm.icu.impl.locale.XLikelySubtags.regionAliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.locale.LSR maximize(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 292
        // Строковые константы: "und", "", "Zzzz" и еще 6
        // Вызовы методов: java.lang.String.equals, java.lang.String.isEmpty, com.ibm.icu.impl.locale.LSR.<init>, com.ibm.icu.util.BytesTrie.<init>, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.trie, com.ibm.icu.impl.locale.XLikelySubtags.trieFirstLetterStates, com.ibm.icu.impl.locale.XLikelySubtags.trieUndState, com.ibm.icu.impl.locale.XLikelySubtags.trieUndZzzzState, com.ibm.icu.impl.locale.XLikelySubtags.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final int trieNext(com.ibm.icu.util.BytesTrie arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.String.isEmpty, com.ibm.icu.util.BytesTrie.next, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.util.BytesTrie$Result.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags$1.$SwitchMap$com$ibm$icu$util$BytesTrie$Result, com.ibm.icu.impl.locale.XLikelySubtags.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.ibm.icu.impl.locale.LSR minimizeSubtags(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, com.ibm.icu.util.ULocale$Minimize arg3) {
        // Байткод инструкций: 138
        // Строковые константы: "", "", "" и еще 5
        // Вызовы методов: com.ibm.icu.impl.locale.XLikelySubtags.maximize, com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.impl.locale.XLikelySubtags.trieNext, java.lang.AssertionError.<init>, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.trie, com.ibm.icu.impl.locale.LSR.language, com.ibm.icu.impl.locale.XLikelySubtags.$assertionsDisabled, com.ibm.icu.impl.locale.XLikelySubtags.lsrs, com.ibm.icu.impl.locale.LSR.script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getTable() {
        // Байткод инструкций: 106
        // Строковые константы: "*-"
        // Вызовы методов: java.util.TreeMap.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.util.BytesTrie.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.XLikelySubtags.trie, com.ibm.icu.impl.locale.XLikelySubtags.$assertionsDisabled, com.ibm.icu.impl.locale.XLikelySubtags.lsrs, com.ibm.icu.util.BytesTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.locale.XLikelySubtags.getTable, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
