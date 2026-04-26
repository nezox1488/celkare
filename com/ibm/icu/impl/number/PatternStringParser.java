package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/PatternStringParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternStringParser {

    // ========== ПОЛЯ ==========
    public static final int IGNORE_ROUNDING_NEVER = 0;
    public static final int IGNORE_ROUNDING_IF_CURRENCY = 1;
    public static final int IGNORE_ROUNDING_ALWAYS = 2;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public PatternStringParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo parseToPatternInfo(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.<init>, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.<init>, com.ibm.icu.impl.number.PatternStringParser.consumePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.DecimalFormatProperties parseToProperties(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.impl.number.PatternStringParser.parseToExistingPropertiesImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.DecimalFormatProperties parseToProperties(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser.parseToProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void parseToExistingProperties(java.lang.String arg0, com.ibm.icu.impl.number.DecimalFormatProperties arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser.parseToExistingPropertiesImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parseToExistingProperties(java.lang.String arg0, com.ibm.icu.impl.number.DecimalFormatProperties arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser.parseToExistingProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumePattern(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "Found unquoted special charact..."
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.<init>, com.ibm.icu.impl.number.PatternStringParser.consumeSubpattern, com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.next, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.negative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumeSubpattern(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser.consumePadding, com.ibm.icu.impl.number.PatternStringParser.consumeAffix, com.ibm.icu.impl.number.PatternStringParser.consumeFormat, com.ibm.icu.impl.number.PatternStringParser.consumeExponent
        // Доступ к полям: com.ibm.icu.impl.number.Padder$PadPosition.BEFORE_PREFIX, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.prefixEndpoints, com.ibm.icu.impl.number.Padder$PadPosition.AFTER_PREFIX, com.ibm.icu.impl.number.Padder$PadPosition.BEFORE_SUFFIX, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.suffixEndpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumePadding(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1, com.ibm.icu.impl.number.Padder$PadPosition arg2) {
        // Байткод инструкций: 41
        // Строковые константы: "Cannot have multiple pad speci..."
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException, com.ibm.icu.impl.number.PatternStringParser$ParserState.next, com.ibm.icu.impl.number.PatternStringParser.consumeLiteral
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.paddingLocation, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.paddingEndpoints, com.ibm.icu.impl.number.PatternStringParser$ParserState.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long consumeAffix(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser.consumeLiteral
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParserState.offset, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasPercentSign, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasPerMilleSign, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasCurrencySign, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasMinusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void consumeLiteral(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Expected unquoted literal but ...", "Expected quoted literal but fo..."
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException, com.ibm.icu.impl.number.PatternStringParser$ParserState.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumeFormat(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser.consumeIntegerFormat, com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.next, com.ibm.icu.impl.number.PatternStringParser.consumeFractionFormat
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasDecimal, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.widthExceptAffixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumeIntegerFormat(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 220
        // Строковые константы: "# cannot follow 0 before decim...", "Cannot mix 0 and @", "Cannot nest # inside of a run ..." и еще 3
        // Числовые константы: 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.appendDigit, com.ibm.icu.impl.number.PatternStringParser$ParserState.next и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.widthExceptAffixes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.groupingSizes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.integerNumerals, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.integerAtSigns, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.integerTrailingHashSigns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumeFractionFormat(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "0 cannot follow # after decima..."
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.appendDigit, com.ibm.icu.impl.number.PatternStringParser$ParserState.next и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.widthExceptAffixes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.fractionHashSigns, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.fractionTotal, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.fractionNumerals, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.rounding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void consumeExponent(com.ibm.icu.impl.number.PatternStringParser$ParserState arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Cannot have grouping separator..."
        // Числовые константы: 4294901760, 4294901760
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, com.ibm.icu.impl.number.PatternStringParser$ParserState.toParseException, com.ibm.icu.impl.number.PatternStringParser$ParserState.next и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.groupingSizes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.widthExceptAffixes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.exponentHasPlusSign, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.exponentZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseToExistingPropertiesImpl(java.lang.String arg0, com.ibm.icu.impl.number.DecimalFormatProperties arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.number.DecimalFormatProperties.clear, com.ibm.icu.impl.number.PatternStringParser.parseToPatternInfo, com.ibm.icu.impl.number.PatternStringParser.patternInfoToProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void patternInfoToProperties(com.ibm.icu.impl.number.DecimalFormatProperties arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo arg1, int arg2) {
        // Байткод инструкций: 472
        // Строковые константы: "'"
        // Числовые константы: 65535, 65535, 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setGroupingSize, com.ibm.icu.impl.number.DecimalFormatProperties.setGroupingUsed, com.ibm.icu.impl.number.DecimalFormatProperties.setSecondaryGroupingSize, java.lang.Math.max и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasCurrencySign, com.ibm.icu.impl.number.PatternStringParser.$assertionsDisabled, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.groupingSizes, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.integerTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
