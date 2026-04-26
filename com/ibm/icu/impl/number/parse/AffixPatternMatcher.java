package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/AffixPatternMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AffixPatternMatcher extends com.ibm.icu.impl.number.parse.SeriesMatcher implements com.ibm.icu.impl.number.AffixUtils$TokenConsumer {

    // ========== ПОЛЯ ==========
    private final java.lang.String affixPattern;
    private com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory factory;
    private com.ibm.icu.impl.number.parse.IgnorablesMatcher ignorables;
    private int lastTypeOrCp;

    // ========== МЕТОДЫ ==========

    private AffixPatternMatcher(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.parse.SeriesMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.affixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.number.parse.AffixPatternMatcher fromAffixPattern(java.lang.String arg0, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory arg1, int arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.String.isEmpty, com.ibm.icu.impl.number.parse.AffixPatternMatcher.<init>, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.ignorables, com.ibm.icu.impl.number.AffixUtils.iterateWithConsumer, com.ibm.icu.impl.number.parse.AffixPatternMatcher.freeze
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.factory, com.ibm.icu.impl.number.parse.AffixPatternMatcher.ignorables, com.ibm.icu.impl.number.parse.AffixPatternMatcher.lastTypeOrCp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void consumeToken(int arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixPatternMatcher.length, com.ibm.icu.impl.number.parse.IgnorablesMatcher.getSet, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.impl.number.parse.AffixPatternMatcher.addMatcher, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.minusSign и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.ignorables, com.ibm.icu.impl.number.parse.AffixPatternMatcher.lastTypeOrCp, com.ibm.icu.impl.number.parse.AffixPatternMatcher.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.affixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.affixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.affixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixPatternMatcher.affixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
