package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class DateFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    protected com.ibm.icu.util.Calendar calendar;
    protected com.ibm.icu.text.NumberFormat numberFormat;
    public static final int ERA_FIELD = 0;
    public static final int YEAR_FIELD = 1;
    public static final int MONTH_FIELD = 2;
    public static final int DATE_FIELD = 3;
    public static final int HOUR_OF_DAY1_FIELD = 4;
    public static final int HOUR_OF_DAY0_FIELD = 5;
    public static final int MINUTE_FIELD = 6;
    public static final int SECOND_FIELD = 7;
    public static final int FRACTIONAL_SECOND_FIELD = 8;
    public static final int MILLISECOND_FIELD = 8;
    public static final int DAY_OF_WEEK_FIELD = 9;
    public static final int DAY_OF_YEAR_FIELD = 10;
    public static final int DAY_OF_WEEK_IN_MONTH_FIELD = 11;
    public static final int WEEK_OF_YEAR_FIELD = 12;
    public static final int WEEK_OF_MONTH_FIELD = 13;
    public static final int AM_PM_FIELD = 14;
    public static final int HOUR1_FIELD = 15;
    public static final int HOUR0_FIELD = 16;
    public static final int TIMEZONE_FIELD = 17;
    public static final int YEAR_WOY_FIELD = 18;
    public static final int DOW_LOCAL_FIELD = 19;
    public static final int EXTENDED_YEAR_FIELD = 20;
    public static final int JULIAN_DAY_FIELD = 21;
    public static final int MILLISECONDS_IN_DAY_FIELD = 22;
    public static final int TIMEZONE_RFC_FIELD = 23;
    public static final int TIMEZONE_GENERIC_FIELD = 24;
    public static final int STANDALONE_DAY_FIELD = 25;
    public static final int STANDALONE_MONTH_FIELD = 26;
    public static final int QUARTER_FIELD = 27;
    public static final int STANDALONE_QUARTER_FIELD = 28;
    public static final int TIMEZONE_SPECIAL_FIELD = 29;
    public static final int YEAR_NAME_FIELD = 30;
    public static final int TIMEZONE_LOCALIZED_GMT_OFFSET_FIELD = 31;
    public static final int TIMEZONE_ISO_FIELD = 32;
    public static final int TIMEZONE_ISO_LOCAL_FIELD = 33;
    static final int RELATED_YEAR = 34;
    public static final int AM_PM_MIDNIGHT_NOON_FIELD = 35;
    public static final int FLEXIBLE_DAY_PERIOD_FIELD = 36;
    public static final int TIME_SEPARATOR = 37;
    public static final int FIELD_COUNT = 38;
    private java.util.EnumSet booleanAttributes;
    private com.ibm.icu.text.DisplayContext capitalizationSetting;
    static final int currentSerialVersion = 1;
    private int serialVersionOnStream;
    private static final long serialVersionUID = 7218322306649953788;
    public static final int NONE = -1;
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    public static final int DEFAULT = 2;
    public static final int RELATIVE = 128;
    public static final int RELATIVE_FULL = 128;
    public static final int RELATIVE_LONG = 129;
    public static final int RELATIVE_MEDIUM = 130;
    public static final int RELATIVE_SHORT = 131;
    public static final int RELATIVE_DEFAULT = 130;
    public static final java.lang.String YEAR = "y";
    public static final java.lang.String QUARTER = "QQQQ";
    public static final java.lang.String ABBR_QUARTER = "QQQ";
    public static final java.lang.String YEAR_QUARTER = "yQQQQ";
    public static final java.lang.String YEAR_ABBR_QUARTER = "yQQQ";
    public static final java.lang.String MONTH = "MMMM";
    public static final java.lang.String ABBR_MONTH = "MMM";
    public static final java.lang.String NUM_MONTH = "M";
    public static final java.lang.String YEAR_MONTH = "yMMMM";
    public static final java.lang.String YEAR_ABBR_MONTH = "yMMM";
    public static final java.lang.String YEAR_NUM_MONTH = "yM";
    public static final java.lang.String DAY = "d";
    public static final java.lang.String YEAR_MONTH_DAY = "yMMMMd";
    public static final java.lang.String YEAR_ABBR_MONTH_DAY = "yMMMd";
    public static final java.lang.String YEAR_NUM_MONTH_DAY = "yMd";
    public static final java.lang.String WEEKDAY = "EEEE";
    public static final java.lang.String ABBR_WEEKDAY = "E";
    public static final java.lang.String YEAR_MONTH_WEEKDAY_DAY = "yMMMMEEEEd";
    public static final java.lang.String YEAR_ABBR_MONTH_WEEKDAY_DAY = "yMMMEd";
    public static final java.lang.String YEAR_NUM_MONTH_WEEKDAY_DAY = "yMEd";
    public static final java.lang.String MONTH_DAY = "MMMMd";
    public static final java.lang.String ABBR_MONTH_DAY = "MMMd";
    public static final java.lang.String NUM_MONTH_DAY = "Md";
    public static final java.lang.String MONTH_WEEKDAY_DAY = "MMMMEEEEd";
    public static final java.lang.String ABBR_MONTH_WEEKDAY_DAY = "MMMEd";
    public static final java.lang.String NUM_MONTH_WEEKDAY_DAY = "MEd";
    public static final java.util.List DATE_SKELETONS;
    public static final java.lang.String HOUR = "j";
    public static final java.lang.String HOUR24 = "H";
    public static final java.lang.String MINUTE = "m";
    public static final java.lang.String HOUR_MINUTE = "jm";
    public static final java.lang.String HOUR24_MINUTE = "Hm";
    public static final java.lang.String SECOND = "s";
    public static final java.lang.String HOUR_MINUTE_SECOND = "jms";
    public static final java.lang.String HOUR24_MINUTE_SECOND = "Hms";
    public static final java.lang.String MINUTE_SECOND = "ms";
    public static final java.util.List TIME_SKELETONS;
    public static final java.lang.String LOCATION_TZ = "VVVV";
    public static final java.lang.String GENERIC_TZ = "vvvv";
    public static final java.lang.String ABBR_GENERIC_TZ = "v";
    public static final java.lang.String SPECIFIC_TZ = "zzzz";
    public static final java.lang.String ABBR_SPECIFIC_TZ = "z";
    public static final java.lang.String ABBR_UTC_TZ = "ZZZZ";
    public static final java.util.List ZONE_SKELETONS;
    public static final java.lang.String STANDALONE_MONTH = "LLLL";
    public static final java.lang.String ABBR_STANDALONE_MONTH = "LLL";
    public static final java.lang.String HOUR_MINUTE_GENERIC_TZ = "jmv";
    public static final java.lang.String HOUR_MINUTE_TZ = "jmz";
    public static final java.lang.String HOUR_GENERIC_TZ = "jv";
    public static final java.lang.String HOUR_TZ = "jz";
    public static final java.lang.String JP_ERA_2019_ROOT = "Reiwa";
    public static final java.lang.String JP_ERA_2019_JA = "??";
    public static final java.lang.String JP_ERA_2019_NARROW = "R";

    // ========== МЕТОДЫ ==========

    public final java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "Cannot format given Object (", ") as a Date"
        // Вызовы методов: com.ibm.icu.text.DateFormat.format, java.lang.Number.longValue, java.util.Date.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public java.lang.StringBuffer format(java.util.Date arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, com.ibm.icu.text.DateFormat.format
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.DateFormat.format, java.lang.StringBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 32
        // Строковые константы: "Unparseable date: "", """
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.DateFormat.parse, java.text.ParsePosition.getIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void parse(java.lang.String arg0, com.ibm.icu.util.Calendar arg1, java.text.ParsePosition arg2);

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.text.ParsePosition.getIndex, com.ibm.icu.util.Calendar.getTimeZone, com.ibm.icu.util.Calendar.clear, com.ibm.icu.text.DateFormat.parse, com.ibm.icu.util.Calendar.getTime
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormat.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(int arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(int arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.get
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(int arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(int arg0, int arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateTimeInstance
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

    public void setCalendar(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.Calendar getCalendar() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNumberFormat(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone, com.ibm.icu.text.DateFormat.fixNumberFormatForDates
        // Доступ к полям: com.ibm.icu.text.DateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fixNumberFormatForDates(com.ibm.icu.text.NumberFormat arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.NumberFormat.setGroupingUsed, com.ibm.icu.text.DecimalFormat.setDecimalSeparatorAlwaysShown, com.ibm.icu.text.NumberFormat.setParseIntegerOnly, com.ibm.icu.text.NumberFormat.setMinimumFractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.setTimeZone
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.TimeZone getTimeZone() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeZone
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLenient(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.Calendar.setLenient, com.ibm.icu.text.DateFormat.setBooleanAttribute
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_ALLOW_NUMERIC, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_ALLOW_WHITESPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLenient() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.Calendar.isLenient, com.ibm.icu.text.DateFormat.getBooleanAttribute
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_ALLOW_NUMERIC, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_ALLOW_WHITESPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCalendarLenient(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.setLenient
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCalendarLenient() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.isLenient
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.DateFormat setBooleanAttribute(com.ibm.icu.text.DateFormat$BooleanAttribute arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.DateFormat$BooleanAttribute.equals, java.util.EnumSet.add, java.util.EnumSet.remove
        // Доступ к полям: com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_PARTIAL_MATCH, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_PARTIAL_LITERAL_MATCH, com.ibm.icu.text.DateFormat.booleanAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBooleanAttribute(com.ibm.icu.text.DateFormat$BooleanAttribute arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.EnumSet.contains
        // Доступ к полям: com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_PARTIAL_MATCH, com.ibm.icu.text.DateFormat$BooleanAttribute.PARSE_PARTIAL_LITERAL_MATCH, com.ibm.icu.text.DateFormat.booleanAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setContext(com.ibm.icu.text.DisplayContext arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DisplayContext.type
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.DateFormat.capitalizationSetting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.DisplayContext getContext(com.ibm.icu.text.DisplayContext$Type arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.DateFormat.capitalizationSetting, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.NumberFormat.hashCode
        // Доступ к полям: com.ibm.icu.text.DateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.Calendar.isEquivalentTo, com.ibm.icu.text.NumberFormat.equals и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar, com.ibm.icu.text.DateFormat.numberFormat, com.ibm.icu.text.DateFormat.capitalizationSetting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.UFormat.clone, com.ibm.icu.util.Calendar.clone, com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.text.DateFormat.calendar, com.ibm.icu.text.DateFormat.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.DateFormat get(int arg0, int arg1, com.ibm.icu.util.ULocale arg2, com.ibm.icu.util.Calendar arg3) {
        // Байткод инструкций: 97
        // Строковые константы: "Illegal time style ", "Illegal date style ", "M/d/yy h:mm a"
        // Вызовы методов: com.ibm.icu.impl.RelativeDateFormat.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.VALID_LOCALE, com.ibm.icu.util.ULocale.ACTUAL_LOCALE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.util.EnumSet.allOf
        // Доступ к полям: com.ibm.icu.text.DateFormat.serialVersionOnStream, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE, com.ibm.icu.text.DateFormat.capitalizationSetting, com.ibm.icu.text.DateFormat.booleanAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DateFormat() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, java.util.EnumSet.allOf
        // Доступ к полям: com.ibm.icu.text.DateFormat.booleanAttributes, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE, com.ibm.icu.text.DateFormat.capitalizationSetting, com.ibm.icu.text.DateFormat.serialVersionOnStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(com.ibm.icu.util.Calendar arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(com.ibm.icu.util.Calendar arg0, int arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1, int arg2, java.util.Locale arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1, int arg2, com.ibm.icu.util.ULocale arg3) {
        // Байткод инструкций: 14
        // Строковые константы: "Calendar must be supplied"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormat.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstance(com.ibm.icu.util.Calendar arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstance(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstance(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateInstance(com.ibm.icu.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.getDateInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.getTimeInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getDateTimeInstance(com.ibm.icu.util.Calendar arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstanceForSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateFormat.getPatternInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstanceForSkeleton(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getPatternInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstanceForSkeleton(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getInstance, com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstanceForSkeleton(com.ibm.icu.util.Calendar arg0, java.lang.String arg1, java.util.Locale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateFormat.getPatternInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getInstanceForSkeleton(com.ibm.icu.util.Calendar arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "calendar"
        // Вызовы методов: com.ibm.icu.util.Calendar.getType, com.ibm.icu.util.ULocale.setKeywordValue, com.ibm.icu.text.DateTimePatternGenerator.getInstance, com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.SimpleDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getPatternInstance(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateFormat.getInstanceForSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getPatternInstance(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateFormat.getInstanceForSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getPatternInstance(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.DateFormat.getInstanceForSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getPatternInstance(com.ibm.icu.util.Calendar arg0, java.lang.String arg1, java.util.Locale arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormat.getInstanceForSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateFormat getPatternInstance(com.ibm.icu.util.Calendar arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateFormat.getInstanceForSkeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
