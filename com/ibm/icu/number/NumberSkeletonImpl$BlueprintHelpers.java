package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberSkeletonImpl$BlueprintHelpers.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class NumberSkeletonImpl$BlueprintHelpers {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    NumberSkeletonImpl$BlueprintHelpers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean parseExponentWidthOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.number.ScientificNotation.withMinExponentDigits
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.notation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void generateExponentWidthOption(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.append, com.ibm.icu.number.NumberSkeletonImpl.access$3200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean parseExponentSignOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.util.CharsTrie.next, com.ibm.icu.util.CharsTrie.getValue, com.ibm.icu.number.NumberSkeletonImpl$StemToObject.access$800
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl.SERIALIZED_STEM_TRIE, com.ibm.icu.util.BytesTrie$Result.INTERMEDIATE_VALUE, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE, com.ibm.icu.number.NumberSkeletonImpl.STEM_ENUM_VALUES, com.ibm.icu.impl.number.MacroProps.notation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void parseCurrencyOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "Invalid currency"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.subSequence, java.lang.CharSequence.toString, com.ibm.icu.util.Currency.getInstance, com.ibm.icu.number.SkeletonSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateCurrencyOption(com.ibm.icu.util.Currency arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Currency.getCurrencyCode, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseMeasureUnitOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 73
        // Строковые константы: "Invalid measure unit option", "Unknown measure unit"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.charAt, com.ibm.icu.number.SkeletonSyntaxException.<init>, com.ibm.icu.impl.StringSegment.subSequence, java.lang.CharSequence.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateMeasureUnitOption(com.ibm.icu.util.MeasureUnit arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "-"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.getType, java.lang.StringBuilder.append, com.ibm.icu.util.MeasureUnit.getSubtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseMeasurePerUnitOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseMeasureUnitOption
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.unit, com.ibm.icu.impl.number.MacroProps.perUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseFractionStem(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Invalid fraction stem"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, java.lang.AssertionError.<init>, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.number.SkeletonSyntaxException.<init>, com.ibm.icu.number.Precision.minFraction и другие...
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.$assertionsDisabled, com.ibm.icu.impl.number.MacroProps.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateFractionStem(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "precision-integer"
        // Вызовы методов: java.lang.StringBuilder.append, com.ibm.icu.number.NumberSkeletonImpl.access$3200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseDigitsStem(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Invalid significant digits ste..."
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, java.lang.AssertionError.<init>, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.number.SkeletonSyntaxException.<init>, com.ibm.icu.number.Precision.minSignificantDigits и другие...
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.$assertionsDisabled, com.ibm.icu.impl.number.MacroProps.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateDigitsStem(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl.access$3200, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean parseFracSigOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 106
        // Строковые константы: "Invalid digits option for frac...", "Invalid digits option for frac...", "Invalid digits option for frac..."
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.number.SkeletonSyntaxException.<init>, com.ibm.icu.number.FractionPrecision.withMinDigits, com.ibm.icu.number.FractionPrecision.withMaxDigits и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void parseIncrementOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "Invalid rounding increment"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.subSequence, java.lang.CharSequence.toString, java.math.BigDecimal.<init>, com.ibm.icu.number.SkeletonSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.precision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateIncrementOption(java.math.BigDecimal arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.math.BigDecimal.toPlainString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseIntegerWidthOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 87
        // Строковые константы: "Invalid integer width stem"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, com.ibm.icu.impl.StringSegment.length, com.ibm.icu.number.SkeletonSyntaxException.<init>, com.ibm.icu.number.IntegerWidth.zeroFillTo, com.ibm.icu.number.IntegerWidth.truncateAt и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.integerWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateIntegerWidthOption(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.append, com.ibm.icu.number.NumberSkeletonImpl.access$3200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseNumberingSystemOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Unknown numbering system"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.subSequence, java.lang.CharSequence.toString, com.ibm.icu.text.NumberingSystem.getInstanceByName, com.ibm.icu.number.SkeletonSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateNumberingSystemOption(com.ibm.icu.text.NumberingSystem arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.NumberingSystem.getName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void parseScaleOption(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "Invalid scale"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.StringSegment.subSequence, java.lang.CharSequence.toString, java.math.BigDecimal.<init>, com.ibm.icu.number.SkeletonSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void generateScaleOption(com.ibm.icu.number.Scale arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.math.BigDecimal.scaleByPowerOfTen, java.math.BigDecimal.toPlainString, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.number.Scale.arbitrary, java.math.BigDecimal.ONE, com.ibm.icu.number.Scale.magnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseFractionStem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseDigitsStem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1000(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseCurrencyOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1100(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseMeasureUnitOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1200(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseMeasurePerUnitOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1300(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseIncrementOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1400(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseIntegerWidthOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1500(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseNumberingSystemOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1600(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseScaleOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$1700(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseExponentWidthOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1800(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseExponentSignOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1900(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.MacroProps arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.parseFracSigOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$3300(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateExponentWidthOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3500(com.ibm.icu.util.Currency arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateCurrencyOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3600(com.ibm.icu.util.MeasureUnit arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateMeasureUnitOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3700(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateFractionStem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3800(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateDigitsStem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3900(java.math.BigDecimal arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateIncrementOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$4200(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateIntegerWidthOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$4300(com.ibm.icu.text.NumberingSystem arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateNumberingSystemOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$4600(com.ibm.icu.number.Scale arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.generateScaleOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
