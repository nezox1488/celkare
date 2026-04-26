package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateTimePatternGenerator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateTimePatternGenerator implements com.ibm.icu.util.Freezable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final boolean DEBUG = 0;
    private static final java.lang.String[] LAST_RESORT_ALLOWED_HOUR_FORMAT;
    static final java.util.Map LOCALE_TO_ALLOWED_HOUR;
    public static final int ERA = 0;
    public static final int YEAR = 1;
    public static final int QUARTER = 2;
    public static final int MONTH = 3;
    public static final int WEEK_OF_YEAR = 4;
    public static final int WEEK_OF_MONTH = 5;
    public static final int WEEKDAY = 6;
    public static final int DAY = 7;
    public static final int DAY_OF_YEAR = 8;
    public static final int DAY_OF_WEEK_IN_MONTH = 9;
    public static final int DAYPERIOD = 10;
    public static final int HOUR = 11;
    public static final int MINUTE = 12;
    public static final int SECOND = 13;
    public static final int FRACTIONAL_SECOND = 14;
    public static final int ZONE = 15;
    public static final int TYPE_LIMIT = 16;
    private static final com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth APPENDITEM_WIDTH;
    private static final int APPENDITEM_WIDTH_INT;
    private static final com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth[] CLDR_FIELD_WIDTH;
    public static final int MATCH_NO_OPTIONS = 0;
    public static final int MATCH_HOUR_FIELD_LENGTH = 2048;
    public static final int MATCH_MINUTE_FIELD_LENGTH = 4096;
    public static final int MATCH_SECOND_FIELD_LENGTH = 8192;
    public static final int MATCH_ALL_FIELDS_LENGTH = 65535;
    private java.util.TreeMap skeleton2pattern;
    private java.util.TreeMap basePattern_pattern;
    private java.lang.String decimal;
    private java.lang.String dateTimeFormat;
    private java.lang.String[] appendItemFormats;
    private java.lang.String[][] fieldDisplayNames;
    private char defaultHourFormatChar;
    private volatile boolean frozen;
    private transient com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher current;
    private transient com.ibm.icu.text.DateTimePatternGenerator$FormatParser field77;
    private transient com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo _distanceInfo;
    private java.lang.String[] allowedHourFormats;
    private static final int FRACTIONAL_MASK = 16384;
    private static final int SECOND_AND_FRACTIONAL_MASK = 24576;
    private static com.ibm.icu.impl.ICUCache DTPNG_CACHE;
    private static final java.lang.String[] CLDR_FIELD_APPEND;
    private static final java.lang.String[] CLDR_FIELD_NAME;
    private static final java.lang.String[] FIELD_NAME;
    private static final java.lang.String[] CANONICAL_ITEMS;
    private static final java.util.Set CANONICAL_SET;
    private java.util.Set cldrAvailableFormatKeys;
    private static final int DATE_MASK = 1023;
    private static final int TIME_MASK = 64512;
    private static final int DELTA = 16;
    private static final int NUMERIC = 256;
    private static final int NONE = 0;
    private static final int NARROW = -257;
    private static final int SHORTER = -258;
    private static final int SHORT = -259;
    private static final int LONG = -260;
    private static final int EXTRA_FIELD = 65536;
    private static final int MISSING_FIELD = 4096;
    private static final int[][] types;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.DateTimePatternGenerator getEmptyInstance() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.<init>, com.ibm.icu.text.DateTimePatternGenerator.addCanonicalItems, com.ibm.icu.text.DateTimePatternGenerator.fillInMissing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DateTimePatternGenerator() {
        // Байткод инструкций: 57
        // Строковые константы: "?", "{1} {0}"
        // Вызовы методов: java.lang.Object.<init>, java.util.TreeMap.<init>, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.access$100, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.<init>, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.skeleton2pattern, com.ibm.icu.text.DateTimePatternGenerator.basePattern_pattern, com.ibm.icu.text.DateTimePatternGenerator.decimal, com.ibm.icu.text.DateTimePatternGenerator.dateTimeFormat, com.ibm.icu.text.DateTimePatternGenerator.appendItemFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.DateTimePatternGenerator getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateTimePatternGenerator.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DateTimePatternGenerator getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getFrozenInstance, com.ibm.icu.text.DateTimePatternGenerator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DateTimePatternGenerator getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateTimePatternGenerator.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DateTimePatternGenerator getFrozenInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.ULocale.toString, com.ibm.icu.impl.ICUCache.get, com.ibm.icu.text.DateTimePatternGenerator.<init>, com.ibm.icu.text.DateTimePatternGenerator.initData, com.ibm.icu.text.DateTimePatternGenerator.freeze
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.DTPNG_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initData(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$PatternInfo.<init>, com.ibm.icu.text.DateTimePatternGenerator.addCanonicalItems, com.ibm.icu.text.DateTimePatternGenerator.addICUPatterns, com.ibm.icu.text.DateTimePatternGenerator.addCLDRData, com.ibm.icu.text.DateTimePatternGenerator.setDateTimeFromCalendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addICUPatterns(com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateInstance, com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.text.DateTimePatternGenerator.addPattern, com.ibm.icu.text.DateFormat.getTimeInstance, com.ibm.icu.text.DateTimePatternGenerator.consumeShortTimePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getCalendarTypeToUse(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "calendar", "calendar", "gregorian"
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, com.ibm.icu.util.Calendar.getKeywordValuesForLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void consumeShortTimePattern(java.lang.String arg0, com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.hackTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillInMissing() {
        // Байткод инструкций: 65
        // Строковые константы: "{0} ?{2}: {1}?", "F"
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getAppendItemFormat, com.ibm.icu.text.DateTimePatternGenerator.setAppendItemFormat, com.ibm.icu.text.DateTimePatternGenerator.getFieldDisplayName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.WIDE, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.ABBREVIATED, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.NARROW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addCLDRData(com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/", "/appendItems" и еще 3
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.text.DateTimePatternGenerator.getCalendarTypeToUse, com.ibm.icu.text.DateTimePatternGenerator$AppendItemFormatsSink.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDateTimeFromCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstance, com.ibm.icu.util.Calendar.getDateTimePattern, com.ibm.icu.text.DateTimePatternGenerator.setDateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDecimalSymbols(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>, com.ibm.icu.text.DecimalFormatSymbols.getDecimalSeparator, java.lang.String.valueOf, com.ibm.icu.text.DateTimePatternGenerator.setDecimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String[] getAllowedHourFormatsLangCountry(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "_"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.LOCALE_TO_ALLOWED_HOUR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getAllowedHourFormats(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 93
        // Строковые константы: "und", "001"
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.util.ULocale.getCountry, java.lang.String.isEmpty, com.ibm.icu.util.ULocale.addLikelySubtags, com.ibm.icu.text.DateTimePatternGenerator.getAllowedHourFormatsLangCountry и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.defaultHourFormatChar, com.ibm.icu.text.DateTimePatternGenerator.allowedHourFormats, com.ibm.icu.text.DateTimePatternGenerator.LAST_RESORT_ALLOWED_HOUR_FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getDefaultHourFormatChar() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.defaultHourFormatChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setDefaultHourFormatChar(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.defaultHourFormatChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void hackTimes(com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg0, java.lang.String arg1) {
        // Байткод инструкций: 174
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$FormatParser.set, java.lang.StringBuilder.<init>, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.access$1000, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getFilteredPattern(com.ibm.icu.text.DateTimePatternGenerator$FormatParser arg0, java.util.BitSet arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.access$1000, java.util.List.size, java.util.BitSet.get, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getAppendFormatNumber(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.contentEquals
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CLDR_FIELD_APPEND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getAppendFormatNumber(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CLDR_FIELD_APPEND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getCLDRFieldAndWidthNumber(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.access$100, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.access$1100, java.lang.String.concat, com.ibm.icu.impl.UResource$Key.contentEquals
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CLDR_FIELD_NAME, com.ibm.icu.text.DateTimePatternGenerator.CLDR_FIELD_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getBestPattern(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getBestPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBestPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getBestPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getBestPattern(java.lang.String arg0, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg1, int arg2) {
        // Байткод инструкций: 124
        // Строковые константы: ""
        // Числовые константы: 64512
        // Вызовы методов: java.util.EnumSet.noneOf, com.ibm.icu.text.DateTimePatternGenerator.mapSkeletonMetacharacters, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator.getBestRaw, com.ibm.icu.text.DateTimePatternGenerator.adjustFieldTypes и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp, com.ibm.icu.text.DateTimePatternGenerator._distanceInfo, com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo.missingFieldMask, com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo.extraFieldMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String mapSkeletonMetacharacters(java.lang.String arg0, java.util.EnumSet arg1) {
        // Байткод инструкций: 170
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append, java.util.EnumSet.add и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.defaultHourFormatChar, com.ibm.icu.text.DateTimePatternGenerator.allowedHourFormats, com.ibm.icu.text.DateTimePatternGenerator$DTPGflags.SKELETON_USES_CAP_J
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateTimePatternGenerator addPattern(java.lang.String arg0, boolean arg1, com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.addPatternWithSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateTimePatternGenerator addPatternWithSkeleton(java.lang.String arg0, java.lang.String arg1, boolean arg2, com.ibm.icu.text.DateTimePatternGenerator$PatternInfo arg3) {
        // Байткод инструкций: 116
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.<init>, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.getBasePattern, java.util.TreeMap.get и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fp, com.ibm.icu.text.DateTimePatternGenerator.basePattern_pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.skeletonWasSpecified, com.ibm.icu.text.DateTimePatternGenerator$PatternInfo.status, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.toString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSkeletonAllowingDuplicates(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.toString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCanonicalSkeletonAllowingDuplicates(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.toCanonicalString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBaseSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.getBasePattern
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getSkeletons(java.util.Map arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.util.TreeMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.skeleton2pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.pattern, com.ibm.icu.text.DateTimePatternGenerator.CANONICAL_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getBaseSkeletons(java.util.Set arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.HashSet.<init>, java.util.TreeMap.keySet, java.util.Set.addAll
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.basePattern_pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFieldTypes(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.replaceFieldTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFieldTypes(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.<init>, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.set, java.util.EnumSet.noneOf, com.ibm.icu.text.DateTimePatternGenerator.adjustFieldTypes
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.current, com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDateTimeFormat(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.dateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDateTimeFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.dateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecimal(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.decimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDecimal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.decimal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getRedundants(java.util.Collection arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.TreeMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.skeleton2pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.pattern, com.ibm.icu.text.DateTimePatternGenerator.CANONICAL_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAppendItemFormat(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.appendItemFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAppendItemFormat(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.appendItemFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAppendItemName(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.setFieldDisplayName
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.APPENDITEM_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAppendItemName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getFieldDisplayName
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.APPENDITEM_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setFieldDisplayName(int arg0, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.ordinal
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fieldDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFieldDisplayName(int arg0, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth arg1) {
        // Байткод инструкций: 17
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth.ordinal
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fieldDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isSingleField(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.String.charAt, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setAvailableFormat(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.checkFrozen, java.util.Set.add
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.cldrAvailableFormatKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isAvailableFormatSet(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.cldrAvailableFormatKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.DateTimePatternGenerator freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateTimePatternGenerator cloneAsThawed() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.clone
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 61
        // Строковые константы: "Internal Error"
        // Вызовы методов: java.lang.Object.clone, java.util.TreeMap.clone, [Ljava.lang.String;.clone, [[Ljava.lang.String;.clone, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.skeleton2pattern, com.ibm.icu.text.DateTimePatternGenerator.basePattern_pattern, com.ibm.icu.text.DateTimePatternGenerator.appendItemFormats, com.ibm.icu.text.DateTimePatternGenerator.fieldDisplayNames, com.ibm.icu.text.DateTimePatternGenerator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean skeletonsAreSimilar(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.text.DateTimePatternGenerator.getSet, java.util.TreeSet.size, java.util.TreeSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.TreeSet getSet(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "G", "a"
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$FormatParser.set, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.getItems, java.util.TreeSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Attempt to modify frozen objec..."
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.isFrozen, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getBestAppending(com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg0, int arg1, com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo arg2, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg3, java.util.EnumSet arg4, int arg5) {
        // Байткод инструкций: 114
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getBestRaw, com.ibm.icu.text.DateTimePatternGenerator.adjustFieldTypes, java.util.EnumSet.copyOf, java.util.EnumSet.add, com.ibm.icu.text.DateTimePatternGenerator.getTopBitNumber и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo.missingFieldMask, com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.pattern, com.ibm.icu.text.DateTimePatternGenerator$DTPGflags.FIX_FRACTIONAL_SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getAppendName(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "'", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fieldDisplayNames, com.ibm.icu.text.DateTimePatternGenerator.APPENDITEM_WIDTH_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getAppendFormat(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.appendItemFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getTopBitNumber(int arg0) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addCanonicalItems() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$PatternInfo.<init>, java.lang.String.valueOf, com.ibm.icu.text.DateTimePatternGenerator.addPattern
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CANONICAL_ITEMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher getBestRaw(com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg0, int arg1, com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo arg2, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg3) {
        // Байткод инструкций: 76
        // Строковые константы: ""
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.<init>, com.ibm.icu.text.DateTimePatternGenerator$DistanceInfo.<init>, java.util.TreeMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.skeleton2pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.pattern, com.ibm.icu.text.DateTimePatternGenerator$PatternWithSkeletonFlag.skeletonWasSpecified, com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.matcherWithSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String adjustFieldTypes(com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher arg0, com.ibm.icu.text.DateTimePatternGenerator$DateTimeMatcher arg1, java.util.EnumSet arg2, int arg3) {
        // Байткод инструкций: 217
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$FormatParser.set, java.lang.StringBuilder.<init>, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.getItems, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fp, com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.pattern, com.ibm.icu.text.DateTimePatternGenerator$DTPGflags.FIX_FRACTIONAL_SECONDS, com.ibm.icu.text.DateTimePatternGenerator.decimal, com.ibm.icu.text.DateTimePatternGenerator$PatternWithMatcher.matcherWithSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFields(java.lang.String arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "{", "}"
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator$FormatParser.set, java.lang.StringBuilder.<init>, com.ibm.icu.text.DateTimePatternGenerator$FormatParser.getItems, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.fp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String showMask(int arg0) {
        // Байткод инструкций: 43
        // Строковые константы: " | ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.FIELD_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getName(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: ":S", ":N"
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getCanonicalIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.FIELD_NAME, com.ibm.icu.text.DateTimePatternGenerator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getCanonicalIndex(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static char getCanonicalChar(int arg0, char arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Could not find field "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getCLDRFieldAndWidthNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth[] access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CLDR_FIELD_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(com.ibm.icu.text.DateTimePatternGenerator arg0, int arg1, com.ibm.icu.text.DateTimePatternGenerator$DisplayWidth arg2, java.lang.String arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.setFieldDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$400(com.ibm.icu.text.DateTimePatternGenerator arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.isAvailableFormatSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$500(com.ibm.icu.text.DateTimePatternGenerator arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.setAvailableFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String[] access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.LAST_RESORT_ALLOWED_HOUR_FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1400(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getCanonicalIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[][] access$1500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$1600() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateTimePatternGenerator.CANONICAL_ITEMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$1900(int arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getCanonicalChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static java.lang.String access$2200(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.showMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
