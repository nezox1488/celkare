package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private com.ibm.icu.util.ULocale ulocale;
    private com.ibm.icu.text.PluralRules pluralRules;
    private java.lang.String pattern;
    private transient com.ibm.icu.text.MessagePattern msgPattern;
    private java.util.Map parsedValues;
    private com.ibm.icu.text.NumberFormat numberFormat;
    private transient double offset;
    private transient com.ibm.icu.text.PluralFormat$PluralSelectorAdapter pluralRulesWrapper;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public PluralFormat() {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.PluralFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(java.util.Locale arg0, com.ibm.icu.text.PluralRules arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.PluralFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(java.util.Locale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.PluralFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.text.PluralRules arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules arg1, java.lang.String arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PluralFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1, java.lang.String arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PluralFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1, java.lang.String arg2, com.ibm.icu.text.NumberFormat arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.init, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(com.ibm.icu.text.PluralRules arg0, com.ibm.icu.text.PluralRules$PluralType arg1, com.ibm.icu.util.ULocale arg2, com.ibm.icu.text.NumberFormat arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.PluralRules.forLocale, com.ibm.icu.text.PluralFormat.resetPattern, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetPattern() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.MessagePattern.clear
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.msgPattern, com.ibm.icu.text.PluralFormat.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.parsePluralStyle, com.ibm.icu.text.MessagePattern.getPluralOffset, com.ibm.icu.text.PluralFormat.resetPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.msgPattern, com.ibm.icu.text.PluralFormat.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int findSubMessage(com.ibm.icu.text.MessagePattern arg0, int arg1, com.ibm.icu.text.PluralFormat$PluralSelector arg2, java.lang.Object arg3, double arg4) {
        // Байткод инструкций: 132
        // Строковые константы: "other", "other", "other"
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part$Type.hasNumericValue, com.ibm.icu.text.MessagePattern.getNumericValue и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_LIMIT, com.ibm.icu.text.PluralFormat.$assertionsDisabled, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String format(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.valueOf, com.ibm.icu.text.PluralFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "'", "' is not a Number"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Number.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(java.lang.Number arg0, double arg1) {
        // Байткод инструкций: 205
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.NumberFormat.format, com.ibm.icu.text.DecimalFormat.toNumberFormatter, com.ibm.icu.number.LocalizedNumberFormatter.format, com.ibm.icu.number.FormattedNumber.toString и другие...
        // Доступ к полям: com.ibm.icu.text.PluralFormat.msgPattern, com.ibm.icu.text.PluralFormat.numberFormat, com.ibm.icu.text.PluralFormat.offset, com.ibm.icu.text.PluralFormat.pluralRulesWrapper, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String parseType(java.lang.String arg0, com.ibm.icu.text.RbnfLenientScanner arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 155
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex, java.text.FieldPosition.getBeginIndex, com.ibm.icu.text.MessagePattern.getPart и другие...
        // Доступ к полям: com.ibm.icu.text.PluralFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR, com.ibm.icu.text.MessagePattern$Part$Type.MSG_START, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.PluralFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.PluralFormat.init
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.PluralRules$PluralType.CARDINAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumberFormat(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.msgPattern, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(com.ibm.icu.text.PluralFormat arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.PluralFormat.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.PluralRules.hashCode, java.util.Map.hashCode
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.parsedValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 61
        // Строковые константы: "locale=", ", rules='", "'" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.PluralFormat.ulocale, com.ibm.icu.text.PluralFormat.pluralRules, com.ibm.icu.text.PluralFormat.pattern, com.ibm.icu.text.PluralFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.text.PluralFormat$PluralSelectorAdapter.<init>, com.ibm.icu.text.PluralFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pluralRulesWrapper, com.ibm.icu.text.PluralFormat.parsedValues, com.ibm.icu.text.PluralFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.PluralRules access$000(com.ibm.icu.text.PluralFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralFormat.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
