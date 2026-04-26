package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/AffixMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AffixMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.number.parse.AffixPatternMatcher prefix;
    private final com.ibm.icu.impl.number.parse.AffixPatternMatcher suffix;
    private final int flags;
    public static final java.util.Comparator COMPARATOR;

    // ========== МЕТОДЫ ==========

    private static boolean isInteresting(com.ibm.icu.impl.number.AffixPatternProvider arg0, com.ibm.icu.impl.number.parse.IgnorablesMatcher arg1, int arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.impl.number.AffixPatternProvider.getString, com.ibm.icu.impl.number.AffixPatternProvider.hasNegativeSubpattern, com.ibm.icu.impl.number.parse.IgnorablesMatcher.getSet, com.ibm.icu.impl.number.AffixUtils.containsOnlySymbolsAndIgnorables, com.ibm.icu.impl.number.AffixUtils.containsType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void createMatchers(com.ibm.icu.impl.number.AffixPatternProvider arg0, com.ibm.icu.impl.number.parse.NumberParserImpl arg1, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory arg2, com.ibm.icu.impl.number.parse.IgnorablesMatcher arg3, int arg4) {
        // Байткод инструкций: 159
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixMatcher.isInteresting, java.lang.StringBuilder.<init>, java.util.ArrayList.<init>, com.ibm.icu.impl.number.PatternStringUtils.patternInfoToStringBuilder, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberFormatter$SignDisplay.ALWAYS, com.ibm.icu.number.NumberFormatter$SignDisplay.AUTO, com.ibm.icu.impl.StandardPlural.OTHER, com.ibm.icu.impl.number.parse.AffixMatcher.COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final com.ibm.icu.impl.number.parse.AffixMatcher getInstance(com.ibm.icu.impl.number.parse.AffixPatternMatcher arg0, com.ibm.icu.impl.number.parse.AffixPatternMatcher arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private AffixMatcher(com.ibm.icu.impl.number.parse.AffixPatternMatcher arg0, com.ibm.icu.impl.number.parse.AffixPatternMatcher arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix, com.ibm.icu.impl.number.parse.AffixMatcher.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber, com.ibm.icu.impl.StringSegment.getOffset, com.ibm.icu.impl.number.parse.AffixPatternMatcher.match, com.ibm.icu.impl.number.parse.AffixPatternMatcher.getPattern, com.ibm.icu.impl.number.parse.AffixMatcher.matched и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.ParsedNumber.suffix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixPatternMatcher.smokeTest
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "", ""
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixMatcher.matched, com.ibm.icu.impl.number.parse.AffixPatternMatcher.postProcess
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.ParsedNumber.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix, com.ibm.icu.impl.number.parse.ParsedNumber.suffix, com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean matched(com.ibm.icu.impl.number.parse.AffixPatternMatcher arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixPatternMatcher.getPattern, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int length(com.ibm.icu.impl.number.parse.AffixPatternMatcher arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixPatternMatcher.getPattern, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix, com.ibm.icu.impl.number.parse.AffixMatcher.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Objects.hashCode
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix, com.ibm.icu.impl.number.parse.AffixMatcher.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 37
        // Строковые константы: "<AffixMatcher", ":negative ", " " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.flags, com.ibm.icu.impl.number.parse.AffixMatcher.prefix, com.ibm.icu.impl.number.parse.AffixMatcher.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.number.parse.AffixPatternMatcher access$000(com.ibm.icu.impl.number.parse.AffixMatcher arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.ibm.icu.impl.number.parse.AffixPatternMatcher arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.parse.AffixMatcher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.impl.number.parse.AffixPatternMatcher access$200(com.ibm.icu.impl.number.parse.AffixMatcher arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixMatcher.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
