package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TimeUnitFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeUnitFormat extends com.ibm.icu.text.MeasureFormat {

    // ========== ПОЛЯ ==========
    public static final int FULL_NAME = 0;
    public static final int ABBREVIATED_NAME = 1;
    private static final int TOTAL_STYLES = 2;
    private static final long serialVersionUID = -3707773153184971529;
    private com.ibm.icu.text.NumberFormat format;
    private com.ibm.icu.util.ULocale locale;
    private int style;
    private transient java.util.Map timeUnitToCountToPatterns;
    private transient com.ibm.icu.text.PluralRules pluralRules;
    private transient boolean isReady;
    private static final java.lang.String DEFAULT_PATTERN_FOR_SECOND = "{0} s";
    private static final java.lang.String DEFAULT_PATTERN_FOR_MINUTE = "{0} min";
    private static final java.lang.String DEFAULT_PATTERN_FOR_HOUR = "{0} h";
    private static final java.lang.String DEFAULT_PATTERN_FOR_DAY = "{0} d";
    private static final java.lang.String DEFAULT_PATTERN_FOR_WEEK = "{0} w";
    private static final java.lang.String DEFAULT_PATTERN_FOR_MONTH = "{0} m";
    private static final java.lang.String DEFAULT_PATTERN_FOR_YEAR = "{0} y";

    // ========== МЕТОДЫ ==========

    public TimeUnitFormat() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.TimeUnitFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TimeUnitFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TimeUnitFormat(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TimeUnitFormat(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "style should be either FULL_NA..."
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.<init>, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$FormatWidth.WIDE, com.ibm.icu.text.MeasureFormat$FormatWidth.SHORT, com.ibm.icu.text.TimeUnitFormat.format, com.ibm.icu.text.TimeUnitFormat.style, com.ibm.icu.text.TimeUnitFormat.isReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TimeUnitFormat(com.ibm.icu.util.ULocale arg0, int arg1, com.ibm.icu.text.NumberFormat arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.<init>, com.ibm.icu.text.NumberFormat.clone, com.ibm.icu.text.TimeUnitFormat.setNumberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TimeUnitFormat(java.util.Locale arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.TimeUnitFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.TimeUnitFormat setLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.setLocale, com.ibm.icu.text.TimeUnitFormat.clearCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeUnitFormat setLocale(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.TimeUnitFormat.setLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeUnitFormat setNumberFormat(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getNumberInstance, com.ibm.icu.text.TimeUnitFormat.clearCache
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.format, com.ibm.icu.text.TimeUnitFormat.locale, com.ibm.icu.text.TimeUnitFormat.isReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.NumberFormat getNumberFormatInternal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.number.LocalizedNumberFormatter getNumberFormatter() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.toNumberFormatter
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeUnitAmount parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 206
        // Строковые константы: "zero", "one", "two"
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.setup, java.text.ParsePosition.getIndex, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.isReady, com.ibm.icu.text.TimeUnitFormat.timeUnitToCountToPatterns, com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setup() {
        // Байткод инструкций: 67
        // Строковые константы: "units/duration", "unitsShort/duration"
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getLocale, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.TimeUnitFormat.setLocale, com.ibm.icu.text.NumberFormat.getNumberInstance, com.ibm.icu.text.PluralRules.forLocale и другие...
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.locale, com.ibm.icu.text.TimeUnitFormat.format, com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.TimeUnitFormat.pluralRules, com.ibm.icu.text.TimeUnitFormat.timeUnitToCountToPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setup(java.lang.String arg0, java.util.Map arg1, int arg2, java.util.Set arg3) {
        // Байткод инструкций: 97
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, com.ibm.icu.util.TimeUnit.values, com.ibm.icu.text.PluralRules.getKeywords и другие...
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.locale, com.ibm.icu.text.TimeUnitFormat.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void searchInTree(java.lang.String arg0, int arg1, com.ibm.icu.util.TimeUnit arg2, java.lang.String arg3, java.lang.String arg4, java.util.Map arg5) {
        // Байткод инструкций: 211
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "unitsShort", "units" и еще 9
        // Вызовы методов: com.ibm.icu.util.TimeUnit.toString, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback, com.ibm.icu.text.MessageFormat.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.locale, com.ibm.icu.util.TimeUnit.SECOND, com.ibm.icu.util.TimeUnit.MINUTE, com.ibm.icu.util.TimeUnit.HOUR, com.ibm.icu.util.TimeUnit.WEEK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.clone, com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.toTimeUnitProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.<init>
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat.locale, com.ibm.icu.text.TimeUnitFormat.style, com.ibm.icu.text.TimeUnitFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Measure parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.parseObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeUnitFormat.parseObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
