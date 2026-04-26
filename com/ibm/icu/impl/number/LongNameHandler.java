package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/LongNameHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LongNameHandler implements com.ibm.icu.impl.number.MicroPropsGenerator, com.ibm.icu.impl.number.ModifierStore {

    // ========== ПОЛЯ ==========
    private static final int DNAM_INDEX;
    private static final int PER_INDEX;
    private static final int ARRAY_LENGTH;
    private final java.util.Map modifiers;
    private final com.ibm.icu.text.PluralRules rules;
    private final com.ibm.icu.impl.number.MicroPropsGenerator parent;

    // ========== МЕТОДЫ ==========

    private static int getIndex(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "dnam", "per"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.StandardPlural.fromString, com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.DNAM_INDEX, com.ibm.icu.impl.number.LongNameHandler.PER_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String getWithPlural(java.lang.String[] arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Could not find data in 'other'..."
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.util.ICUException.<init>
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void getMeasureData(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.MeasureUnit arg1, com.ibm.icu.number.NumberFormatter$UnitWidth arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 100
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "units", "Narrow" и еще 6
        // Вызовы методов: com.ibm.icu.impl.number.LongNameHandler$PluralTableSink.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.MeasureUnit.getType и другие...
        // Доступ к полям: com.ibm.icu.number.NumberFormatter$UnitWidth.NARROW, com.ibm.icu.number.NumberFormatter$UnitWidth.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getCurrencyLongNameData(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.Currency arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 48
        // Строковые константы: "{1}"
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider.getInstance, com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo.getUnitPatterns, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.ibm.icu.impl.CurrencyData.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getPerUnitFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.number.NumberFormatter$UnitWidth arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "units", "Narrow" и еще 4
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback и другие...
        // Доступ к полям: com.ibm.icu.number.NumberFormatter$UnitWidth.NARROW, com.ibm.icu.number.NumberFormatter$UnitWidth.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LongNameHandler(java.util.Map arg0, com.ibm.icu.text.PluralRules arg1, com.ibm.icu.impl.number.MicroPropsGenerator arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.modifiers, com.ibm.icu.impl.number.LongNameHandler.rules, com.ibm.icu.impl.number.LongNameHandler.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getUnitDisplayName(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.MeasureUnit arg1, com.ibm.icu.number.NumberFormatter$UnitWidth arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.LongNameHandler.getMeasureData
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.ARRAY_LENGTH, com.ibm.icu.impl.number.LongNameHandler.DNAM_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.LongNameHandler forCurrencyLongNames(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.Currency arg1, com.ibm.icu.text.PluralRules arg2, com.ibm.icu.impl.number.MicroPropsGenerator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.number.LongNameHandler.getCurrencyLongNameData, java.util.EnumMap.<init>, com.ibm.icu.impl.number.LongNameHandler.<init>, com.ibm.icu.impl.number.LongNameHandler.simpleFormatsToModifiers
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.ARRAY_LENGTH, com.ibm.icu.text.NumberFormat$Field.CURRENCY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.LongNameHandler forMeasureUnit(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.MeasureUnit arg1, com.ibm.icu.util.MeasureUnit arg2, com.ibm.icu.number.NumberFormatter$UnitWidth arg3, com.ibm.icu.text.PluralRules arg4, com.ibm.icu.impl.number.MicroPropsGenerator arg5) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.resolveUnitPerUnit, com.ibm.icu.impl.number.LongNameHandler.forCompoundUnit, com.ibm.icu.impl.number.LongNameHandler.getMeasureData, java.util.EnumMap.<init>, com.ibm.icu.impl.number.LongNameHandler.<init>
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.ARRAY_LENGTH, com.ibm.icu.text.NumberFormat$Field.MEASURE_UNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.number.LongNameHandler forCompoundUnit(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.MeasureUnit arg1, com.ibm.icu.util.MeasureUnit arg2, com.ibm.icu.number.NumberFormatter$UnitWidth arg3, com.ibm.icu.text.PluralRules arg4, com.ibm.icu.impl.number.MicroPropsGenerator arg5) {
        // Байткод инструкций: 87
        // Строковые константы: "{0}"
        // Вызовы методов: com.ibm.icu.impl.number.LongNameHandler.getMeasureData, com.ibm.icu.impl.number.LongNameHandler.getPerUnitFormat, java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, com.ibm.icu.impl.number.LongNameHandler.getWithPlural и другие...
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.ARRAY_LENGTH, com.ibm.icu.impl.number.LongNameHandler.PER_INDEX, com.ibm.icu.impl.StandardPlural.ONE, com.ibm.icu.text.NumberFormat$Field.MEASURE_UNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void simpleFormatsToModifiers(java.lang.String[] arg0, com.ibm.icu.text.NumberFormat$Field arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.number.LongNameHandler.getWithPlural и другие...
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.VALUES, com.ibm.icu.impl.number.Modifier$Parameters.obj, com.ibm.icu.impl.number.Modifier$Parameters.signum, com.ibm.icu.impl.number.Modifier$Parameters.plural, com.ibm.icu.impl.number.LongNameHandler.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void multiSimpleFormatsToModifiers(java.lang.String[] arg0, java.lang.String arg1, com.ibm.icu.text.NumberFormat$Field arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.VALUES, com.ibm.icu.impl.number.Modifier$Parameters.obj, com.ibm.icu.impl.number.Modifier$Parameters.signum, com.ibm.icu.impl.number.Modifier$Parameters.plural, com.ibm.icu.impl.number.LongNameHandler.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.MicroProps processQuantity(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, com.ibm.icu.impl.number.RoundingUtils.getPluralSafe, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.parent, com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.impl.number.LongNameHandler.rules, com.ibm.icu.impl.number.LongNameHandler.modifiers, com.ibm.icu.impl.number.MicroProps.modOuter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.Modifier getModifier(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.number.LongNameHandler.modifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.LongNameHandler.getIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
