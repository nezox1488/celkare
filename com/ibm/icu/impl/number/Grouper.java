package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/Grouper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Grouper {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.Grouper GROUPER_NEVER;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_MIN2;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_AUTO;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_ON_ALIGNED;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_WESTERN;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_INDIC;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_WESTERN_MIN2;
    private static final com.ibm.icu.impl.number.Grouper GROUPER_INDIC_MIN2;
    private final short grouping1;
    private final short grouping2;
    private final short minGrouping;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.Grouper forStrategy(com.ibm.icu.number.NumberFormatter$GroupingStrategy arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.number.NumberFormatter$GroupingStrategy.ordinal, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.Grouper$1.$SwitchMap$com$ibm$icu$number$NumberFormatter$GroupingStrategy, com.ibm.icu.impl.number.Grouper.GROUPER_NEVER, com.ibm.icu.impl.number.Grouper.GROUPER_MIN2, com.ibm.icu.impl.number.Grouper.GROUPER_AUTO, com.ibm.icu.impl.number.Grouper.GROUPER_ON_ALIGNED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.Grouper forProperties(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getGroupingUsed, com.ibm.icu.impl.number.DecimalFormatProperties.getGroupingSize, com.ibm.icu.impl.number.DecimalFormatProperties.getSecondaryGroupingSize, com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumGroupingDigits, com.ibm.icu.impl.number.Grouper.getInstance
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.GROUPER_NEVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.Grouper getInstance(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.impl.number.Grouper.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.GROUPER_NEVER, com.ibm.icu.impl.number.Grouper.GROUPER_WESTERN, com.ibm.icu.impl.number.Grouper.GROUPER_INDIC, com.ibm.icu.impl.number.Grouper.GROUPER_WESTERN_MIN2, com.ibm.icu.impl.number.Grouper.GROUPER_INDIC_MIN2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static short getMinGroupingForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "NumberElements/minimumGrouping..."
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback, java.lang.Short.valueOf, java.lang.Short.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private Grouper(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.grouping1, com.ibm.icu.impl.number.Grouper.grouping2, com.ibm.icu.impl.number.Grouper.minGrouping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.Grouper withLocaleData(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo arg1) {
        // Байткод инструкций: 89
        // Числовые константы: 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.impl.number.Grouper.getMinGroupingForLocale, java.lang.Math.max, com.ibm.icu.impl.number.Grouper.getInstance и другие...
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.grouping1, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.groupingSizes, com.ibm.icu.impl.number.Grouper.minGrouping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean groupAtPosition(int arg0, com.ibm.icu.impl.number.DecimalQuantity arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity.getUpperDisplayMagnitude и другие...
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.$assertionsDisabled, com.ibm.icu.impl.number.Grouper.grouping1, com.ibm.icu.impl.number.Grouper.grouping2, com.ibm.icu.impl.number.Grouper.minGrouping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getPrimary() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.grouping1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getSecondary() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.Grouper.grouping2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
