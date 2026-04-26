package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/DecimalFormatProperties.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DecimalFormatProperties implements java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.DecimalFormatProperties DEFAULT;
    private static final long serialVersionUID = 4095518955889349243;
    private transient java.util.Map compactCustomData;
    private transient com.ibm.icu.text.CompactDecimalFormat$CompactStyle compactStyle;
    private transient com.ibm.icu.util.Currency currency;
    private transient com.ibm.icu.text.CurrencyPluralInfo currencyPluralInfo;
    private transient com.ibm.icu.util.Currency$CurrencyUsage currencyUsage;
    private transient boolean decimalPatternMatchRequired;
    private transient boolean decimalSeparatorAlwaysShown;
    private transient boolean exponentSignAlwaysShown;
    private transient int formatWidth;
    private transient int groupingSize;
    private transient boolean groupingUsed;
    private transient int magnitudeMultiplier;
    private transient java.math.MathContext mathContext;
    private transient int maximumFractionDigits;
    private transient int maximumIntegerDigits;
    private transient int maximumSignificantDigits;
    private transient int minimumExponentDigits;
    private transient int minimumFractionDigits;
    private transient int minimumGroupingDigits;
    private transient int minimumIntegerDigits;
    private transient int minimumSignificantDigits;
    private transient java.math.BigDecimal multiplier;
    private transient java.lang.String negativePrefix;
    private transient java.lang.String negativePrefixPattern;
    private transient java.lang.String negativeSuffix;
    private transient java.lang.String negativeSuffixPattern;
    private transient com.ibm.icu.impl.number.Padder$PadPosition padPosition;
    private transient java.lang.String padString;
    private transient boolean parseCaseSensitive;
    private transient boolean parseIntegerOnly;
    private transient com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode parseMode;
    private transient boolean parseNoExponent;
    private transient boolean parseToBigDecimal;
    private transient com.ibm.icu.text.PluralRules pluralRules;
    private transient java.lang.String positivePrefix;
    private transient java.lang.String positivePrefixPattern;
    private transient java.lang.String positiveSuffix;
    private transient java.lang.String positiveSuffixPattern;
    private transient java.math.BigDecimal roundingIncrement;
    private transient java.math.RoundingMode roundingMode;
    private transient int secondaryGroupingSize;
    private transient boolean signAlwaysShown;

    // ========== МЕТОДЫ ==========

    public DecimalFormatProperties() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.impl.number.DecimalFormatProperties _clear() {
        // Байткод инструкций: 128
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData, com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle, com.ibm.icu.impl.number.DecimalFormatProperties.currency, com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo, com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.number.DecimalFormatProperties _copyFrom(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 170
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData, com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle, com.ibm.icu.impl.number.DecimalFormatProperties.currency, com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo, com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean _equals(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 634
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._equalsHelper и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData, com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle, com.ibm.icu.impl.number.DecimalFormatProperties.currency, com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo, com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean _equalsHelper(boolean arg0, boolean arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean _equalsHelper(int arg0, int arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean _equalsHelper(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int _hashCode() {
        // Байткод инструкций: 298
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._hashCodeHelper и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData, com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle, com.ibm.icu.impl.number.DecimalFormatProperties.currency, com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo, com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int _hashCodeHelper(boolean arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int _hashCodeHelper(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int _hashCodeHelper(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties clone() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.clone, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties copyFrom(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._copyFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getCompactCustomData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CompactDecimalFormat$CompactStyle getCompactStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Currency getCurrency() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CurrencyPluralInfo getCurrencyPluralInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Currency$CurrencyUsage getCurrencyUsage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getDecimalPatternMatchRequired() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.decimalPatternMatchRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getDecimalSeparatorAlwaysShown() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.decimalSeparatorAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getExponentSignAlwaysShown() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.exponentSignAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getFormatWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.formatWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGroupingSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.groupingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getGroupingUsed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.groupingUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMagnitudeMultiplier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.magnitudeMultiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.math.MathContext getMathContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaximumFractionDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximumSignificantDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumSignificantDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumExponentDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumExponentDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumFractionDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumGroupingDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumGroupingDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumIntegerDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinimumSignificantDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumSignificantDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.math.BigDecimal getMultiplier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNegativePrefix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNegativePrefixPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativePrefixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNegativeSuffix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativeSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNegativeSuffixPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativeSuffixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.Padder$PadPosition getPadPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.padPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPadString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.padString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getParseCaseSensitive() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseCaseSensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getParseIntegerOnly() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseIntegerOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode getParseMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getParseNoExponent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseNoExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getParseToBigDecimal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseToBigDecimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRules getPluralRules() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPositivePrefix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positivePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPositivePrefixPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positivePrefixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPositiveSuffix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positiveSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPositiveSuffixPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positiveSuffixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigDecimal getRoundingIncrement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.roundingIncrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.RoundingMode getRoundingMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSecondaryGroupingSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.secondaryGroupingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getSignAlwaysShown() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.signAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties._hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.readObjectImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void readObjectImpl(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 69
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.impl.number.DecimalFormatProperties.clear, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject, java.lang.Class.getDeclaredField и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setCompactCustomData(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactCustomData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setCompactStyle(com.ibm.icu.text.CompactDecimalFormat$CompactStyle arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.compactStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setCurrency(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setCurrencyPluralInfo(com.ibm.icu.text.CurrencyPluralInfo arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.CurrencyPluralInfo.clone
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currencyPluralInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setCurrencyUsage(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.currencyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setDecimalPatternMatchRequired(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.decimalPatternMatchRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setDecimalSeparatorAlwaysShown(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.decimalSeparatorAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setExponentSignAlwaysShown(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.exponentSignAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setFormatWidth(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.formatWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setGroupingSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.groupingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setGroupingUsed(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.groupingUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMagnitudeMultiplier(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.magnitudeMultiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMathContext(java.math.MathContext arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.mathContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMaximumFractionDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMaximumIntegerDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMaximumSignificantDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.maximumSignificantDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMinimumExponentDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumExponentDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMinimumFractionDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMinimumGroupingDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumGroupingDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMinimumIntegerDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumIntegerDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMinimumSignificantDigits(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.minimumSignificantDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setMultiplier(java.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setNegativePrefix(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setNegativePrefixPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativePrefixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setNegativeSuffix(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativeSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setNegativeSuffixPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.negativeSuffixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPadPosition(com.ibm.icu.impl.number.Padder$PadPosition arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.padPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPadString(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.padString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setParseCaseSensitive(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseCaseSensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setParseIntegerOnly(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseIntegerOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setParseMode(com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setParseNoExponent(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseNoExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setParseToBigDecimal(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.parseToBigDecimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPluralRules(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPositivePrefix(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positivePrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPositivePrefixPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positivePrefixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPositiveSuffix(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positiveSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setPositiveSuffixPattern(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.positiveSuffixPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setRoundingIncrement(java.math.BigDecimal arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.roundingIncrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setRoundingMode(java.math.RoundingMode arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setSecondaryGroupingSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.secondaryGroupingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.DecimalFormatProperties setSignAlwaysShown(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.signAlwaysShown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "<Properties", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.number.DecimalFormatProperties.toStringBare, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toStringBare(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 94
        // Строковые константы: " ", ":", " " и еще 1
        // Вызовы методов: java.lang.Class.getDeclaredFields, java.lang.reflect.Field.get, java.lang.IllegalArgumentException.printStackTrace, java.lang.IllegalAccessException.printStackTrace, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.writeObjectImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeObjectImpl(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 114
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.util.ArrayList.<init>, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getModifiers и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
