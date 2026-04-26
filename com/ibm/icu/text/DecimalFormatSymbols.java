package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DecimalFormatSymbols.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DecimalFormatSymbols implements java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final int CURRENCY_SPC_CURRENCY_MATCH = 0;
    public static final int CURRENCY_SPC_SURROUNDING_MATCH = 1;
    public static final int CURRENCY_SPC_INSERT = 2;
    private java.lang.String[] currencySpcBeforeSym;
    private java.lang.String[] currencySpcAfterSym;
    private static final java.lang.String[] SYMBOL_KEYS;
    private static final java.lang.String[] DEF_DIGIT_STRINGS_ARRAY;
    private static final char[] DEF_DIGIT_CHARS_ARRAY;
    private static final char DEF_DECIMAL_SEPARATOR = 46;
    private static final char DEF_GROUPING_SEPARATOR = 44;
    private static final char DEF_PERCENT = 37;
    private static final char DEF_MINUS_SIGN = 45;
    private static final char DEF_PLUS_SIGN = 43;
    private static final char DEF_PERMILL = 8240;
    private static final java.lang.String[] SYMBOL_DEFAULTS;
    private static final java.lang.String LATIN_NUMBERING_SYSTEM = "latn";
    private static final java.lang.String NUMBER_ELEMENTS = "NumberElements";
    private static final java.lang.String SYMBOLS = "symbols";
    private char zeroDigit;
    private char[] digits;
    private java.lang.String[] digitStrings;
    private transient int codePointZero;
    private char groupingSeparator;
    private java.lang.String groupingSeparatorString;
    private char decimalSeparator;
    private java.lang.String decimalSeparatorString;
    private char perMill;
    private java.lang.String perMillString;
    private char percent;
    private java.lang.String percentString;
    private char digit;
    private char sigDigit;
    private char patternSeparator;
    private java.lang.String infinity;
    private java.lang.String NaN;
    private char minusSign;
    private java.lang.String minusString;
    private char plusSign;
    private java.lang.String plusString;
    private java.lang.String currencySymbol;
    private java.lang.String intlCurrencySymbol;
    private char monetarySeparator;
    private java.lang.String monetarySeparatorString;
    private char monetaryGroupingSeparator;
    private java.lang.String monetaryGroupingSeparatorString;
    private char exponential;
    private java.lang.String exponentSeparator;
    private char padEscape;
    private java.util.Locale requestedLocale;
    private com.ibm.icu.util.ULocale ulocale;
    private java.lang.String exponentMultiplicationSign;
    private static final long serialVersionUID = 5772796243397350300;
    private static final int currentSerialVersion = 8;
    private int serialVersionOnStream;
    private static final com.ibm.icu.impl.CacheBase cachedLocaleData;
    private java.lang.String currencyPattern;
    private com.ibm.icu.util.ULocale validLocale;
    private com.ibm.icu.util.ULocale actualLocale;
    private transient com.ibm.icu.util.Currency currency;

    // ========== МЕТОДЫ ==========

    public DecimalFormatSymbols() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DecimalFormatSymbols.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalFormatSymbols(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecimalFormatSymbols(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DecimalFormatSymbols.initialize
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentMultiplicationSign, com.ibm.icu.text.DecimalFormatSymbols.serialVersionOnStream, com.ibm.icu.text.DecimalFormatSymbols.currencyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DecimalFormatSymbols(java.util.Locale arg0, com.ibm.icu.text.NumberingSystem arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DecimalFormatSymbols(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.NumberingSystem arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DecimalFormatSymbols.initialize
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentMultiplicationSign, com.ibm.icu.text.DecimalFormatSymbols.serialVersionOnStream, com.ibm.icu.text.DecimalFormatSymbols.currencyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.DecimalFormatSymbols getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DecimalFormatSymbols getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DecimalFormatSymbols getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DecimalFormatSymbols forNumberingSystem(java.util.Locale arg0, com.ibm.icu.text.NumberingSystem arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DecimalFormatSymbols forNumberingSystem(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.NumberingSystem arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getZeroDigit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.zeroDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char[] getDigits() {
        // Байткод инструкций: 5
        // Вызовы методов: [C.clone
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setZeroDigit(char arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: [Ljava.lang.String;.clone, [C.clone, java.lang.String.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.zeroDigit, com.ibm.icu.text.DecimalFormatSymbols.digitStrings, com.ibm.icu.text.DecimalFormatSymbols.digits, com.ibm.icu.text.DecimalFormatSymbols.codePointZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getDigitStrings() {
        // Байткод инструкций: 5
        // Вызовы методов: [Ljava.lang.String;.clone
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digitStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getDigitStringsLocal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digitStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCodePointZero() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.codePointZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDigitStrings(java.lang.String[] arg0) {
        // Байткод инструкций: 137
        // Строковые константы: "The input digit string array i...", "Number of digit strings is not...", "The input digit string array c..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.lang.String.length, java.lang.Character.codePointAt, java.lang.Character.charCount и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digitStrings, com.ibm.icu.text.DecimalFormatSymbols.codePointZero, com.ibm.icu.text.DecimalFormatSymbols.DEF_DIGIT_CHARS_ARRAY, com.ibm.icu.text.DecimalFormatSymbols.zeroDigit, com.ibm.icu.text.DecimalFormatSymbols.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getSignificantDigit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.sigDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setSignificantDigit(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.sigDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getGroupingSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.groupingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setGroupingSeparator(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.groupingSeparator, com.ibm.icu.text.DecimalFormatSymbols.groupingSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getGroupingSeparatorString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.groupingSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGroupingSeparatorString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input grouping separator i..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.groupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.groupingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getDecimalSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.decimalSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setDecimalSeparator(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.decimalSeparator, com.ibm.icu.text.DecimalFormatSymbols.decimalSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDecimalSeparatorString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.decimalSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecimalSeparatorString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input decimal separator is..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.decimalSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.decimalSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getPerMill() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.perMill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setPerMill(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.perMill, com.ibm.icu.text.DecimalFormatSymbols.perMillString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPerMillString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.perMillString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPerMillString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input permille string is n..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.perMillString, com.ibm.icu.text.DecimalFormatSymbols.perMill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getPercent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.percent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setPercent(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.percent, com.ibm.icu.text.DecimalFormatSymbols.percentString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPercentString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.percentString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPercentString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input percent sign is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.percentString, com.ibm.icu.text.DecimalFormatSymbols.percent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getDigit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setDigit(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getPatternSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.patternSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setPatternSeparator(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.patternSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInfinity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInfinity(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNaN() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.NaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNaN(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.NaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getMinusSign() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.minusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setMinusSign(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.minusSign, com.ibm.icu.text.DecimalFormatSymbols.minusString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMinusSignString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.minusString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMinusSignString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input minus sign is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.minusString, com.ibm.icu.text.DecimalFormatSymbols.minusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getPlusSign() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.plusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setPlusSign(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.plusSign, com.ibm.icu.text.DecimalFormatSymbols.plusString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPlusSignString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.plusString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPlusSignString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input plus sign is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.plusString, com.ibm.icu.text.DecimalFormatSymbols.plusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCurrencySymbol() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrencySymbol(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInternationalCurrencySymbol() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.intlCurrencySymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInternationalCurrencySymbol(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.intlCurrencySymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.Currency getCurrency() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrency(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.util.Currency.getCurrencyCode, com.ibm.icu.util.Currency.getSymbol
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currency, com.ibm.icu.text.DecimalFormatSymbols.intlCurrencySymbol, com.ibm.icu.text.DecimalFormatSymbols.requestedLocale, com.ibm.icu.text.DecimalFormatSymbols.currencySymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getMonetaryDecimalSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetarySeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setMonetaryDecimalSeparator(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetarySeparator, com.ibm.icu.text.DecimalFormatSymbols.monetarySeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMonetaryDecimalSeparatorString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetarySeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMonetaryDecimalSeparatorString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input monetary decimal sep..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetarySeparatorString, com.ibm.icu.text.DecimalFormatSymbols.monetarySeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getMonetaryGroupingSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setMonetaryGroupingSeparator(char arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparator, com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMonetaryGroupingSeparatorString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparatorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMonetaryGroupingSeparatorString(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "The input monetary grouping se..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.monetaryGroupingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String getCurrencyPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExponentMultiplicationSign() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentMultiplicationSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setExponentMultiplicationSign(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentMultiplicationSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getExponentSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setExponentSeparator(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.exponentSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getPadEscape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.padEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setPadEscape(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.padEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPatternForCurrencySpacing(int arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "unknown currency spacing: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySpcBeforeSym, com.ibm.icu.text.DecimalFormatSymbols.currencySpcAfterSym
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPatternForCurrencySpacing(int arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "unknown currency spacing: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, [Ljava.lang.String;.clone
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySpcBeforeSym, com.ibm.icu.text.DecimalFormatSymbols.currencySpcAfterSym
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.requestedLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getULocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 194
        // Вызовы методов: java.lang.String.equals, java.util.Arrays.equals и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySpcBeforeSym, com.ibm.icu.text.DecimalFormatSymbols.currencySpcAfterSym, com.ibm.icu.text.DecimalFormatSymbols.digits, com.ibm.icu.text.DecimalFormatSymbols.zeroDigit, com.ibm.icu.text.DecimalFormatSymbols.groupingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.digits, com.ibm.icu.text.DecimalFormatSymbols.groupingSeparator, com.ibm.icu.text.DecimalFormatSymbols.decimalSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void initialize(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.NumberingSystem arg1) {
        // Байткод инструкций: 169
        // Строковые константы: "numbers", "XXX", "¤"
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale, com.ibm.icu.text.NumberingSystem.getName, com.ibm.icu.util.ULocale.setKeywordValue, com.ibm.icu.impl.CacheBase.getInstance, com.ibm.icu.text.DecimalFormatSymbols.setLocale и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.requestedLocale, com.ibm.icu.text.DecimalFormatSymbols.ulocale, com.ibm.icu.text.DecimalFormatSymbols.cachedLocaleData, com.ibm.icu.text.DecimalFormatSymbols$CacheData.validLocale, com.ibm.icu.text.DecimalFormatSymbols$CacheData.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.DecimalFormatSymbols$CacheData loadData(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 186
        // Строковые константы: "latn", "com/ibm/icu/impl/data/icudt66b", "NumberElements/" и еще 4
        // Вызовы методов: com.ibm.icu.text.NumberingSystem.getInstance, com.ibm.icu.text.NumberingSystem.getRadix, com.ibm.icu.text.NumberingSystem.isAlgorithmic, com.ibm.icu.text.NumberingSystem.getDescription, com.ibm.icu.text.NumberingSystem.isValidDigitString и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.DEF_DIGIT_STRINGS_ARRAY, com.ibm.icu.text.DecimalFormatSymbols.SYMBOL_KEYS, com.ibm.icu.text.DecimalFormatSymbols.SYMBOL_DEFAULTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initSpacingInfo(com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.getBeforeSymbols, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.getAfterSymbols
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.currencySpcBeforeSym, com.ibm.icu.text.DecimalFormatSymbols.currencySpcAfterSym
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 262
        // Строковые константы: "?"
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.lang.String.valueOf, java.util.Locale.getDefault, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DecimalFormatSymbols.initSpacingInfo и другие...
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.serialVersionOnStream, com.ibm.icu.text.DecimalFormatSymbols.decimalSeparator, com.ibm.icu.text.DecimalFormatSymbols.monetarySeparator, com.ibm.icu.text.DecimalFormatSymbols.exponential, com.ibm.icu.text.DecimalFormatSymbols.padEscape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.text.DecimalFormatSymbols.actualLocale, com.ibm.icu.text.DecimalFormatSymbols.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.validLocale, com.ibm.icu.text.DecimalFormatSymbols.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String[] access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DecimalFormatSymbols.SYMBOL_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.DecimalFormatSymbols$CacheData access$100(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.loadData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
