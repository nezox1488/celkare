package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Calendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Calendar implements java.io.Serializable, java.lang.Cloneable, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final int ERA = 0;
    public static final int YEAR = 1;
    public static final int MONTH = 2;
    public static final int WEEK_OF_YEAR = 3;
    public static final int WEEK_OF_MONTH = 4;
    public static final int DATE = 5;
    public static final int DAY_OF_MONTH = 5;
    public static final int DAY_OF_YEAR = 6;
    public static final int DAY_OF_WEEK = 7;
    public static final int DAY_OF_WEEK_IN_MONTH = 8;
    public static final int AM_PM = 9;
    public static final int HOUR = 10;
    public static final int HOUR_OF_DAY = 11;
    public static final int MINUTE = 12;
    public static final int SECOND = 13;
    public static final int MILLISECOND = 14;
    public static final int ZONE_OFFSET = 15;
    public static final int DST_OFFSET = 16;
    public static final int YEAR_WOY = 17;
    public static final int DOW_LOCAL = 18;
    public static final int EXTENDED_YEAR = 19;
    public static final int JULIAN_DAY = 20;
    public static final int MILLISECONDS_IN_DAY = 21;
    public static final int IS_LEAP_MONTH = 22;
    protected static final int BASE_FIELD_COUNT = 23;
    protected static final int MAX_FIELD_COUNT = 32;
    public static final int SUNDAY = 1;
    public static final int MONDAY = 2;
    public static final int TUESDAY = 3;
    public static final int WEDNESDAY = 4;
    public static final int THURSDAY = 5;
    public static final int FRIDAY = 6;
    public static final int SATURDAY = 7;
    public static final int JANUARY = 0;
    public static final int FEBRUARY = 1;
    public static final int MARCH = 2;
    public static final int APRIL = 3;
    public static final int MAY = 4;
    public static final int JUNE = 5;
    public static final int JULY = 6;
    public static final int AUGUST = 7;
    public static final int SEPTEMBER = 8;
    public static final int OCTOBER = 9;
    public static final int NOVEMBER = 10;
    public static final int DECEMBER = 11;
    public static final int UNDECIMBER = 12;
    public static final int AM = 0;
    public static final int PM = 1;
    public static final int WEEKDAY = 0;
    public static final int WEEKEND = 1;
    public static final int WEEKEND_ONSET = 2;
    public static final int WEEKEND_CEASE = 3;
    public static final int WALLTIME_LAST = 0;
    public static final int WALLTIME_FIRST = 1;
    public static final int WALLTIME_NEXT_VALID = 2;
    protected static final int ONE_SECOND = 1000;
    protected static final int ONE_MINUTE = 60000;
    protected static final int ONE_HOUR = 3600000;
    protected static final long ONE_DAY = 86400000;
    protected static final long ONE_WEEK = 604800000;
    protected static final int JAN_1_1_JULIAN_DAY = 1721426;
    protected static final int EPOCH_JULIAN_DAY = 2440588;
    protected static final int MIN_JULIAN = -2130706432;
    protected static final long MIN_MILLIS = -184303902528000000;
    protected static final java.util.Date MIN_DATE;
    protected static final int MAX_JULIAN = 2130706432;
    protected static final long MAX_MILLIS = 183882168921600000;
    protected static final java.util.Date MAX_DATE;
    private static final int MAX_HOURS = 548;
    private transient int[] fields;
    private transient int[] stamp;
    private long time;
    private transient boolean isTimeSet;
    private transient boolean areFieldsSet;
    private transient boolean areAllFieldsSet;
    private transient boolean areFieldsVirtuallySet;
    private boolean lenient;
    private com.ibm.icu.util.TimeZone zone;
    private int firstDayOfWeek;
    private int minimalDaysInFirstWeek;
    private int weekendOnset;
    private int weekendOnsetMillis;
    private int weekendCease;
    private int weekendCeaseMillis;
    private int repeatedWallTime;
    private int skippedWallTime;
    protected static final int UNSET = 0;
    protected static final int INTERNALLY_SET = 1;
    protected static final int MINIMUM_USER_STAMP = 2;
    private transient int nextStamp;
    private static int STAMP_MAX;
    private static final long serialVersionUID = 6222646104888790989;
    private transient int internalSetMask;
    private transient int gregorianYear;
    private transient int gregorianMonth;
    private transient int gregorianDayOfYear;
    private transient int gregorianDayOfMonth;
    private static final com.ibm.icu.impl.ICUCache PATTERN_CACHE;
    private static final java.lang.String[] DEFAULT_PATTERNS;
    private static final char QUOTE = 39;
    private static final int FIELD_DIFF_MAX_INT = 2147483647;
    private static final int[][] LIMITS;
    protected static final int MINIMUM = 0;
    protected static final int GREATEST_MINIMUM = 1;
    protected static final int LEAST_MAXIMUM = 2;
    protected static final int MAXIMUM = 3;
    private static final com.ibm.icu.util.Calendar$WeekDataCache WEEK_DATA_CACHE;
    protected static final int RESOLVE_REMAP = 32;
    static final int[][][] DATE_PRECEDENCE;
    static final int[][][] DOW_PRECEDENCE;
    private static final int[] FIND_ZONE_TRANSITION_TIME_UNITS;
    private static final int[][] GREGORIAN_MONTH_COUNT;
    private static final java.lang.String[] FIELD_NAME;
    private com.ibm.icu.util.ULocale validLocale;
    private com.ibm.icu.util.ULocale actualLocale;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected Calendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Calendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Calendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.Calendar.getRegionForCalendar, com.ibm.icu.util.Calendar.setWeekData, com.ibm.icu.util.Calendar.setCalendarLocale, com.ibm.icu.util.Calendar.initInternal
        // Доступ к полям: com.ibm.icu.util.Calendar.lenient, com.ibm.icu.util.Calendar.repeatedWallTime, com.ibm.icu.util.Calendar.skippedWallTime, com.ibm.icu.util.Calendar.nextStamp, com.ibm.icu.util.Calendar.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setCalendarLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "_", "_", "calendar" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getVariant, java.lang.String.length, com.ibm.icu.util.ULocale.getKeywords, java.lang.StringBuilder.<init>, com.ibm.icu.util.ULocale.getLanguage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recalculateStamp() {
        // Байткод инструкций: 70
        // Доступ к полям: com.ibm.icu.util.Calendar.nextStamp, com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.STAMP_MAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initInternal() {
        // Байткод инструкций: 53
        // Строковые константы: "Invalid fields[]"
        // Числовые константы: 4718695
        // Вызовы методов: com.ibm.icu.util.Calendar.handleCreateFields, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.internalSetMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.Calendar getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar getInstance(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar getInstance(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar getInstance(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getInstanceInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.Calendar getInstanceInternal(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.Calendar.createInstance, com.ibm.icu.util.Calendar.setTimeZone, java.lang.System.currentTimeMillis
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getRegionForCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.util.ULocale.getRegionForSupplementalData, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.CalType getCalendarTypeForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.impl.CalendarUtil.getCalendarType, java.lang.String.toLowerCase, com.ibm.icu.impl.CalType.values, com.ibm.icu.impl.CalType.getId, java.lang.String.equals
        // Доступ к полям: java.util.Locale.ENGLISH, com.ibm.icu.impl.CalType.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.Calendar createInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 149
        // Строковые константы: "Unknown calendar type"
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.Calendar.getCalendarTypeForLocale, com.ibm.icu.impl.CalType.ordinal, com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.Calendar.setFirstDayOfWeek и другие...
        // Доступ к полям: com.ibm.icu.impl.CalType.UNKNOWN, com.ibm.icu.impl.CalType.GREGORIAN, com.ibm.icu.util.Calendar$1.$SwitchMap$com$ibm$icu$impl$CalType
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

    public static final java.lang.String[] getKeywordValuesForLocale(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, boolean arg2) {
        // Байткод инструкций: 93
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "supplementalData", "calendarPreferenceData" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getRegionForSupplementalData, java.util.ArrayList.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getStringArray и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Date getTime() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeInMillis, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.util.Calendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTimeInMillis() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.Calendar.updateTime
        // Доступ к полям: com.ibm.icu.util.Calendar.isTimeSet, com.ibm.icu.util.Calendar.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setTimeInMillis(long arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "millis value greater than uppe...", "millis value less than lower b..."
        // Числовые константы: 183882168921600000, 183882168921600000, -184303902528000000, -184303902528000000
        // Вызовы методов: com.ibm.icu.util.Calendar.isLenient, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.time, com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.areFieldsSet, com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.isTimeSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int get(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.Calendar.complete
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int internalGet(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int internalGet(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void set(int arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.util.Calendar.computeFields, com.ibm.icu.util.Calendar.recalculateStamp
        // Доступ к полям: com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.nextStamp, com.ibm.icu.util.Calendar.STAMP_MAX, com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.Calendar.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.Calendar.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.Calendar.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int gregoYearFromIslamicStart(int arg0) {
        // Байткод инструкций: 67
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getRelatedYear() {
        // Байткод инструкций: 73
        // Вызовы методов: com.ibm.icu.util.Calendar.get, com.ibm.icu.util.Calendar.getType, com.ibm.icu.impl.CalType.values, com.ibm.icu.impl.CalType.getId, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.CalType.GREGORIAN, com.ibm.icu.util.Calendar$1.$SwitchMap$com$ibm$icu$impl$CalType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int firstIslamicStartYearFromGrego(int arg0) {
        // Байткод инструкций: 67
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setRelatedYear(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: com.ibm.icu.util.Calendar.getType, com.ibm.icu.impl.CalType.values, com.ibm.icu.impl.CalType.getId, java.lang.String.equals, com.ibm.icu.impl.CalType.ordinal и другие...
        // Доступ к полям: com.ibm.icu.impl.CalType.GREGORIAN, com.ibm.icu.util.Calendar$1.$SwitchMap$com$ibm$icu$impl$CalType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clear() {
        // Байткод инструкций: 34
        // Доступ к полям: com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.areFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clear(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.Calendar.computeFields
        // Доступ к полям: com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.areFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSet(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void complete() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.util.Calendar.updateTime, com.ibm.icu.util.Calendar.computeFields
        // Доступ к полям: com.ibm.icu.util.Calendar.isTimeSet, com.ibm.icu.util.Calendar.areFieldsSet, com.ibm.icu.util.Calendar.areAllFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.Calendar.isEquivalentTo, com.ibm.icu.util.Calendar.getTimeInMillis, com.ibm.icu.util.Calendar.getTime, java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEquivalentTo(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.Calendar.isLenient, com.ibm.icu.util.Calendar.getFirstDayOfWeek, com.ibm.icu.util.Calendar.getMinimalDaysInFirstWeek, com.ibm.icu.util.Calendar.getTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.util.TimeZone.hashCode
        // Доступ к полям: com.ibm.icu.util.Calendar.lenient, com.ibm.icu.util.Calendar.firstDayOfWeek, com.ibm.icu.util.Calendar.minimalDaysInFirstWeek, com.ibm.icu.util.Calendar.repeatedWallTime, com.ibm.icu.util.Calendar.skippedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long compare(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "is not a Calendar or Date"
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeInMillis, java.util.Date.getTime, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean before(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.Calendar.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean after(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.Calendar.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getActualMaximum(int arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.util.Calendar.clone, com.ibm.icu.util.Calendar.setLenient, com.ibm.icu.util.Calendar.prepareGetActual, com.ibm.icu.util.Calendar.get, com.ibm.icu.util.Calendar.handleGetMonthLength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getActualMinimum(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.Calendar.getMinimum, com.ibm.icu.util.Calendar.getGreatestMinimum, com.ibm.icu.util.Calendar.getActualHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void prepareGetActual(int arg0, boolean arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.util.Calendar.set, com.ibm.icu.util.Calendar.getGreatestMinimum, com.ibm.icu.util.Calendar.get и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.firstDayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getActualHelper(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 77
        // Вызовы методов: com.ibm.icu.util.Calendar.clone, com.ibm.icu.util.Calendar.complete, com.ibm.icu.util.Calendar.setLenient, com.ibm.icu.util.Calendar.prepareGetActual, com.ibm.icu.util.Calendar.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void roll(int arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.Calendar.roll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roll(int arg0, int arg1) {
        // Байткод инструкций: 673
        // Строковые константы: "gregorian", "roc", "coptic" и еще 2
        // Числовые константы: 3600000, 32768, 86400000, 86400000, 86400000 и еще 8
        // Вызовы методов: com.ibm.icu.util.Calendar.complete, com.ibm.icu.util.Calendar.getActualMinimum, com.ibm.icu.util.Calendar.getActualMaximum, com.ibm.icu.util.Calendar.internalGet, com.ibm.icu.util.Calendar.set и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, int arg1) {
        // Байткод инструкций: 272
        // Строковые константы: "gregorian", "roc", "coptic" и еще 3
        // Числовые константы: 604800000, 43200000, 86400000, 3600000, 60000 и еще 2
        // Вызовы методов: com.ibm.icu.util.Calendar.get, com.ibm.icu.util.Calendar.set, com.ibm.icu.util.Calendar.pinField, com.ibm.icu.util.Calendar.getType, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.skippedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.DateFormat getDateTimeFormat(int arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.formatHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateFormat getDateTimeFormat(int arg0, int arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.formatHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.DateFormat handleGetDateFormat(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.handleGetDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.DateFormat handleGetDateFormat(java.lang.String arg0, java.lang.String arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Calendar.handleGetDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.DateFormat handleGetDateFormat(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.handleGetDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.DateFormat handleGetDateFormat(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.util.Calendar$FormatConfiguration.<init>, com.ibm.icu.util.Calendar$FormatConfiguration.access$102, com.ibm.icu.util.Calendar$FormatConfiguration.access$202, com.ibm.icu.text.DateFormatSymbols.<init>, com.ibm.icu.util.Calendar$FormatConfiguration.access$302
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.DateFormat formatHelper(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1, int arg2, int arg3) {
        // Байткод инструкций: 163
        // Строковые константы: "Illegal time style ", "Illegal date style ", "No date or time style specifie..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.Calendar$PatternData.access$600 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.Calendar$PatternData getPatternData(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/", "/DateTimePatterns" и еще 1
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.ICUResourceBundle.findWithFallback и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDateTimePattern(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.ULocale arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar$PatternData.access$600, com.ibm.icu.util.Calendar$PatternData.access$700
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String mergeOverrideStrings(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 43
        // Строковые константы: ";"
        // Вызовы методов: com.ibm.icu.util.Calendar.expandOverride, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String expandOverride(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 79
        // Строковые константы: ";", "="
        // Числовые константы: 65535
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.text.StringCharacterIterator.<init>, java.text.StringCharacterIterator.first, java.lang.StringBuilder.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void pinField(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.util.Calendar.getActualMaximum, com.ibm.icu.util.Calendar.getActualMinimum, com.ibm.icu.util.Calendar.set
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int weekNumber(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.util.Calendar.getFirstDayOfWeek, com.ibm.icu.util.Calendar.getMinimalDaysInFirstWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int weekNumber(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.weekNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fieldDifference(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 202
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeInMillis, java.util.Date.getTime, com.ibm.icu.util.Calendar.setTimeInMillis, com.ibm.icu.util.Calendar.add, java.lang.RuntimeException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTimeZone(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.util.Calendar.zone, com.ibm.icu.util.Calendar.areFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLenient(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.Calendar.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLenient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRepeatedWallTimeOption(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Illegal repeated wall time opt..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.repeatedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRepeatedWallTimeOption() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.repeatedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSkippedWallTimeOption(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Illegal skipped wall time opti..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.skippedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSkippedWallTimeOption() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.skippedWallTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFirstDayOfWeek(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Invalid day of week"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.firstDayOfWeek, com.ibm.icu.util.Calendar.areFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getFirstDayOfWeek() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.firstDayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMinimalDaysInFirstWeek(int arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: com.ibm.icu.util.Calendar.minimalDaysInFirstWeek, com.ibm.icu.util.Calendar.areFieldsSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMinimalDaysInFirstWeek() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.minimalDaysInFirstWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int handleGetLimit(int arg0, int arg1);

    protected int getLimit(int arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.util.Calendar.getMinimalDaysInFirstWeek, com.ibm.icu.util.Calendar.handleGetLimit и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getMinimum(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.getLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getMaximum(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.getLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getGreatestMinimum(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.getLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getLeastMaximum(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.getLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDayOfWeekType(int arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "Invalid day of week"
        // Числовые константы: 86400000
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.weekendOnset, com.ibm.icu.util.Calendar.weekendCease, com.ibm.icu.util.Calendar.weekendOnsetMillis, com.ibm.icu.util.Calendar.weekendCeaseMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWeekendTransition(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Not weekend transition day"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.weekendOnset, com.ibm.icu.util.Calendar.weekendOnsetMillis, com.ibm.icu.util.Calendar.weekendCease, com.ibm.icu.util.Calendar.weekendCeaseMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isWeekend(java.util.Date arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, com.ibm.icu.util.Calendar.isWeekend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWeekend() {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.util.Calendar.get, com.ibm.icu.util.Calendar.getDayOfWeekType, com.ibm.icu.util.Calendar.internalGet, com.ibm.icu.util.Calendar.getWeekendTransition и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.clone, java.lang.System.arraycopy, com.ibm.icu.util.TimeZone.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 143
        // Строковые константы: "[time=", "?", ",areFieldsSet=" и еще 8
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.String.valueOf и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.isTimeSet, com.ibm.icu.util.Calendar.time, com.ibm.icu.util.Calendar.areFieldsSet, com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.lenient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Calendar$WeekData getWeekDataForRegion(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar$WeekDataCache.createInstance
        // Доступ к полям: com.ibm.icu.util.Calendar.WEEK_DATA_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Calendar$WeekData getWeekData() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.Calendar$WeekData.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.firstDayOfWeek, com.ibm.icu.util.Calendar.minimalDaysInFirstWeek, com.ibm.icu.util.Calendar.weekendOnset, com.ibm.icu.util.Calendar.weekendOnsetMillis, com.ibm.icu.util.Calendar.weekendCease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Calendar setWeekData(com.ibm.icu.util.Calendar$WeekData arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.Calendar.setFirstDayOfWeek, com.ibm.icu.util.Calendar.setMinimalDaysInFirstWeek
        // Доступ к полям: com.ibm.icu.util.Calendar$WeekData.firstDayOfWeek, com.ibm.icu.util.Calendar$WeekData.minimalDaysInFirstWeek, com.ibm.icu.util.Calendar$WeekData.weekendOnset, com.ibm.icu.util.Calendar.weekendOnset, com.ibm.icu.util.Calendar$WeekData.weekendOnsetMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.Calendar$WeekData getWeekDataForRegionInternal(java.lang.String arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "001", "com/ibm/icu/impl/data/icudt66b", "supplementalData" и еще 3
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, java.lang.String.equals, com.ibm.icu.util.UResourceBundle.getIntVector, com.ibm.icu.util.Calendar$WeekData.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setWeekData(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.util.Calendar$WeekDataCache.getInstance, com.ibm.icu.util.Calendar.setWeekData
        // Доступ к полям: com.ibm.icu.util.Calendar.WEEK_DATA_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateTime() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.Calendar.computeTime, com.ibm.icu.util.Calendar.isLenient
        // Доступ к полям: com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.areFieldsSet, com.ibm.icu.util.Calendar.isTimeSet, com.ibm.icu.util.Calendar.areFieldsVirtuallySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.Calendar.updateTime, java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: com.ibm.icu.util.Calendar.isTimeSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.util.Calendar.initInternal
        // Доступ к полям: com.ibm.icu.util.Calendar.isTimeSet, com.ibm.icu.util.Calendar.areAllFieldsSet, com.ibm.icu.util.Calendar.areFieldsSet, com.ibm.icu.util.Calendar.areFieldsVirtuallySet, com.ibm.icu.util.Calendar.nextStamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void computeFields() {
        // Байткод инструкций: 163
        // Числовые константы: 86400000, 2440588, 86400000
        // Вызовы методов: com.ibm.icu.util.Calendar.getTimeZone, com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.util.Calendar.floorDivide, com.ibm.icu.util.Calendar.computeGregorianAndDOWFields, com.ibm.icu.util.Calendar.handleComputeFields и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.time, com.ibm.icu.util.Calendar.internalSetMask, com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void computeGregorianAndDOWFields(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.Calendar.computeGregorianFields, com.ibm.icu.util.Calendar.julianDayToDayOfWeek, com.ibm.icu.util.Calendar.getFirstDayOfWeek
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void computeGregorianFields(int arg0) {
        // Байткод инструкций: 147
        // Числовые константы: 1721426, 146097, 36524
        // Вызовы методов: com.ibm.icu.util.Calendar.floorDivide и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.GREGORIAN_MONTH_COUNT, com.ibm.icu.util.Calendar.gregorianYear, com.ibm.icu.util.Calendar.gregorianMonth, com.ibm.icu.util.Calendar.gregorianDayOfMonth, com.ibm.icu.util.Calendar.gregorianDayOfYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void computeWeekFields() {
        // Байткод инструкций: 144
        // Вызовы методов: com.ibm.icu.util.Calendar.getFirstDayOfWeek, com.ibm.icu.util.Calendar.getMinimalDaysInFirstWeek, com.ibm.icu.util.Calendar.handleGetYearLength, com.ibm.icu.util.Calendar.weekNumber и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int resolveFields(int[][][] arg0) {
        // Байткод инструкций: 121
        // Вызовы методов: java.lang.Math.max и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int newestStamp(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getStamp(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int newerField(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void validateFields() {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.Calendar.validateField
        // Доступ к полям: com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validateField(int arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "DAY_OF_WEEK_IN_MONTH cannot be..."
        // Вызовы методов: com.ibm.icu.util.Calendar.handleGetExtendedYear, com.ibm.icu.util.Calendar.internalGet, com.ibm.icu.util.Calendar.handleGetMonthLength, com.ibm.icu.util.Calendar.validateField, com.ibm.icu.util.Calendar.handleGetYearLength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void validateField(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Строковые константы: ", valid range=", ".."
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.Calendar.fieldName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void computeTime() {
        // Байткод инструкций: 183
        // Строковые константы: "The specified wall time does n...", "Could not locate a time zone t..."
        // Вызовы методов: com.ibm.icu.util.Calendar.isLenient, com.ibm.icu.util.Calendar.validateFields, com.ibm.icu.util.Calendar.computeJulianDay, com.ibm.icu.util.Calendar.julianDayToMillis, com.ibm.icu.util.Calendar.newestStamp и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp, com.ibm.icu.util.Calendar.time, com.ibm.icu.util.Calendar.lenient, com.ibm.icu.util.Calendar.skippedWallTime, com.ibm.icu.util.Calendar.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Long getImmediatePreviousZoneTransition(long arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 7200000, 108000000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getPreviousTransition, com.ibm.icu.util.TimeZoneTransition.getTime, java.lang.Long.valueOf, com.ibm.icu.util.Calendar.getPreviousZoneTransitionTime
        // Доступ к полям: com.ibm.icu.util.Calendar.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Long getPreviousZoneTransitionTime(com.ibm.icu.util.TimeZone arg0, long arg1, long arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.util.Calendar.findPreviousZoneTransitionTime
        // Доступ к полям: com.ibm.icu.util.Calendar.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Long findPreviousZoneTransitionTime(com.ibm.icu.util.TimeZone arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 130
        // Вызовы методов: com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.util.Calendar.findPreviousZoneTransitionTime, java.lang.Long.valueOf и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.FIND_ZONE_TRANSITION_TIME_UNITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int computeMillisInDay() {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.Math.max, com.ibm.icu.util.Calendar.internalGet и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long computeMillisInDayLong() {
        // Байткод инструкций: 92
        // Числовые константы: 60, 60, 1000
        // Вызовы методов: java.lang.Math.max, com.ibm.icu.util.Calendar.internalGet и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected int computeZoneOffset(long arg0, int arg1) {
        // Байткод инструкций: 139
        // Числовые константы: 21600000, -21600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffsetFromLocal, com.ibm.icu.util.TimeZone.getOffset, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.zone, com.ibm.icu.util.Calendar.repeatedWallTime, com.ibm.icu.util.Calendar.skippedWallTime, com.ibm.icu.util.Calendar.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int computeZoneOffset(long arg0, long arg1) {
        // Байткод инструкций: 138
        // Числовые константы: 21600000, -21600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffsetFromLocal, com.ibm.icu.util.TimeZone.getOffset, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.zone, com.ibm.icu.util.Calendar.repeatedWallTime, com.ibm.icu.util.Calendar.skippedWallTime, com.ibm.icu.util.Calendar.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int computeJulianDay() {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.util.Calendar.newestStamp, com.ibm.icu.util.Calendar.internalGet, com.ibm.icu.util.Calendar.getFieldResolutionTable, com.ibm.icu.util.Calendar.resolveFields, com.ibm.icu.util.Calendar.handleComputeJulianDay
        // Доступ к полям: com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[][][] getFieldResolutionTable() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.Calendar.DATE_PRECEDENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract int handleComputeMonthStart(int arg0, int arg1, boolean arg2);

    protected abstract int handleGetExtendedYear();

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.Calendar.handleComputeMonthStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.Calendar.handleComputeMonthStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] handleCreateFields() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getDefaultMonthInYear(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDefaultDayInMonth(int arg0, int arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeJulianDay(int arg0) {
        // Байткод инструкций: 219
        // Вызовы методов: com.ibm.icu.util.Calendar.newerField, com.ibm.icu.util.Calendar.internalGet, com.ibm.icu.util.Calendar.handleGetExtendedYear, com.ibm.icu.util.Calendar.internalSet, com.ibm.icu.util.Calendar.getDefaultMonthInYear и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.DOW_PRECEDENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int computeGregorianMonthStart(int arg0, int arg1) {
        // Байткод инструкций: 83
        // Числовые константы: 1721426
        // Вызовы методов: com.ibm.icu.util.Calendar.floorDivide и другие...
        // Доступ к полям: com.ibm.icu.util.Calendar.GREGORIAN_MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.util.Calendar.getGregorianMonth, com.ibm.icu.util.Calendar.internalSet, com.ibm.icu.util.Calendar.getGregorianDayOfMonth, com.ibm.icu.util.Calendar.getGregorianDayOfYear, com.ibm.icu.util.Calendar.getGregorianYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int getGregorianYear() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.gregorianYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getGregorianMonth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.gregorianMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getGregorianDayOfYear() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.gregorianDayOfYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getGregorianDayOfMonth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.gregorianDayOfMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getFieldCount() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.Calendar.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void internalSet(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Subclass cannot set "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.Calendar.fieldName, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.internalSetMask, com.ibm.icu.util.Calendar.fields, com.ibm.icu.util.Calendar.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static final boolean isGregorianLeapYear(int arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static final int gregorianMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.Calendar.isGregorianLeapYear
        // Доступ к полям: com.ibm.icu.util.Calendar.GREGORIAN_MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final int gregorianPreviousMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.Calendar.gregorianMonthLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final long floorDivide(long arg0, long arg1) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected static final int floorDivide(int arg0, int arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final int floorDivide(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final int floorDivide(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 42
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String fieldName(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Field "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.util.Calendar.FIELD_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static final int millisToJulianDay(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 2440588, 86400000
        // Вызовы методов: com.ibm.icu.util.Calendar.floorDivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static final long julianDayToMillis(int arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 2440588, 86400000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected static final int julianDayToDayOfWeek(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final long internalGetTimeInMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Calendar.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "unknown"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean haveDefaultCentury() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.util.Calendar.actualLocale, com.ibm.icu.util.Calendar.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.Calendar.validLocale, com.ibm.icu.util.Calendar.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Calendar.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.impl.ICUCache access$1000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.Calendar.PATTERN_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.Calendar$PatternData access$1100(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.getPatternData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$1200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.Calendar.DEFAULT_PATTERNS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.Calendar$WeekData access$1300(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.Calendar.getWeekDataForRegionInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
