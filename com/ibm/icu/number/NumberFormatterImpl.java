package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberFormatterImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NumberFormatterImpl {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.util.Currency DEFAULT_CURRENCY;
    final com.ibm.icu.impl.number.MicroProps micros;
    final com.ibm.icu.impl.number.MicroPropsGenerator microPropsGenerator;

    // ========== МЕТОДЫ ==========

    public NumberFormatterImpl(com.ibm.icu.impl.number.MacroProps arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.MicroProps.<init>, com.ibm.icu.number.NumberFormatterImpl.macrosToMicroGenerator
        // Доступ к полям: com.ibm.icu.number.NumberFormatterImpl.micros, com.ibm.icu.number.NumberFormatterImpl.microPropsGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int formatStatic(com.ibm.icu.impl.number.MacroProps arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.preProcessUnsafe, com.ibm.icu.number.NumberFormatterImpl.writeNumber, com.ibm.icu.number.NumberFormatterImpl.writeAffixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getPrefixSuffixStatic(com.ibm.icu.impl.number.MacroProps arg0, byte arg1, com.ibm.icu.impl.StandardPlural arg2, com.ibm.icu.impl.FormattedStringBuilder arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.number.MicroProps.<init>, com.ibm.icu.number.NumberFormatterImpl.macrosToMicroGenerator, com.ibm.icu.number.NumberFormatterImpl.getPrefixSuffixImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int format(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.FormattedStringBuilder arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.preProcess, com.ibm.icu.number.NumberFormatterImpl.writeNumber, com.ibm.icu.number.NumberFormatterImpl.writeAffixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.number.MicroProps preProcess(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, com.ibm.icu.number.Precision.apply, com.ibm.icu.impl.number.DecimalQuantity.setMinInteger, com.ibm.icu.impl.number.DecimalQuantity.applyMaxInteger
        // Доступ к полям: com.ibm.icu.number.NumberFormatterImpl.microPropsGenerator, com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.impl.number.MicroProps.integerWidth, com.ibm.icu.number.IntegerWidth.maxInt, com.ibm.icu.number.IntegerWidth.minInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.number.MicroProps preProcessUnsafe(com.ibm.icu.impl.number.MacroProps arg0, com.ibm.icu.impl.number.DecimalQuantity arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.impl.number.MicroProps.<init>, com.ibm.icu.number.NumberFormatterImpl.macrosToMicroGenerator, com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, com.ibm.icu.number.Precision.apply, com.ibm.icu.impl.number.DecimalQuantity.setMinInteger
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.impl.number.MicroProps.integerWidth, com.ibm.icu.number.IntegerWidth.maxInt, com.ibm.icu.number.IntegerWidth.minInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPrefixSuffix(byte arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.FormattedStringBuilder arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.getPrefixSuffixImpl
        // Доступ к полям: com.ibm.icu.number.NumberFormatterImpl.microPropsGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getPrefixSuffixImpl(com.ibm.icu.impl.number.MicroPropsGenerator arg0, byte arg1, com.ibm.icu.impl.FormattedStringBuilder arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.negate, com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, com.ibm.icu.impl.number.Modifier.apply, com.ibm.icu.impl.number.Modifier.getPrefixLength
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.modMiddle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.number.MicroProps getRawMicroProps() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.number.NumberFormatterImpl.micros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean unitIsCurrency(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "currency"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.getType, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean unitIsNoUnit(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "none"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.getType, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean unitIsPercent(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "percent"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.getSubtype, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean unitIsPermille(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "permille"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.getSubtype, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.ibm.icu.impl.number.MicroPropsGenerator macrosToMicroGenerator(com.ibm.icu.impl.number.MacroProps arg0, com.ibm.icu.impl.number.MicroProps arg1, boolean arg2) {
        // Байткод инструкций: 530
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.unitIsCurrency, com.ibm.icu.number.NumberFormatterImpl.unitIsNoUnit, com.ibm.icu.number.NumberFormatterImpl.unitIsPercent, com.ibm.icu.number.NumberFormatterImpl.unitIsPermille, com.ibm.icu.text.NumberingSystem.getInstance и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.unit, com.ibm.icu.impl.number.MacroProps.sign, com.ibm.icu.number.NumberFormatter$SignDisplay.ACCOUNTING, com.ibm.icu.number.NumberFormatter$SignDisplay.ACCOUNTING_ALWAYS, com.ibm.icu.number.NumberFormatter$SignDisplay.ACCOUNTING_EXCEPT_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int writeAffixes(com.ibm.icu.impl.number.MicroProps arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.impl.number.Modifier.apply, com.ibm.icu.impl.number.Padder.isValid, com.ibm.icu.impl.number.Padder.padAndApply и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.modInner, com.ibm.icu.impl.number.MicroProps.padding, com.ibm.icu.impl.number.MicroProps.modMiddle, com.ibm.icu.impl.number.MicroProps.modOuter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int writeNumber(com.ibm.icu.impl.number.MicroProps arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3) {
        // Байткод инструкций: 89
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.isInfinite, com.ibm.icu.text.DecimalFormatSymbols.getInfinity, com.ibm.icu.impl.FormattedStringBuilder.insert, com.ibm.icu.impl.number.DecimalQuantity.isNaN, com.ibm.icu.text.DecimalFormatSymbols.getNaN и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.symbols, com.ibm.icu.text.NumberFormat$Field.INTEGER, com.ibm.icu.impl.number.MicroProps.decimal, com.ibm.icu.number.NumberFormatter$DecimalSeparatorDisplay.ALWAYS, com.ibm.icu.impl.number.MicroProps.useCurrency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int writeIntegerDigits(com.ibm.icu.impl.number.MicroProps arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.getUpperDisplayMagnitude, com.ibm.icu.impl.number.Grouper.groupAtPosition, com.ibm.icu.text.DecimalFormatSymbols.getMonetaryGroupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getGroupingSeparatorString, com.ibm.icu.impl.FormattedStringBuilder.insert и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.grouping, com.ibm.icu.impl.number.MicroProps.useCurrency, com.ibm.icu.impl.number.MicroProps.symbols, com.ibm.icu.text.NumberFormat$Field.GROUPING_SEPARATOR, com.ibm.icu.text.NumberFormat$Field.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int writeFractionDigits(com.ibm.icu.impl.number.MicroProps arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.getLowerDisplayMagnitude, com.ibm.icu.impl.number.DecimalQuantity.getDigit, com.ibm.icu.text.DecimalFormatSymbols.getCodePointZero, com.ibm.icu.impl.FormattedStringBuilder.insertCodePoint, com.ibm.icu.text.DecimalFormatSymbols.getDigitStringsLocal и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.symbols, com.ibm.icu.text.NumberFormat$Field.FRACTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
