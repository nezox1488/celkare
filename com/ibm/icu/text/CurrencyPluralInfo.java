package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CurrencyPluralInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CurrencyPluralInfo implements java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final char[] tripleCurrencySign;
    private static final java.lang.String tripleCurrencyStr;
    private static final char[] defaultCurrencyPluralPatternChar;
    private static final java.lang.String defaultCurrencyPluralPattern;
    private java.util.Map pluralCountToCurrencyUnitPattern;
    private com.ibm.icu.text.PluralRules pluralRules;
    private com.ibm.icu.util.ULocale ulocale;

    // ========== МЕТОДЫ ==========

    public CurrencyPluralInfo() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.CurrencyPluralInfo.initialize
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.text.CurrencyPluralInfo.pluralRules, com.ibm.icu.text.CurrencyPluralInfo.ulocale, com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CurrencyPluralInfo(java.util.Locale arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.CurrencyPluralInfo.initialize
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.text.CurrencyPluralInfo.pluralRules, com.ibm.icu.text.CurrencyPluralInfo.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CurrencyPluralInfo(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.CurrencyPluralInfo.initialize
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.text.CurrencyPluralInfo.pluralRules, com.ibm.icu.text.CurrencyPluralInfo.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.CurrencyPluralInfo getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CurrencyPluralInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CurrencyPluralInfo getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CurrencyPluralInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CurrencyPluralInfo getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CurrencyPluralInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules getPluralRules() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCurrencyPluralPattern(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "other", "other"
        // Вызовы методов: java.util.Map.get, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.text.CurrencyPluralInfo.defaultCurrencyPluralPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPluralRules(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules.createRules
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurrencyPluralPattern(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CurrencyPluralInfo.initialize
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ULocale.clone, java.util.HashMap.<init>, java.util.Map.keySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.ulocale, com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.PluralRules.equals, java.util.Map.equals
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralRules, com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.hashCode, com.ibm.icu.text.PluralRules.hashCode, com.ibm.icu.util.ULocale.hashCode
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.text.CurrencyPluralInfo.pluralRules, com.ibm.icu.text.CurrencyPluralInfo.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.String select(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules.select
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String select(com.ibm.icu.text.PluralRules$FixedDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules.select
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator pluralPatternIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initialize(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.PluralRules.forLocale, com.ibm.icu.text.CurrencyPluralInfo.setupCurrencyPluralPattern
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.ulocale, com.ibm.icu.text.CurrencyPluralInfo.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setupCurrencyPluralPattern(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 107
        // Строковые константы: ";", "{0}", "{1}" и еще 3
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.text.NumberFormat.getPattern, java.lang.String.indexOf, java.lang.String.substring, com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider.getInstance и другие...
        // Доступ к полям: com.ibm.icu.text.CurrencyPluralInfo.pluralCountToCurrencyUnitPattern, com.ibm.icu.impl.CurrencyData.provider, com.ibm.icu.text.CurrencyPluralInfo.tripleCurrencyStr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
