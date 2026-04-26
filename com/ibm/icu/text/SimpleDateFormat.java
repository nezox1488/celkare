package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SimpleDateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleDateFormat extends com.ibm.icu.text.DateFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4774881970558875024;
    static final int currentSerialVersion = 2;
    static boolean DelayedHebrewMonthCheck;
    private static final int[] CALENDAR_FIELD_TO_LEVEL;
    private static final int[] PATTERN_CHAR_TO_LEVEL;
    private static final boolean[] PATTERN_CHAR_IS_SYNTAX;
    private static final int HEBREW_CAL_CUR_MILLENIUM_START_YEAR = 5000;
    private static final int HEBREW_CAL_CUR_MILLENIUM_END_YEAR = 6000;
    private int serialVersionOnStream;
    private java.lang.String pattern;
    private java.lang.String override;
    private java.util.HashMap numberFormatters;
    private java.util.HashMap overrideMap;
    private com.ibm.icu.text.DateFormatSymbols formatData;
    private transient com.ibm.icu.util.ULocale locale;
    private java.util.Date defaultCenturyStart;
    private transient int defaultCenturyStartYear;
    private transient long defaultCenturyBase;
    private static final int millisPerHour = 3600000;
    private static final int ISOSpecialEra = -32000;
    private static final java.lang.String SUPPRESS_NEGATIVE_PREFIX = "?";
    private transient boolean useFastFormat;
    private volatile com.ibm.icu.text.TimeZoneFormat tzFormat;
    private transient com.ibm.icu.text.BreakIterator capitalizationBrkIter;
    private transient boolean hasMinute;
    private transient boolean hasSecond;
    private transient boolean hasHanYearChar;
    private static com.ibm.icu.util.ULocale cachedDefaultLocale;
    private static java.lang.String cachedDefaultPattern;
    private static final java.lang.String FALLBACKPATTERN = "yy/MM/dd HH:mm";
    private static final int[] PATTERN_CHAR_TO_INDEX;
    private static final int[] PATTERN_INDEX_TO_CALENDAR_FIELD;
    private static final int[] PATTERN_INDEX_TO_DATE_FORMAT_FIELD;
    private static final com.ibm.icu.text.DateFormat$Field[] PATTERN_INDEX_TO_DATE_FORMAT_ATTRIBUTE;
    private static com.ibm.icu.impl.ICUCache PARSED_PATTERN_CACHE;
    private transient java.lang.Object[] patternItems;
    private transient boolean useLocalZeroPaddingNumberFormat;
    private transient char[] decDigits;
    private transient char[] decimalBuf;
    private static final int DECIMAL_BUF_SIZE = 10;
    private static final java.lang.String NUMERIC_FORMAT_CHARS = "ADdFgHhKkmrSsuWwYy";
    private static final java.lang.String NUMERIC_FORMAT_CHARS2 = "ceLMQq";
    static final com.ibm.icu.text.UnicodeSet DATE_PATTERN_TYPE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static int getLevelFromChar(char arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.PATTERN_CHAR_TO_LEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isSyntaxChar(char arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.PATTERN_CHAR_IS_SYNTAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public SimpleDateFormat() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getDefaultPattern, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0, com.ibm.icu.text.DateFormatSymbols arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.clone, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateFormat(java.lang.String arg0, com.ibm.icu.text.DateFormatSymbols arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.clone, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SimpleDateFormat(java.lang.String arg0, com.ibm.icu.text.DateFormatSymbols arg1, com.ibm.icu.util.Calendar arg2, com.ibm.icu.util.ULocale arg3, boolean arg4, java.lang.String arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.clone, com.ibm.icu.util.Calendar.clone, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private SimpleDateFormat(java.lang.String arg0, com.ibm.icu.text.DateFormatSymbols arg1, com.ibm.icu.util.Calendar arg2, com.ibm.icu.text.NumberFormat arg3, com.ibm.icu.util.ULocale arg4, boolean arg5, java.lang.String arg6) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.DateFormat.<init>, com.ibm.icu.text.SimpleDateFormat.initialize
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.serialVersionOnStream, com.ibm.icu.text.SimpleDateFormat.capitalizationBrkIter, com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.SimpleDateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.SimpleDateFormat getInstance(com.ibm.icu.util.Calendar$FormatConfiguration arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.Calendar$FormatConfiguration.getOverrideString, java.lang.String.length, com.ibm.icu.util.Calendar$FormatConfiguration.getPatternString, com.ibm.icu.util.Calendar$FormatConfiguration.getDateFormatSymbols, com.ibm.icu.util.Calendar$FormatConfiguration.getCalendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initialize() {
        // Байткод инструкций: 128
        // Строковые константы: "japanese", "ja", "y=jpanyear"
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormatSymbols.<init>, com.ibm.icu.util.Calendar.getInstance, com.ibm.icu.text.NumberingSystem.getInstance, com.ibm.icu.text.NumberingSystem.getDescription и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.locale, com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.SimpleDateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void initializeTimeZoneFormat(boolean arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.getInstance, com.ibm.icu.text.DecimalFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormatSymbols.getDigitStringsLocal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.tzFormat, com.ibm.icu.text.SimpleDateFormat.locale, com.ibm.icu.text.SimpleDateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.TimeZoneFormat tzFormat() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.initializeTimeZoneFormat
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.tzFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized java.lang.String getDefaultPattern() {
        // Байткод инструкций: 92
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/", "/DateTimePatterns" и еще 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.equals, com.ibm.icu.util.Calendar.getInstance, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.SimpleDateFormat.cachedDefaultLocale, com.ibm.icu.text.SimpleDateFormat.cachedDefaultPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parseAmbiguousDatesAsAfter(java.util.Date arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, com.ibm.icu.util.Calendar.get
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.SimpleDateFormat.defaultCenturyStartYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initializeDefaultCenturyStart(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.Calendar.clone, com.ibm.icu.util.Calendar.setTimeInMillis, com.ibm.icu.util.Calendar.add, com.ibm.icu.util.Calendar.getTime, com.ibm.icu.util.Calendar.get
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.defaultCenturyBase, com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.defaultCenturyStartYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Date getDefaultCenturyStart() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.initializeDefaultCenturyStart
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.defaultCenturyBase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getDefaultCenturyStartYear() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.initializeDefaultCenturyStart
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.defaultCenturyBase, com.ibm.icu.text.SimpleDateFormat.defaultCenturyStartYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set2DigitYearStart(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.parseAmbiguousDatesAsAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date get2DigitYearStart() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getDefaultCenturyStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContext(com.ibm.icu.text.DisplayContext arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.DateFormat.setContext, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.capitalizationBrkIter, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_UI_LIST_OR_MENU, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE, com.ibm.icu.text.SimpleDateFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2, java.util.List arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.util.Calendar.getType, java.lang.String.equals, com.ibm.icu.util.Calendar.getTimeInMillis, com.ibm.icu.util.Calendar.setTimeInMillis, com.ibm.icu.util.Calendar.getTimeZone
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, com.ibm.icu.text.DisplayContext arg1, java.lang.StringBuffer arg2, java.text.FieldPosition arg3, java.util.List arg4) {
        // Байткод инструкций: 112
        // Вызовы методов: java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex, com.ibm.icu.text.SimpleDateFormat.getPatternItems, java.lang.StringBuffer.append, java.lang.StringBuffer.length и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.useFastFormat, com.ibm.icu.text.SimpleDateFormat$PatternItem.type, com.ibm.icu.text.SimpleDateFormat$PatternItem.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getIndexFromChar(char arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.PATTERN_CHAR_TO_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.ibm.icu.text.DateFormat$Field patternCharToDateFormatField(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getIndexFromChar
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.PATTERN_INDEX_TO_DATE_FORMAT_ATTRIBUTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String subFormat(char arg0, int arg1, int arg2, java.text.FieldPosition arg3, com.ibm.icu.text.DateFormatSymbols arg4, com.ibm.icu.util.Calendar arg5) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.subFormat
        // Доступ к полям: com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String subFormat(char arg0, int arg1, int arg2, int arg3, com.ibm.icu.text.DisplayContext arg4, java.text.FieldPosition arg5, com.ibm.icu.util.Calendar arg6) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.text.SimpleDateFormat.subFormat, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void subFormat(java.lang.StringBuffer arg0, char arg1, int arg2, int arg3, int arg4, com.ibm.icu.text.DisplayContext arg5, java.text.FieldPosition arg6, com.ibm.icu.util.Calendar arg7) {
        // Байткод инструкций: 1519
        // Строковые константы: "Illegal pattern character '", "' in "", "chinese" и еще 4
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 8
        // Вызовы методов: java.lang.StringBuffer.length, com.ibm.icu.util.Calendar.getTimeZone, com.ibm.icu.util.Calendar.getTimeInMillis, com.ibm.icu.text.SimpleDateFormat.getIndexFromChar, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.PATTERN_INDEX_TO_CALENDAR_FIELD, com.ibm.icu.text.DateFormatSymbols$CapitalizationContextUsage.OTHER, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.DateFormatSymbols.narrowEras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeAppend(java.lang.String[] arg0, int arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeAppendWithMonthPattern(java.lang.String[] arg0, int arg1, java.lang.StringBuffer arg2, java.lang.String arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.StringBuffer.append, com.ibm.icu.impl.SimpleFormatterImpl.formatRawPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object[] getPatternItems() {
        // Байткод инструкций: 198
        // Вызовы методов: com.ibm.icu.impl.ICUCache.get, java.lang.StringBuilder.<init>, java.util.ArrayList.<init>, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.patternItems, com.ibm.icu.text.SimpleDateFormat.PARSED_PATTERN_CACHE, com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void zeroPaddingNumber(com.ibm.icu.text.NumberFormat arg0, java.lang.StringBuffer arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.fastZeroPaddingNumber, com.ibm.icu.text.NumberFormat.setMinimumIntegerDigits, com.ibm.icu.text.NumberFormat.setMaximumIntegerDigits, java.text.FieldPosition.<init>, com.ibm.icu.text.NumberFormat.format
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.useLocalZeroPaddingNumberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumberFormat(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.DateFormat.setNumberFormat, com.ibm.icu.text.SimpleDateFormat.initLocalZeroPaddingNumberFormat, com.ibm.icu.text.SimpleDateFormat.initializeTimeZoneFormat
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.numberFormatters, com.ibm.icu.text.SimpleDateFormat.overrideMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initLocalZeroPaddingNumberFormat() {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormatSymbols.getDigitStringsLocal, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.DateNumberFormat.getDigits и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.numberFormat, com.ibm.icu.text.SimpleDateFormat.useLocalZeroPaddingNumberFormat, com.ibm.icu.text.SimpleDateFormat.decDigits, com.ibm.icu.text.SimpleDateFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fastZeroPaddingNumber(java.lang.StringBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.StringBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.decimalBuf, com.ibm.icu.text.SimpleDateFormat.decDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String zeroPaddingNumber(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.NumberFormat.setMinimumIntegerDigits, com.ibm.icu.text.NumberFormat.setMaximumIntegerDigits, com.ibm.icu.text.NumberFormat.format
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final boolean isNumeric(char arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "ADdFgHhKkmrSsuWwYy", "ceLMQq"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void parse(java.lang.String arg0, com.ibm.icu.util.Calendar arg1, java.text.ParsePosition arg2) {
        // Байткод инструкций: 832
        // Числовые константы: 60.0, -6.0, 6.0, 86400000, 3600000
        // Вызовы методов: com.ibm.icu.util.Calendar.getType, java.lang.String.equals, com.ibm.icu.util.Calendar.getTimeInMillis, com.ibm.icu.util.Calendar.setTimeInMillis, com.ibm.icu.util.Calendar.getTimeZone и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.DateFormatSymbols.leapMonthPatterns, com.ibm.icu.text.SimpleDateFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int matchLiteral(java.lang.String arg0, int arg1, java.lang.Object[] arg2, int arg3, boolean[] arg4) {
        // Байткод инструкций: 229
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.text.SimpleDateFormat.getBooleanAttribute, com.ibm.icu.text.UnicodeSet.contains и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_ALLOW_WHITESPACE, com.ibm.icu.text.SimpleDateFormat$PatternItem.isNumeric, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_PARTIAL_LITERAL_MATCH, com.ibm.icu.text.SimpleDateFormat$PatternItem.type, com.ibm.icu.text.SimpleDateFormat.DATE_PATTERN_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int matchString(java.lang.String arg0, int arg1, int arg2, java.lang.String[] arg3, com.ibm.icu.util.Calendar arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.matchString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int matchString(java.lang.String arg0, int arg1, int arg2, java.lang.String[] arg3, java.lang.String arg4, com.ibm.icu.util.Calendar arg5) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.SimpleDateFormat.regionMatchesWithOptionalDot, com.ibm.icu.impl.SimpleFormatterImpl.formatRawPattern, com.ibm.icu.util.Calendar.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int regionMatchesWithOptionalDot(java.lang.String arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.String.regionMatches, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int matchQuarterString(java.lang.String arg0, int arg1, int arg2, java.lang.String[] arg3, com.ibm.icu.util.Calendar arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.SimpleDateFormat.regionMatchesWithOptionalDot, com.ibm.icu.util.Calendar.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int matchDayPeriodString(java.lang.String arg0, int arg1, java.lang.String[] arg2, int arg3, com.ibm.icu.util.Output arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.SimpleDateFormat.regionMatchesWithOptionalDot и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriod.VALUES, com.ibm.icu.util.Output.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int subParse(java.lang.String arg0, int arg1, char arg2, int arg3, boolean arg4, boolean arg5, boolean[] arg6, com.ibm.icu.util.Calendar arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.subParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int subParse(java.lang.String arg0, int arg1, char arg2, int arg3, boolean arg4, boolean arg5, boolean[] arg6, com.ibm.icu.util.Calendar arg7, com.ibm.icu.text.MessageFormat arg8, com.ibm.icu.util.Output arg9) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.subParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int subParse(java.lang.String arg0, int arg1, char arg2, int arg3, boolean arg4, boolean arg5, boolean[] arg6, com.ibm.icu.util.Calendar arg7, com.ibm.icu.text.MessageFormat arg8, com.ibm.icu.util.Output arg9, com.ibm.icu.util.Output arg10) {
        // Байткод инструкций: 1668
        // Строковые константы: "chinese", "dangi", "hebr" и еще 6
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.SimpleDateFormat.getIndexFromChar, com.ibm.icu.text.SimpleDateFormat.getNumberFormat, com.ibm.icu.text.MessageFormat.setFormatByArgumentIndex, com.ibm.icu.util.Calendar.getType и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.PATTERN_INDEX_TO_CALENDAR_FIELD, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.eras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean allowNumericFallback(int arg0) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Number parseInt(java.lang.String arg0, java.text.ParsePosition arg1, boolean arg2, com.ibm.icu.text.NumberFormat arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Number parseInt(java.lang.String arg0, int arg1, java.text.ParsePosition arg2, boolean arg3, com.ibm.icu.text.NumberFormat arg4) {
        // Байткод инструкций: 95
        // Строковые константы: "?"
        // Числовые константы: 10.0
        // Вызовы методов: java.text.ParsePosition.getIndex, com.ibm.icu.text.NumberFormat.parse, com.ibm.icu.text.DecimalFormat.getNegativePrefix, com.ibm.icu.text.DecimalFormat.setNegativePrefix, com.ibm.icu.impl.DateNumberFormat.setParsePositiveOnly и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int countDigits(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.isDigit, com.ibm.icu.lang.UCharacter.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String translatePattern(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Unfinished quote in pattern"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.SimpleDateFormat.isSyntaxChar, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toLocalizedPattern() {
        // Байткод инструкций: 9
        // Строковые константы: "GyMdkHmsSEDFwWahKzYeugAZvcLQqV..."
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.translatePattern
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.DateFormatSymbols.localPatternChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 110
        // Строковые константы: "japanese", "ja", "y=jpanyear" и еще 4
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.parsePattern, com.ibm.icu.text.SimpleDateFormat.setLocale, com.ibm.icu.util.Calendar.getType, java.lang.String.equals, com.ibm.icu.util.ULocale.getLanguage и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.patternItems, com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.SimpleDateFormat.locale, com.ibm.icu.text.SimpleDateFormat.override
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyLocalizedPattern(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "GyMdkHmsSEDFwWahKzYeugAZvcLQqV..."
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.translatePattern, com.ibm.icu.text.SimpleDateFormat.setLocale
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.DateFormatSymbols.localPatternChars, com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.DateFormatSymbols getDateFormatSymbols() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.clone
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.formatData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDateFormatSymbols(com.ibm.icu.text.DateFormatSymbols arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.clone
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.formatData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.ibm.icu.text.DateFormatSymbols getSymbols() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.formatData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat getTimeZoneFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.tzFormat, com.ibm.icu.text.TimeZoneFormat.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZoneFormat(com.ibm.icu.text.TimeZoneFormat arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, com.ibm.icu.text.TimeZoneFormat.cloneAsThawed, com.ibm.icu.text.TimeZoneFormat.freeze
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.tzFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.DateFormat.clone, com.ibm.icu.text.DateFormatSymbols.clone
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.formatData, com.ibm.icu.text.SimpleDateFormat.decimalBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.DateFormat.equals, java.lang.String.equals, com.ibm.icu.text.DateFormatSymbols.equals
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.formatData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.initializeDefaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.initializeTimeZoneFormat, java.io.ObjectOutputStream.defaultWriteObject, com.ibm.icu.text.SimpleDateFormat.getContext, com.ibm.icu.text.DisplayContext.value
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.text.SimpleDateFormat.defaultCenturyBase, com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 90
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.lang.System.currentTimeMillis, com.ibm.icu.text.SimpleDateFormat.parseAmbiguousDatesAsAfter, com.ibm.icu.text.SimpleDateFormat.getLocale и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.serialVersionOnStream, com.ibm.icu.text.SimpleDateFormat.defaultCenturyBase, com.ibm.icu.text.SimpleDateFormat.defaultCenturyStart, com.ibm.icu.util.ULocale.VALID_LOCALE, com.ibm.icu.text.SimpleDateFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.text.AttributedCharacterIterator formatToCharacterIterator(java.lang.Object arg0) {
        // Байткод инструкций: 96
        // Строковые константы: "Cannot format given Object as ..."
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, java.lang.Number.longValue, com.ibm.icu.util.Calendar.setTimeInMillis, java.lang.IllegalArgumentException.<init>, java.lang.StringBuffer.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.calendar, com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.util.ULocale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isFieldUnitIgnored(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.isFieldUnitIgnored
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isFieldUnitIgnored(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.SimpleDateFormat.getLevelFromChar, com.ibm.icu.text.SimpleDateFormat.isSyntaxChar и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.CALENDAR_FIELD_TO_LEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.StringBuffer intervalFormatByAlgorithm(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, java.lang.StringBuffer arg2, java.text.FieldPosition arg3) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 387
        // Строковые константы: "can not format on two differen...", " – ", "Illegal pattern character '" и еще 3
        // Вызовы методов: com.ibm.icu.util.Calendar.isEquivalentTo, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.SimpleDateFormat.getPatternItems, com.ibm.icu.text.SimpleDateFormat.diffCalFieldValue, com.ibm.icu.text.SimpleDateFormat.format и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat$PatternItem.type, com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.SimpleDateFormat.useFastFormat, com.ibm.icu.text.SimpleDateFormat$PatternItem.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean diffCalFieldValue(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, java.lang.Object[] arg2, int arg3) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 64
        // Строковые константы: "Illegal pattern character '", "' in ""
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getIndexFromChar, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat$PatternItem.type, com.ibm.icu.text.SimpleDateFormat.pattern, com.ibm.icu.text.SimpleDateFormat.PATTERN_INDEX_TO_CALENDAR_FIELD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lowerLevel(java.lang.Object[] arg0, int arg1, int arg2) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 50
        // Строковые константы: "Illegal pattern character '", "' in ""
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getLevelFromChar, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat$PatternItem.type, com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setNumberFormat(java.lang.String arg0, com.ibm.icu.text.NumberFormat arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "$", "GyMdkHmsSEDFwWahKzYeugAZvcLQqV...", "Illegal field character '" и еще 1
        // Вызовы методов: com.ibm.icu.text.NumberFormat.setGroupingUsed, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.UUID.randomUUID, java.util.UUID.toString и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.numberFormatters, com.ibm.icu.text.SimpleDateFormat.overrideMap, com.ibm.icu.text.SimpleDateFormat.useLocalZeroPaddingNumberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat(char arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Character.valueOf, java.util.HashMap.containsKey, java.util.HashMap.get, java.lang.String.toString
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.overrideMap, com.ibm.icu.text.SimpleDateFormat.numberFormatters, com.ibm.icu.text.SimpleDateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initNumberFormatters(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.text.SimpleDateFormat.processOverrideString
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.numberFormatters, com.ibm.icu.text.SimpleDateFormat.overrideMap, com.ibm.icu.text.SimpleDateFormat.override
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processOverrideString(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 125
        // Строковые константы: ";", "=", "@numbers="
        // Вызовы методов: java.lang.String.length, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.charAt, java.lang.Character.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.overrideMap, com.ibm.icu.text.SimpleDateFormat.useLocalZeroPaddingNumberFormat, com.ibm.icu.text.SimpleDateFormat.numberFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parsePattern() {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.SimpleDateFormat.hasMinute, com.ibm.icu.text.SimpleDateFormat.hasSecond, com.ibm.icu.text.SimpleDateFormat.hasHanYearChar, com.ibm.icu.text.SimpleDateFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$000(char arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.isNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
