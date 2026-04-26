package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/DecimalMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DecimalMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    private final boolean requireGroupingMatch;
    private final boolean groupingDisabled;
    private final boolean integerOnly;
    private final int grouping1;
    private final int grouping2;
    private final java.lang.String groupingSeparator;
    private final java.lang.String decimalSeparator;
    private final com.ibm.icu.text.UnicodeSet groupingUniSet;
    private final com.ibm.icu.text.UnicodeSet decimalUniSet;
    private final com.ibm.icu.text.UnicodeSet separatorSet;
    private final com.ibm.icu.text.UnicodeSet leadSet;
    private final java.lang.String[] digitStrings;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.DecimalMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0, com.ibm.icu.impl.number.Grouper arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.DecimalMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DecimalMatcher(com.ibm.icu.text.DecimalFormatSymbols arg0, com.ibm.icu.impl.number.Grouper arg1, int arg2) {
        // Байткод инструкций: 200
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DecimalFormatSymbols.getMonetaryGroupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getMonetaryDecimalSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getGroupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getDecimalSeparatorString и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.DecimalMatcher.groupingSeparator, com.ibm.icu.impl.number.parse.DecimalMatcher.decimalSeparator, com.ibm.icu.impl.StaticUnicodeSets$Key.STRICT_ALL_SEPARATORS, com.ibm.icu.impl.StaticUnicodeSets$Key.ALL_SEPARATORS, com.ibm.icu.impl.number.parse.DecimalMatcher.groupingUniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.parse.DecimalMatcher.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1, int arg2) {
        // Байткод инструкций: 626
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber, java.lang.AssertionError.<init>, com.ibm.icu.impl.StringSegment.getOffset, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.getCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.DecimalMatcher.$assertionsDisabled, com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.DecimalMatcher.digitStrings, com.ibm.icu.impl.number.parse.DecimalMatcher.decimalSeparator, com.ibm.icu.impl.number.parse.DecimalMatcher.groupingDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validateGroup(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.DecimalMatcher.requireGroupingMatch, com.ibm.icu.impl.number.parse.DecimalMatcher.grouping2, com.ibm.icu.impl.number.parse.DecimalMatcher.grouping1, com.ibm.icu.impl.number.parse.DecimalMatcher.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.impl.StringSegment.startsWith, com.ibm.icu.impl.StringSegment.getCodePoint, com.ibm.icu.lang.UCharacter.isDigit и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.DecimalMatcher.digitStrings, com.ibm.icu.impl.number.parse.DecimalMatcher.leadSet, com.ibm.icu.impl.number.parse.DecimalMatcher.separatorSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "<DecimalMatcher>"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
