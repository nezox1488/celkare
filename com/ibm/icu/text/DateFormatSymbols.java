package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateFormatSymbols.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateFormatSymbols implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int FORMAT = 0;
    public static final int STANDALONE = 1;
    public static final int NUMERIC = 2;
    public static final int DT_CONTEXT_COUNT = 3;
    public static final int ABBREVIATED = 0;
    public static final int WIDE = 1;
    public static final int NARROW = 2;
    public static final int SHORT = 3;
    public static final int DT_WIDTH_COUNT = 4;
    static final int DT_LEAP_MONTH_PATTERN_FORMAT_WIDE = 0;
    static final int DT_LEAP_MONTH_PATTERN_FORMAT_ABBREV = 1;
    static final int DT_LEAP_MONTH_PATTERN_FORMAT_NARROW = 2;
    static final int DT_LEAP_MONTH_PATTERN_STANDALONE_WIDE = 3;
    static final int DT_LEAP_MONTH_PATTERN_STANDALONE_ABBREV = 4;
    static final int DT_LEAP_MONTH_PATTERN_STANDALONE_NARROW = 5;
    static final int DT_LEAP_MONTH_PATTERN_NUMERIC = 6;
    static final int DT_MONTH_PATTERN_COUNT = 7;
    static final java.lang.String DEFAULT_TIME_SEPARATOR = ":";
    static final java.lang.String ALTERNATE_TIME_SEPARATOR = ".";
    java.lang.String[] eras;
    java.lang.String[] eraNames;
    java.lang.String[] narrowEras;
    java.lang.String[] months;
    java.lang.String[] shortMonths;
    java.lang.String[] narrowMonths;
    java.lang.String[] standaloneMonths;
    java.lang.String[] standaloneShortMonths;
    java.lang.String[] standaloneNarrowMonths;
    java.lang.String[] weekdays;
    java.lang.String[] shortWeekdays;
    java.lang.String[] shorterWeekdays;
    java.lang.String[] narrowWeekdays;
    java.lang.String[] standaloneWeekdays;
    java.lang.String[] standaloneShortWeekdays;
    java.lang.String[] standaloneShorterWeekdays;
    java.lang.String[] standaloneNarrowWeekdays;
    java.lang.String[] ampms;
    java.lang.String[] ampmsNarrow;
    private java.lang.String timeSeparator;
    java.lang.String[] shortQuarters;
    java.lang.String[] quarters;
    java.lang.String[] standaloneShortQuarters;
    java.lang.String[] standaloneQuarters;
    java.lang.String[] leapMonthPatterns;
    java.lang.String[] shortYearNames;
    java.lang.String[] shortZodiacNames;
    private java.lang.String[][] zoneStrings;
    static final java.lang.String patternChars = "GyMdkHmsSEDFwWahKzYeugAZvcLQqVUOXxrbB";
    java.lang.String localPatternChars;
    java.lang.String[] abbreviatedDayPeriods;
    java.lang.String[] wideDayPeriods;
    java.lang.String[] narrowDayPeriods;
    java.lang.String[] standaloneAbbreviatedDayPeriods;
    java.lang.String[] standaloneWideDayPeriods;
    java.lang.String[] standaloneNarrowDayPeriods;
    private static final long serialVersionUID = -5987973545549424702;
    private static final java.lang.String[][] CALENDAR_CLASSES;
    private static final java.util.Map contextUsageTypeMap;
    java.util.Map capitalization;
    static final int millisPerHour = 3600000;
    private static com.ibm.icu.impl.CacheBase DFSCACHE;
    private static final java.lang.String[] LEAP_MONTH_PATTERNS_PATHS;
    private static final java.lang.String[] DAY_PERIOD_KEYS;
    private com.ibm.icu.util.ULocale requestedLocale;
    private com.ibm.icu.util.ULocale validLocale;
    private com.ibm.icu.util.ULocale actualLocale;

    // ========== МЕТОДЫ ==========

    public DateFormatSymbols() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormatSymbols.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 117
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.CalendarUtil.getCalendarType, com.ibm.icu.text.DateFormatSymbols.initializeData и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.DateFormatSymbols getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DateFormatSymbols getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.DateFormatSymbols getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.<init>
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

    public java.lang.String[] getEras() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEras(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getEraNames() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eraNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEraNames(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eraNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getNarrowEras() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.narrowEras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNarrowEras(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.narrowEras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getMonths() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.months
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getMonths(int arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Bad context or width argument"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormatSymbols.duplicate и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths, com.ibm.icu.text.DateFormatSymbols.narrowMonths, com.ibm.icu.text.DateFormatSymbols.standaloneMonths, com.ibm.icu.text.DateFormatSymbols.standaloneShortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMonths(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.months
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMonths(java.lang.String[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths, com.ibm.icu.text.DateFormatSymbols.narrowMonths, com.ibm.icu.text.DateFormatSymbols.standaloneMonths, com.ibm.icu.text.DateFormatSymbols.standaloneShortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getShortMonths() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShortMonths(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getWeekdays() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.weekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getWeekdays(int arg0, int arg1) {
        // Байткод инструкций: 79
        // Строковые константы: "Bad context or width argument"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormatSymbols.duplicate и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.weekdays, com.ibm.icu.text.DateFormatSymbols.shortWeekdays, com.ibm.icu.text.DateFormatSymbols.shorterWeekdays, com.ibm.icu.text.DateFormatSymbols.narrowWeekdays, com.ibm.icu.text.DateFormatSymbols.standaloneWeekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWeekdays(java.lang.String[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.weekdays, com.ibm.icu.text.DateFormatSymbols.shortWeekdays, com.ibm.icu.text.DateFormatSymbols.shorterWeekdays, com.ibm.icu.text.DateFormatSymbols.narrowWeekdays, com.ibm.icu.text.DateFormatSymbols.standaloneWeekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWeekdays(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.weekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getShortWeekdays() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortWeekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShortWeekdays(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortWeekdays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getQuarters(int arg0, int arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "Bad context or width argument"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormatSymbols.duplicate и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.quarters, com.ibm.icu.text.DateFormatSymbols.shortQuarters, com.ibm.icu.text.DateFormatSymbols.standaloneQuarters, com.ibm.icu.text.DateFormatSymbols.standaloneShortQuarters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setQuarters(java.lang.String[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.quarters, com.ibm.icu.text.DateFormatSymbols.shortQuarters, com.ibm.icu.text.DateFormatSymbols.standaloneQuarters, com.ibm.icu.text.DateFormatSymbols.standaloneShortQuarters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getYearNames(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortYearNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setYearNames(java.lang.String[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortYearNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getZodiacNames(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortZodiacNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setZodiacNames(java.lang.String[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.shortZodiacNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLeapMonthPattern(int arg0, int arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "Bad context or width argument"
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.leapMonthPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLeapMonthPattern(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.leapMonthPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getAmPmStrings() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.ampms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAmPmStrings(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.ampms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTimeSeparatorString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.timeSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeSeparatorString(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.timeSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[][] getZoneStrings() {
        // Байткод инструкций: 88
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate, com.ibm.icu.util.TimeZone.getAvailableIDs, com.ibm.icu.text.TimeZoneNames.getInstance, com.ibm.icu.text.TimeZoneNames.loadAllDisplayNames, java.lang.System.currentTimeMillis и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.zoneStrings, com.ibm.icu.text.DateFormatSymbols.validLocale, com.ibm.icu.text.TimeZoneNames$NameType.LONG_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.LONG_DAYLIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setZoneStrings(java.lang.String[][] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.zoneStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLocalPatternChars() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.localPatternChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLocalPatternChars(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.localPatternChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.toString, java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.requestedLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 202
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.impl.Utility.arrayEquals, com.ibm.icu.text.DateFormatSymbols.arrayOfArrayEquals, com.ibm.icu.util.ULocale.getDisplayName, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void initializeData(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "numbers"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.ULocale.getBaseName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.util.ULocale.getKeywordValue
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.DFSCACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initializeData(com.ibm.icu.text.DateFormatSymbols arg0) {
        // Байткод инструкций: 157
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DateFormatSymbols(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.ICUResourceBundle arg1, java.lang.String arg2) {
        // Байткод инструкций: 117
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DateFormatSymbols.initializeData и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void initializeData(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.ICUResourceBundle arg1, java.lang.String arg2) {
        // Байткод инструкций: 666
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/", "gregorian" и еще 57
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.nextCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.arrays, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.maps, com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final boolean arrayOfArrayEquals(java.lang.Object[][] arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String[] loadDayPeriodStrings(java.util.Map arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.DAY_PERIOD_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.String[] duplicate(java.lang.String[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: [Ljava.lang.String;.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.String[][] duplicate(java.lang.String[][] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DateFormatSymbols(com.ibm.icu.util.Calendar arg0, java.util.Locale arg1) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.getType, com.ibm.icu.text.DateFormatSymbols.initializeData и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 117
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.Calendar.getType, com.ibm.icu.text.DateFormatSymbols.initializeData и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(java.lang.Class arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(java.lang.Class arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 171
        // Строковые константы: "Calendar", ""
        // Вызовы методов: java.lang.Object.<init>, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(java.util.ResourceBundle arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateFormatSymbols(java.util.ResourceBundle arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.CalendarUtil.getCalendarType, com.ibm.icu.text.DateFormatSymbols.initializeData и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.eras, com.ibm.icu.text.DateFormatSymbols.eraNames, com.ibm.icu.text.DateFormatSymbols.narrowEras, com.ibm.icu.text.DateFormatSymbols.months, com.ibm.icu.text.DateFormatSymbols.shortMonths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.ResourceBundle getDateFormatBundle(java.lang.Class arg0, java.util.Locale arg1) throws java.util.MissingResourceException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ResourceBundle getDateFormatBundle(java.lang.Class arg0, com.ibm.icu.util.ULocale arg1) throws java.util.MissingResourceException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ResourceBundle getDateFormatBundle(com.ibm.icu.util.Calendar arg0, java.util.Locale arg1) throws java.util.MissingResourceException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ResourceBundle getDateFormatBundle(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1) throws java.util.MissingResourceException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.text.DateFormatSymbols.actualLocale, com.ibm.icu.text.DateFormatSymbols.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols.validLocale, com.ibm.icu.text.DateFormatSymbols.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DateFormatSymbols(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.ICUResourceBundle arg1, java.lang.String arg2, com.ibm.icu.text.DateFormatSymbols$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormatSymbols.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
