package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/ScientificMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScientificMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    private final java.lang.String exponentSeparatorString;
    private final com.ibm.icu.impl.number.parse.DecimalMatcher exponentMatcher;
    private final com.ibm.icu.impl.number.parse.IgnorablesMatcher ignorablesMatcher;
    private final java.lang.String customMinusSign;
    private final java.lang.String customPlusSign;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.ScientificMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0, com.ibm.icu.impl.number.Grouper arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.parse.ScientificMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ScientificMatcher(com.ibm.icu.text.DecimalFormatSymbols arg0, com.ibm.icu.impl.number.Grouper arg1) {
        // Байткод инструкций: 45
        // Числовые константы: 32768
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DecimalFormatSymbols.getExponentSeparator, com.ibm.icu.impl.number.parse.DecimalMatcher.getInstance, com.ibm.icu.impl.number.parse.IgnorablesMatcher.getInstance, com.ibm.icu.text.DecimalFormatSymbols.getMinusSignString
        // Доступ к полям: com.ibm.icu.impl.number.parse.ScientificMatcher.exponentSeparatorString, com.ibm.icu.impl.number.parse.ScientificMatcher.exponentMatcher, com.ibm.icu.impl.number.parse.ScientificMatcher.ignorablesMatcher, com.ibm.icu.impl.number.parse.ScientificMatcher.customMinusSign, com.ibm.icu.impl.number.parse.ScientificMatcher.customPlusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.UnicodeSet minusSignSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.MINUS_SIGN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.UnicodeSet plusSignSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.PLUS_SIGN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 211
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber, com.ibm.icu.impl.StringSegment.getOffset, com.ibm.icu.impl.StringSegment.getCommonPrefixLength, java.lang.String.length, com.ibm.icu.impl.StringSegment.length и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.flags, com.ibm.icu.impl.number.parse.ScientificMatcher.exponentSeparatorString, com.ibm.icu.impl.number.parse.ScientificMatcher.ignorablesMatcher, com.ibm.icu.impl.number.parse.ScientificMatcher.customMinusSign, com.ibm.icu.impl.number.parse.ScientificMatcher.customPlusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.StringSegment.startsWith
        // Доступ к полям: com.ibm.icu.impl.number.parse.ScientificMatcher.exponentSeparatorString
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
        // Байткод инструкций: 12
        // Строковые константы: "<ScientificMatcher ", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.ScientificMatcher.exponentSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
