package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MeasureFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MeasureFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    static final long serialVersionUID = -7182021401701778240;
    private final transient com.ibm.icu.text.MeasureFormat$FormatWidth formatWidth;
    private final transient com.ibm.icu.text.PluralRules rules;
    private final transient com.ibm.icu.text.MeasureFormat$NumericFormatters numericFormatters;
    private final transient com.ibm.icu.text.NumberFormat numberFormat;
    private final transient com.ibm.icu.number.LocalizedNumberFormatter numberFormatter;
    private static final com.ibm.icu.impl.SimpleCache localeToNumericDurationFormatters;
    private static final java.util.Map hmsTo012;
    private static final int MEASURE_FORMAT = 0;
    private static final int TIME_UNIT_FORMAT = 1;
    private static final int CURRENCY_FORMAT = 2;
    static final int NUMBER_FORMATTER_STANDARD = 1;
    static final int NUMBER_FORMATTER_CURRENCY = 2;
    static final int NUMBER_FORMATTER_INTEGER = 3;
    private transient com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry formatter1;
    private transient com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry formatter2;
    private transient com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry formatter3;
    private static final java.util.Map localeIdToRangeFormat;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.MeasureFormat getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance, com.ibm.icu.text.MeasureFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getInstance(java.util.Locale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.MeasureFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1, com.ibm.icu.text.NumberFormat arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getInstance(java.util.Locale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1, com.ibm.icu.text.NumberFormat arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.MeasureFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 113
        // Вызовы методов: java.lang.StringBuffer.length, java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex, java.util.Collection.size, java.util.Collection.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Measure parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String formatMeasures(com.ibm.icu.util.Measure[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.MeasureFormat.formatMeasures, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.DontCareFieldPosition.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder formatMeasurePerUnit(com.ibm.icu.util.Measure arg0, com.ibm.icu.util.MeasureUnit arg1, java.lang.StringBuilder arg2, java.text.FieldPosition arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.Measure.getUnit, com.ibm.icu.text.MeasureFormat.getUnitFormatterFromCache, com.ibm.icu.util.Measure.getNumber, com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder formatMeasures(java.lang.StringBuilder arg0, java.text.FieldPosition arg1, com.ibm.icu.util.Measure[] arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.text.MeasureFormat.formatMeasuresInternal, java.text.FieldPosition.getEndIndex, java.text.FieldPosition.getBeginIndex, java.text.FieldPosition.setBeginIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void formatMeasuresInternal(java.lang.Appendable arg0, java.text.FieldPosition arg1, com.ibm.icu.util.Measure[] arg2) {
        // Байткод инструкций: 109
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.formatMeasure, com.ibm.icu.number.FormattedNumber.nextFieldPosition, com.ibm.icu.number.FormattedNumber.appendTo, com.ibm.icu.text.MeasureFormat.toHMS, com.ibm.icu.text.MeasureFormat.formatNumeric и другие...
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth, com.ibm.icu.text.MeasureFormat$FormatWidth.NUMERIC, com.ibm.icu.impl.DontCareFieldPosition.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getUnitDisplayName(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.impl.number.LongNameHandler.getUnitDisplayName
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth, com.ibm.icu.text.MeasureFormat$FormatWidth.unitWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getWidth, com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.util.ULocale.equals, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, com.ibm.icu.text.NumberFormat.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.util.ULocale.hashCode, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, com.ibm.icu.text.NumberFormat.hashCode, com.ibm.icu.text.MeasureFormat.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.MeasureFormat$FormatWidth getWidth() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth, com.ibm.icu.text.MeasureFormat$FormatWidth.DEFAULT_CURRENCY, com.ibm.icu.text.MeasureFormat$FormatWidth.WIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.ULocale getLocale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale
        // Доступ к полям: com.ibm.icu.util.ULocale.VALID_LOCALE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.NumberFormat getNumberFormatInternal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getCurrencyFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CurrencyFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getCurrencyFormat(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.MeasureFormat.getCurrencyFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MeasureFormat getCurrencyFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.MeasureFormat.getCurrencyFormat
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.MeasureFormat withLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getWidth, com.ibm.icu.text.MeasureFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.MeasureFormat withNumberFormat(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.text.MeasureFormat.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth, com.ibm.icu.text.MeasureFormat.rules, com.ibm.icu.text.MeasureFormat.numericFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MeasureFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MeasureFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1, com.ibm.icu.text.NumberFormat arg2, com.ibm.icu.text.PluralRules arg3, com.ibm.icu.text.MeasureFormat$NumericFormatters arg4) {
        // Байткод инструкций: 83
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.MeasureFormat.setLocale, com.ibm.icu.text.PluralRules.forLocale, com.ibm.icu.text.NumberFormat.getInstance, com.ibm.icu.text.NumberFormat.clone и другие...
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatter1, com.ibm.icu.text.MeasureFormat.formatter2, com.ibm.icu.text.MeasureFormat.formatter3, com.ibm.icu.text.MeasureFormat.formatWidth, com.ibm.icu.text.MeasureFormat.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    MeasureFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1, com.ibm.icu.text.NumberFormat arg2, com.ibm.icu.text.PluralRules arg3) {
        // Байткод инструкций: 17
        // Строковые константы: "The format width 'numeric' is ..."
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$FormatWidth.NUMERIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.MeasureFormat$NumericFormatters loadNumericFormatters(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "hm", "ms" и еще 1
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.text.MeasureFormat.loadNumericDurationFormat, com.ibm.icu.text.MeasureFormat$NumericFormatters.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized com.ibm.icu.number.LocalizedNumberFormatter getUnitFormatterFromCache(int arg0, com.ibm.icu.util.MeasureUnit arg1, com.ibm.icu.util.MeasureUnit arg2) {
        // Байткод инструкций: 170
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getNumberFormatter, com.ibm.icu.number.LocalizedNumberFormatter.unit, com.ibm.icu.number.LocalizedNumberFormatter.perUnit, com.ibm.icu.number.LocalizedNumberFormatter.unitWidth, com.ibm.icu.text.MeasureFormat.getLocale и другие...
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatter1, com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry.type, com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry.unit, com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry.perUnit, com.ibm.icu.text.MeasureFormat$NumberFormatterCacheEntry.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized void clearCache() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatter1, com.ibm.icu.text.MeasureFormat.formatter2, com.ibm.icu.text.MeasureFormat.formatter3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.number.LocalizedNumberFormatter getNumberFormatter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.numberFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.number.FormattedNumber formatMeasure(com.ibm.icu.util.Measure arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.Measure.getUnit, com.ibm.icu.text.MeasureFormat.getUnitFormatterFromCache, com.ibm.icu.util.Measure.getNumber, com.ibm.icu.number.LocalizedNumberFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.number.FormattedNumber formatMeasureInteger(com.ibm.icu.util.Measure arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.Measure.getUnit, com.ibm.icu.text.MeasureFormat.getUnitFormatterFromCache, com.ibm.icu.util.Measure.getNumber, com.ibm.icu.number.LocalizedNumberFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void formatMeasuresSlowTrack(com.ibm.icu.text.ListFormatter arg0, java.lang.Appendable arg1, java.text.FieldPosition arg2, com.ibm.icu.util.Measure[] arg3) {
        // Байткод инструкций: 92
        // Вызовы методов: java.text.FieldPosition.getFieldAttribute, java.text.FieldPosition.getField, java.text.FieldPosition.<init>, com.ibm.icu.text.MeasureFormat.formatMeasure, com.ibm.icu.text.MeasureFormat.formatMeasureInteger и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String loadNumericDurationFormat(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "durationUnits/%s", "h", "H"
        // Вызовы методов: java.lang.String.format, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.getString, java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Number[] toHMS(com.ibm.icu.util.Measure[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.util.Measure.getNumber, java.lang.Number.doubleValue, com.ibm.icu.util.Measure.getUnit, java.util.Map.get, java.lang.Integer.intValue и другие...
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.hmsTo012
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void formatNumeric(java.lang.Number[] arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 240
        // Вызовы методов: com.ibm.icu.text.MeasureFormat$NumericFormatters.getHourMinuteSecond, java.lang.Integer.valueOf, java.lang.Number.doubleValue, java.lang.Math.floor, java.lang.Double.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.numericFormatters, com.ibm.icu.text.MeasureFormat.numberFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object toTimeUnitProxy() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, com.ibm.icu.text.MeasureFormat$MeasureProxy.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object toCurrencyProxy() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, com.ibm.icu.text.MeasureFormat$MeasureProxy.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.getLocale, com.ibm.icu.text.MeasureFormat.getNumberFormatInternal, com.ibm.icu.text.MeasureFormat$MeasureProxy.<init>
        // Доступ к полям: com.ibm.icu.text.MeasureFormat.formatWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MeasureFormat$FormatWidth fromFormatWidthOrdinal(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.MeasureFormat$FormatWidth.values
        // Доступ к полям: com.ibm.icu.text.MeasureFormat$FormatWidth.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getRangeFormat(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.MeasureFormat$FormatWidth arg1) {
        // Байткод инструкций: 98
        // Строковые константы: "fr", "com/ibm/icu/impl/data/icudt66b", "NumberElements/" и еще 2
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, java.lang.String.equals, com.ibm.icu.text.MeasureFormat.getRangeFormat, java.util.Map.get, com.ibm.icu.util.UResourceBundle.getBundleInstance и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.text.MeasureFormat.localeIdToRangeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.parseObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.MeasureFormat$FormatWidth access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.MeasureFormat.fromFormatWidthOrdinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
