package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DecimalFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DecimalFormat extends com.ibm.icu.text.NumberFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 864413376551465018;
    private final int serialVersionOnStream = 5;
    transient com.ibm.icu.impl.number.DecimalFormatProperties properties;
    volatile transient com.ibm.icu.text.DecimalFormatSymbols symbols;
    volatile transient com.ibm.icu.number.LocalizedNumberFormatter formatter;
    volatile transient com.ibm.icu.impl.number.DecimalFormatProperties exportedProperties;
    volatile transient com.ibm.icu.impl.number.parse.NumberParserImpl parser;
    volatile transient com.ibm.icu.impl.number.parse.NumberParserImpl currencyParser;
    private transient int icuMathContextForm;
    public static final int PAD_BEFORE_PREFIX = 0;
    public static final int PAD_AFTER_PREFIX = 1;
    public static final int PAD_BEFORE_SUFFIX = 2;
    public static final int PAD_AFTER_SUFFIX = 3;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DecimalFormat() {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DecimalFormat.getPattern, com.ibm.icu.text.DecimalFormat.getDefaultSymbols, com.ibm.icu.impl.number.DecimalFormatProperties.<init>
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.serialVersionOnStream, com.ibm.icu.text.DecimalFormat.icuMathContextForm, com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalFormat(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.text.DecimalFormat.getDefaultSymbols, com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.text.DecimalFormat.setPropertiesFromPattern, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.serialVersionOnStream, com.ibm.icu.text.DecimalFormat.icuMathContextForm, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalFormat(java.lang.String arg0, com.ibm.icu.text.DecimalFormatSymbols arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.text.DecimalFormat.setPropertiesFromPattern, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.serialVersionOnStream, com.ibm.icu.text.DecimalFormat.icuMathContextForm, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalFormat(java.lang.String arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, com.ibm.icu.text.CurrencyPluralInfo arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setCurrencyPluralInfo, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DecimalFormat(java.lang.String arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.text.DecimalFormat.setPropertiesFromPattern, com.ibm.icu.text.DecimalFormat.refreshFormatter и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.serialVersionOnStream, com.ibm.icu.text.DecimalFormat.icuMathContextForm, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.DecimalFormatSymbols getDefaultSymbols() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.setPropertiesFromPattern, com.ibm.icu.impl.number.DecimalFormatProperties.setPositivePrefix, com.ibm.icu.impl.number.DecimalFormatProperties.setNegativePrefix, com.ibm.icu.impl.number.DecimalFormatProperties.setPositiveSuffix, com.ibm.icu.impl.number.DecimalFormatProperties.setNegativeSuffix
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void applyLocalizedPattern(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringUtils.convertLocalized, com.ibm.icu.text.DecimalFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone, com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.impl.number.DecimalFormatProperties.clone, com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 677
        // Строковые константы: "serialVersionOnStream", "Cannot deserialize newer com.i...", ")" и еще 65
        // Вызовы методов: java.io.ObjectInputStream.readFields, java.io.ObjectInputStream$GetField.getObjectStreamClass, java.io.ObjectStreamClass.getFields, java.io.ObjectInputStream$GetField.get, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(double arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigInteger arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(com.ibm.icu.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.AttributedCharacterIterator formatToCharacterIterator(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format, com.ibm.icu.number.FormattedNumber.toCharacterIterator
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(com.ibm.icu.util.CurrencyAmount arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, java.lang.StringBuffer.length, com.ibm.icu.text.DecimalFormat.fieldPositionHelper, com.ibm.icu.number.FormattedNumber.appendTo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 81
        // Строковые константы: "Text cannot be null", "Cannot start parsing at a nega..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.text.ParsePosition.<init>, java.text.ParsePosition.getIndex, java.lang.String.length, com.ibm.icu.impl.number.parse.ParsedNumber.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CurrencyAmount parseCurrency(java.lang.CharSequence arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Text cannot be null", "Cannot start parsing at a nega..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.text.ParsePosition.<init>, java.text.ParsePosition.getIndex, java.lang.CharSequence.length, com.ibm.icu.impl.number.parse.ParsedNumber.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd, com.ibm.icu.impl.number.parse.ParsedNumber.currencyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.ibm.icu.text.DecimalFormatSymbols getDecimalFormatSymbols() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.clone
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setDecimalFormatSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String getPositivePrefix() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.getAffixImpl
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setPositivePrefix(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setPositivePrefix, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String getNegativePrefix() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.getAffixImpl
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setNegativePrefix(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setNegativePrefix, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String getPositiveSuffix() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.getAffixImpl
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setPositiveSuffix(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setPositiveSuffix, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String getNegativeSuffix() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.getAffixImpl
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setNegativeSuffix(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setNegativeSuffix, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isSignAlwaysShown() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getSignAlwaysShown
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setSignAlwaysShown(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setSignAlwaysShown, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMultiplier() {
        // Байткод инструкций: 18
        // Числовые константы: 10.0
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMultiplier, java.math.BigDecimal.intValue, com.ibm.icu.impl.number.DecimalFormatProperties.getMagnitudeMultiplier, java.lang.Math.pow
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMultiplier(int arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "Multiplier must be nonzero."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.setMagnitudeMultiplier, com.ibm.icu.impl.number.DecimalFormatProperties.setMultiplier, java.math.BigDecimal.valueOf, com.ibm.icu.text.DecimalFormat.refreshFormatter и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.math.BigDecimal getRoundingIncrement() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getRoundingIncrement
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setRoundingIncrement(java.math.BigDecimal arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 2147483647
        // Вызовы методов: java.math.BigDecimal.compareTo, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumFractionDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setRoundingIncrement, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: java.math.BigDecimal.ZERO, com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setRoundingIncrement(com.ibm.icu.math.BigDecimal arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.math.BigDecimal.toBigDecimal, com.ibm.icu.text.DecimalFormat.setRoundingIncrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setRoundingIncrement(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.setRoundingIncrement, java.math.BigDecimal.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getRoundingMode() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getRoundingMode, java.math.RoundingMode.ordinal
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setRoundingMode(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.math.RoundingMode.valueOf, com.ibm.icu.impl.number.DecimalFormatProperties.setRoundingMode, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.math.MathContext getMathContext() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMathContext, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties, com.ibm.icu.text.DecimalFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setMathContext(java.math.MathContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setMathContext, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.math.MathContext getMathContextICU() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getMathContext, java.math.MathContext.getPrecision, java.math.MathContext.getRoundingMode, java.math.RoundingMode.ordinal, com.ibm.icu.math.MathContext.<init>
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.icuMathContextForm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setMathContextICU(com.ibm.icu.math.MathContext arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.math.MathContext.getForm, com.ibm.icu.math.MathContext.getLostDigits, com.ibm.icu.math.MathContext.getDigits, java.math.MathContext.<init>, com.ibm.icu.math.MathContext.getRoundingMode
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.icuMathContextForm, java.math.RoundingMode.UNNECESSARY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMinimumIntegerDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumIntegerDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMinimumIntegerDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumIntegerDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumIntegerDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumIntegerDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMaximumIntegerDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumIntegerDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMaximumIntegerDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumIntegerDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumIntegerDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumIntegerDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMinimumFractionDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumFractionDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMinimumFractionDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumFractionDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumFractionDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumFractionDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMaximumFractionDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumFractionDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMaximumFractionDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumFractionDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumFractionDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumFractionDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean areSignificantDigitsUsed() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumSignificantDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setSignificantDigitsUsed(boolean arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumSignificantDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMinimumSignificantDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumSignificantDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMinimumSignificantDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumSignificantDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMaximumSignificantDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMaximumSignificantDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMaximumSignificantDigits(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumSignificantDigits, com.ibm.icu.impl.number.DecimalFormatProperties.setMaximumSignificantDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getFormatWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getFormatWidth
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setFormatWidth(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setFormatWidth, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized char getPadCharacter() {
        // Байткод инструкций: 15
        // Строковые константы: " "
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getPadString, java.lang.String.charAt, java.lang.CharSequence.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public synchronized void setPadCharacter(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Character.toString, com.ibm.icu.impl.number.DecimalFormatProperties.setPadString, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getPadPosition() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getPadPosition, com.ibm.icu.impl.number.Padder$PadPosition.toOld
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setPadPosition(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.number.Padder$PadPosition.fromOld, com.ibm.icu.impl.number.DecimalFormatProperties.setPadPosition, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isScientificNotation() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumExponentDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setScientificNotation(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumExponentDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized byte getMinimumExponentDigits() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumExponentDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMinimumExponentDigits(byte arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumExponentDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isExponentSignAlwaysShown() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getExponentSignAlwaysShown
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setExponentSignAlwaysShown(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setExponentSignAlwaysShown, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isGroupingUsed() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getGroupingUsed
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setGroupingUsed(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setGroupingUsed, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getGroupingSize() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getGroupingSize
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setGroupingSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setGroupingSize, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getSecondaryGroupingSize() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getSecondaryGroupingSize
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setSecondaryGroupingSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setSecondaryGroupingSize, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int getMinimumGroupingDigits() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getMinimumGroupingDigits
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void setMinimumGroupingDigits(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setMinimumGroupingDigits, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isDecimalSeparatorAlwaysShown() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getDecimalSeparatorAlwaysShown
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setDecimalSeparatorAlwaysShown(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setDecimalSeparatorAlwaysShown, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.util.Currency getCurrency() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getCurrency
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setCurrency(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setCurrency, com.ibm.icu.text.DecimalFormatSymbols.setCurrency, com.ibm.icu.text.DecimalFormatSymbols.getULocale, com.ibm.icu.util.Currency.getName, com.ibm.icu.text.DecimalFormatSymbols.setCurrencySymbol
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.util.Currency$CurrencyUsage getCurrencyUsage() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getCurrencyUsage
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.util.Currency$CurrencyUsage.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setCurrencyUsage(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setCurrencyUsage, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.text.CurrencyPluralInfo getCurrencyPluralInfo() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getCurrencyPluralInfo
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setCurrencyPluralInfo(com.ibm.icu.text.CurrencyPluralInfo arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setCurrencyPluralInfo, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isParseBigDecimal() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getParseToBigDecimal
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setParseBigDecimal(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseToBigDecimal, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getParseMaxDigits() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setParseMaxDigits(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isParseStrict() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getParseMode
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.STRICT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setParseStrict(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseMode, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.STRICT, com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.LENIENT, com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setParseStrictMode(com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseMode, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isParseIntegerOnly() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getParseIntegerOnly
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setParseIntegerOnly(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseIntegerOnly, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isDecimalPatternMatchRequired() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getDecimalPatternMatchRequired
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setDecimalPatternMatchRequired(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setDecimalPatternMatchRequired, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isParseNoExponent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getParseNoExponent
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setParseNoExponent(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseNoExponent, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isParseCaseSensitive() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getParseCaseSensitive
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void setParseCaseSensitive(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.setParseCaseSensitive, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.equals, com.ibm.icu.text.DecimalFormatSymbols.equals
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.hashCode, com.ibm.icu.text.DecimalFormatSymbols.hashCode
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 59
        // Строковые константы: "@", " { symbols@", " }"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, com.ibm.icu.text.DecimalFormat.hashCode и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.String toPattern() {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.copyFrom, com.ibm.icu.impl.number.DecimalFormatProperties.getCurrency, com.ibm.icu.impl.number.DecimalFormatProperties.getCurrencyPluralInfo, com.ibm.icu.impl.number.DecimalFormatProperties.getCurrencyUsage и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.exportedProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.String toLocalizedPattern() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.toPattern, com.ibm.icu.impl.number.PatternStringUtils.convertLocalized
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.LocalizedNumberFormatter toNumberFormatter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$IFixedDecimal getFixedDecimal(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.format, com.ibm.icu.number.FormattedNumber.getFixedDecimal
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void refreshFormatter() {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getLocale, com.ibm.icu.text.DecimalFormatSymbols.getLocale, com.ibm.icu.text.DecimalFormatSymbols.getULocale, java.lang.AssertionError.<init>, com.ibm.icu.number.NumberFormatter.fromDecimalFormat и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.exportedProperties, com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.text.DecimalFormat.symbols, com.ibm.icu.text.DecimalFormat.$assertionsDisabled, com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.impl.number.parse.NumberParserImpl getParser() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.createParserFromProperties
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.parser, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.number.parse.NumberParserImpl getCurrencyParser() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.createParserFromProperties
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.currencyParser, com.ibm.icu.text.DecimalFormat.properties, com.ibm.icu.text.DecimalFormat.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Number safeConvertBigDecimal(java.math.BigDecimal arg0) {
        // Байткод инструкций: 36
        // Числовые константы: Infinity, -Infinity, -0.0
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>, java.math.BigDecimal.signum, java.math.BigDecimal.scale, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setPropertiesFromPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.number.PatternStringParser.parseToExistingProperties
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fieldPositionHelper(com.ibm.icu.number.FormattedNumber arg0, java.text.FieldPosition arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex, com.ibm.icu.number.FormattedNumber.nextFieldPosition, java.text.FieldPosition.getBeginIndex, java.text.FieldPosition.getEndIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setProperties(com.ibm.icu.text.DecimalFormat$PropertySetter arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.DecimalFormat$PropertySetter.set, com.ibm.icu.text.DecimalFormat.refreshFormatter
        // Доступ к полям: com.ibm.icu.text.DecimalFormat.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
