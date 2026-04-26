package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumberFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class NumberFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    public static final int NUMBERSTYLE = 0;
    public static final int CURRENCYSTYLE = 1;
    public static final int PERCENTSTYLE = 2;
    public static final int SCIENTIFICSTYLE = 3;
    public static final int INTEGERSTYLE = 4;
    public static final int ISOCURRENCYSTYLE = 5;
    public static final int PLURALCURRENCYSTYLE = 6;
    public static final int ACCOUNTINGCURRENCYSTYLE = 7;
    public static final int CASHCURRENCYSTYLE = 8;
    public static final int STANDARDCURRENCYSTYLE = 9;
    public static final int INTEGER_FIELD = 0;
    public static final int FRACTION_FIELD = 1;
    private static com.ibm.icu.text.NumberFormat$NumberFormatShim shim;
    private static final char[] doubleCurrencySign;
    private static final java.lang.String doubleCurrencyStr;
    private boolean groupingUsed;
    private byte maxIntegerDigits;
    private byte minIntegerDigits;
    private byte maxFractionDigits;
    private byte minFractionDigits;
    private boolean parseIntegerOnly;
    private int maximumIntegerDigits;
    private int minimumIntegerDigits;
    private int maximumFractionDigits;
    private int minimumFractionDigits;
    private com.ibm.icu.util.Currency currency;
    static final int currentSerialVersion = 2;
    private int serialVersionOnStream;
    private static final long serialVersionUID = -2308460125733713944;
    private boolean parseStrict;
    private com.ibm.icu.text.DisplayContext capitalizationSetting;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "Cannot format given Object as ..."
        // Вызовы методов: java.lang.Long.longValue, com.ibm.icu.text.NumberFormat.format, java.lang.Number.doubleValue, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.NumberFormat.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(long arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(java.math.BigInteger arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(java.math.BigDecimal arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(com.ibm.icu.util.CurrencyAmount arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.StringBuffer format(double arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public abstract java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public abstract java.lang.StringBuffer format(java.math.BigInteger arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public abstract java.lang.StringBuffer format(java.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public abstract java.lang.StringBuffer format(com.ibm.icu.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public java.lang.StringBuffer format(com.ibm.icu.util.CurrencyAmount arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getCurrency, com.ibm.icu.util.CurrencyAmount.getCurrency, com.ibm.icu.util.Currency.equals, com.ibm.icu.text.NumberFormat.setCurrency, com.ibm.icu.util.CurrencyAmount.getNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1);

    public java.lang.Number parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 32
        // Строковые константы: "Unparseable number: ""
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.NumberFormat.parse, java.text.ParsePosition.getIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CurrencyAmount parseCurrency(java.lang.CharSequence arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.CharSequence.toString, com.ibm.icu.text.NumberFormat.parse, com.ibm.icu.text.NumberFormat.getEffectiveCurrency, com.ibm.icu.util.CurrencyAmount.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isParseIntegerOnly() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.parseIntegerOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setParseIntegerOnly(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.NumberFormat.parseIntegerOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setParseStrict(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.NumberFormat.parseStrict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isParseStrict() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.parseStrict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setContext(com.ibm.icu.text.DisplayContext arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DisplayContext.type
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.NumberFormat.capitalizationSetting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.DisplayContext getContext(com.ibm.icu.text.DisplayContext$Type arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.NumberFormat.capitalizationSetting, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getInstance(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getInstance(java.util.Locale arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getNumberInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getNumberInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getNumberInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getIntegerInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getIntegerInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getIntegerInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getCurrencyInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getCurrencyInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getCurrencyInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getPercentInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getPercentInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getPercentInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat getScientificInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getScientificInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberFormat getScientificInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.NumberFormat$NumberFormatShim getShim() {
        // Байткод инструкций: 27
        // Строковые константы: "com.ibm.icu.text.NumberFormatS..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.newInstance, java.lang.Exception.getMessage, java.lang.RuntimeException.<init>
        // Доступ к полям: com.ibm.icu.text.NumberFormat.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.text.NumberFormat.getShim, com.ibm.icu.text.NumberFormat$NumberFormatShim.getAvailableLocales
        // Доступ к полям: com.ibm.icu.text.NumberFormat.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.text.NumberFormat.getShim, com.ibm.icu.text.NumberFormat$NumberFormatShim.getAvailableULocales
        // Доступ к полям: com.ibm.icu.text.NumberFormat.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object registerFactory(com.ibm.icu.text.NumberFormat$NumberFormatFactory arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "factory must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.NumberFormat.getShim, com.ibm.icu.text.NumberFormat$NumberFormatShim.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "registryKey must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.NumberFormat$NumberFormatShim.unregister
        // Доступ к полям: com.ibm.icu.text.NumberFormat.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumIntegerDigits, com.ibm.icu.text.NumberFormat.maxFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Object.getClass и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumIntegerDigits, com.ibm.icu.text.NumberFormat.minimumIntegerDigits, com.ibm.icu.text.NumberFormat.maximumFractionDigits, com.ibm.icu.text.NumberFormat.minimumFractionDigits, com.ibm.icu.text.NumberFormat.groupingUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UFormat.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isGroupingUsed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.groupingUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setGroupingUsed(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.NumberFormat.groupingUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaximumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaximumIntegerDigits(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumIntegerDigits, com.ibm.icu.text.NumberFormat.minimumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMinimumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.minimumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMinimumIntegerDigits(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.ibm.icu.text.NumberFormat.minimumIntegerDigits, com.ibm.icu.text.NumberFormat.maximumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaximumFractionDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaximumFractionDigits(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumFractionDigits, com.ibm.icu.text.NumberFormat.minimumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMinimumFractionDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.minimumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMinimumFractionDigits(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.ibm.icu.text.NumberFormat.minimumFractionDigits, com.ibm.icu.text.NumberFormat.maximumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCurrency(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.NumberFormat.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.Currency getCurrency() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberFormat.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.util.Currency getEffectiveCurrency() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getCurrency, com.ibm.icu.text.NumberFormat.getLocale, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Currency.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.VALID_LOCALE, com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRoundingMode() {
        // Байткод инструкций: 5
        // Строковые константы: "getRoundingMode must be implem..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRoundingMode(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "setRoundingMode must be implem..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.NumberFormat getInstance(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "choice should be from NUMBERST..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.NumberFormat.getShim, com.ibm.icu.text.NumberFormat$NumberFormatShim.createInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.NumberFormat createInstance(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 173
        // Строковые константы: "¤", "/", "/" и еще 1
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getPattern, com.ibm.icu.text.DecimalFormatSymbols.<init>, com.ibm.icu.text.DecimalFormatSymbols.getCurrencyPattern, java.lang.String.replace, com.ibm.icu.text.NumberingSystem.getInstance и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat.doubleCurrencyStr, com.ibm.icu.util.Currency$CurrencyUsage.CASH, com.ibm.icu.util.ULocale.VALID_LOCALE, com.ibm.icu.util.ULocale.ACTUAL_LOCALE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.String getPattern(java.util.Locale arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat.getPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.String getPattern(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getPatternForStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPatternForStyle(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.NumberingSystem.getInstance, com.ibm.icu.text.NumberingSystem.getName, com.ibm.icu.text.NumberFormat.getPatternForStyleAndNumberingSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPatternForStyleAndNumberingSystem(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 89
        // Строковые константы: "decimalFormat", "cf", "account" и еще 11
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, java.lang.String.equals, java.lang.AssertionError.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 58
        // Строковые константы: "Digit count range invalid"
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.InvalidObjectException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat.serialVersionOnStream, com.ibm.icu.text.NumberFormat.maxIntegerDigits, com.ibm.icu.text.NumberFormat.maximumIntegerDigits, com.ibm.icu.text.NumberFormat.minIntegerDigits, com.ibm.icu.text.NumberFormat.minimumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat.maximumIntegerDigits, com.ibm.icu.text.NumberFormat.maxIntegerDigits, com.ibm.icu.text.NumberFormat.minimumIntegerDigits, com.ibm.icu.text.NumberFormat.minIntegerDigits, com.ibm.icu.text.NumberFormat.maximumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NumberFormat() {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>
        // Доступ к полям: com.ibm.icu.text.NumberFormat.groupingUsed, com.ibm.icu.text.NumberFormat.maxIntegerDigits, com.ibm.icu.text.NumberFormat.minIntegerDigits, com.ibm.icu.text.NumberFormat.maxFractionDigits, com.ibm.icu.text.NumberFormat.minFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
