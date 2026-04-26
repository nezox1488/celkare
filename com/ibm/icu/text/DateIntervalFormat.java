package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateIntervalFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateIntervalFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static com.ibm.icu.impl.ICUCache LOCAL_PATTERN_CACHE;
    private com.ibm.icu.text.DateIntervalInfo fInfo;
    private com.ibm.icu.text.SimpleDateFormat fDateFormat;
    private com.ibm.icu.util.Calendar fFromCalendar;
    private com.ibm.icu.util.Calendar fToCalendar;
    private java.lang.String fSkeleton;
    private boolean isDateIntervalInfoDefault;
    private transient java.util.Map fIntervalPatterns;
    private java.lang.String fDatePattern;
    private java.lang.String fTimePattern;
    private java.lang.String fDateTimeFormat;

    // ========== МЕТОДЫ ==========

    private DateIntervalFormat() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fSkeleton, com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns, com.ibm.icu.text.DateIntervalFormat.fDatePattern, com.ibm.icu.text.DateIntervalFormat.fTimePattern, com.ibm.icu.text.DateIntervalFormat.fDateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateIntervalFormat(java.lang.String arg0, com.ibm.icu.text.DateIntervalInfo arg1, com.ibm.icu.text.SimpleDateFormat arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.DateIntervalInfo.freeze, com.ibm.icu.text.SimpleDateFormat.getCalendar, com.ibm.icu.util.Calendar.clone, com.ibm.icu.text.DateIntervalFormat.initializePattern
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fSkeleton, com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns, com.ibm.icu.text.DateIntervalFormat.fDatePattern, com.ibm.icu.text.DateIntervalFormat.fTimePattern, com.ibm.icu.text.DateIntervalFormat.fDateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DateIntervalFormat(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, com.ibm.icu.text.SimpleDateFormat arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.DateIntervalInfo.<init>, com.ibm.icu.text.DateIntervalInfo.freeze, com.ibm.icu.text.SimpleDateFormat.getCalendar, com.ibm.icu.util.Calendar.clone и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fSkeleton, com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns, com.ibm.icu.text.DateIntervalFormat.fDatePattern, com.ibm.icu.text.DateIntervalFormat.fTimePattern, com.ibm.icu.text.DateIntervalFormat.fDateTimeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateIntervalFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateIntervalFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getInstance, com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.SimpleDateFormat.<init>, com.ibm.icu.text.DateIntervalFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0, com.ibm.icu.text.DateIntervalInfo arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.DateIntervalFormat.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0, java.util.Locale arg1, com.ibm.icu.text.DateIntervalInfo arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateIntervalFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.DateIntervalFormat getInstance(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, com.ibm.icu.text.DateIntervalInfo arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.clone, com.ibm.icu.text.DateTimePatternGenerator.getInstance, com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.SimpleDateFormat.<init>, com.ibm.icu.text.DateIntervalFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object clone() {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.UFormat.clone, com.ibm.icu.text.SimpleDateFormat.clone, com.ibm.icu.text.DateIntervalInfo.clone, com.ibm.icu.util.Calendar.clone
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat, com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalFormat.fFromCalendar, com.ibm.icu.text.DateIntervalFormat.fToCalendar, com.ibm.icu.text.DateIntervalFormat.fDatePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "Cannot format given Object (", ") as a DateInterval"
        // Вызовы методов: com.ibm.icu.text.DateIntervalFormat.format, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuffer format(com.ibm.icu.util.DateInterval arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.DateIntervalFormat.formatIntervalImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateIntervalFormat$FormattedDateInterval formatToValue(com.ibm.icu.util.DateInterval arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.DateIntervalFormat$FormatOutput.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.DateIntervalFormat.formatIntervalImpl
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat$FormatOutput.firstIndex, com.ibm.icu.text.DateIntervalFormat$SpanField.DATE_INTERVAL_SPAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.lang.StringBuffer formatIntervalImpl(com.ibm.icu.util.DateInterval arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2, com.ibm.icu.text.DateIntervalFormat$FormatOutput arg3, java.util.List arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.DateInterval.getFromDate, com.ibm.icu.util.Calendar.setTimeInMillis, com.ibm.icu.util.DateInterval.getToDate, com.ibm.icu.text.DateIntervalFormat.formatImpl
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fFromCalendar, com.ibm.icu.text.DateIntervalFormat.fToCalendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPatterns(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, com.ibm.icu.util.Output arg2) {
        // Байткод инструкций: 106
        // Вызовы методов: com.ibm.icu.util.Calendar.get, java.util.Map.get, com.ibm.icu.text.DateIntervalInfo$PatternInfo.getSecondPart, com.ibm.icu.text.DateIntervalInfo$PatternInfo.getFirstPart и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER, com.ibm.icu.util.Output.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuffer format(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, java.lang.StringBuffer arg2, java.text.FieldPosition arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DateIntervalFormat.formatImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateIntervalFormat$FormattedDateInterval formatToValue(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.DateIntervalFormat$FormatOutput.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.DateIntervalFormat.formatImpl
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat$FormatOutput.firstIndex, com.ibm.icu.text.DateIntervalFormat$SpanField.DATE_INTERVAL_SPAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.lang.StringBuffer formatImpl(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, java.lang.StringBuffer arg2, java.text.FieldPosition arg3, com.ibm.icu.text.DateIntervalFormat$FormatOutput arg4, java.util.List arg5) {
        // Байткод инструкций: 254
        // Строковые константы: "can not format on two differen..."
        // Вызовы методов: com.ibm.icu.util.Calendar.isEquivalentTo, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.Calendar.get, com.ibm.icu.text.SimpleDateFormat.format, java.util.Map.get и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat, com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void fallbackFormatRange(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, java.lang.StringBuffer arg2, java.lang.StringBuilder arg3, java.text.FieldPosition arg4, com.ibm.icu.text.DateIntervalFormat$FormatOutput arg5, java.util.List arg6) {
        // Байткод инструкций: 67
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.getFallbackIntervalPattern, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, com.ibm.icu.impl.SimpleFormatterImpl$Int64Iterator.step, com.ibm.icu.impl.SimpleFormatterImpl$Int64Iterator.getArgIndex, com.ibm.icu.text.DateIntervalFormat$FormatOutput.register и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final java.lang.StringBuffer fallbackFormat(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, boolean arg2, java.lang.StringBuffer arg3, java.text.FieldPosition arg4, com.ibm.icu.text.DateIntervalFormat$FormatOutput arg5, java.util.List arg6) {
        // Байткод инструкций: 106
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.impl.SimpleFormatterImpl$Int64Iterator.step, com.ibm.icu.impl.SimpleFormatterImpl$Int64Iterator.getArgIndex и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDatePattern, com.ibm.icu.text.DateIntervalFormat.fTimePattern, com.ibm.icu.text.DateIntervalFormat.fDateTimeFormat, com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.StringBuffer fallbackFormat(com.ibm.icu.util.Calendar arg0, com.ibm.icu.util.Calendar arg1, boolean arg2, java.lang.StringBuffer arg3, java.text.FieldPosition arg4, com.ibm.icu.text.DateIntervalFormat$FormatOutput arg5, java.util.List arg6, java.lang.String arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.text.SimpleDateFormat.applyPattern, com.ibm.icu.text.DateIntervalFormat.fallbackFormat
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "parsing is not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateIntervalInfo getDateIntervalInfo() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.clone
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDateIntervalInfo(com.ibm.icu.text.DateIntervalInfo arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.clone, com.ibm.icu.text.DateIntervalInfo.freeze, com.ibm.icu.text.DateIntervalFormat.initializePattern
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalFormat.isDateIntervalInfoDefault, com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.TimeZone getTimeZone() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.getTimeZone, com.ibm.icu.util.TimeZone.clone, com.ibm.icu.util.TimeZone.getDefault
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.TimeZone.clone, com.ibm.icu.text.SimpleDateFormat.setTimeZone, com.ibm.icu.util.Calendar.setTimeZone
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat, com.ibm.icu.text.DateIntervalFormat.fFromCalendar, com.ibm.icu.text.DateIntervalFormat.fToCalendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.text.DateFormat getDateFormat() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.clone
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializePattern(com.ibm.icu.impl.ICUCache arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "+", "+", "+"
        // Вызовы методов: com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.text.SimpleDateFormat.getLocale, java.lang.StringBuilder.<init>, com.ibm.icu.util.ULocale.toString, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fDateFormat, com.ibm.icu.text.DateIntervalFormat.fSkeleton, com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map initializeIntervalPattern(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 289
        // Строковые константы: "yMd", "yMd", "{1} {0}"
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getInstance, com.ibm.icu.text.DateTimePatternGenerator.getSkeleton, java.util.HashMap.<init>, java.lang.String.length, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fSkeleton, com.ibm.icu.text.DateIntervalFormat.fDateTimeFormat, com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getConcatenationPattern(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "calendar/gregorian/DateTimePat..."
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.getType, com.ibm.icu.impl.ICUResourceBundle.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void genFallbackPattern(int arg0, java.lang.String arg1, java.util.Map arg2, com.ibm.icu.text.DateTimePatternGenerator arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.DateIntervalInfo.getDefaultOrder, com.ibm.icu.text.DateIntervalInfo$PatternInfo.<init>, java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getDateTimeSkeleton(java.lang.String arg0, java.lang.StringBuilder arg1, java.lang.StringBuilder arg2, java.lang.StringBuilder arg3, java.lang.StringBuilder arg4) {
        // Байткод инструкций: 236
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean genSeparateDateTimePtn(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2, com.ibm.icu.text.DateTimePatternGenerator arg3) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.DateIntervalInfo.getBestSkeleton, com.ibm.icu.text.DateTimePatternGenerator.getBestPattern, com.ibm.icu.text.DateIntervalFormat.genIntervalPattern и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalFormat$BestMatchInfo.bestMatchSkeleton, com.ibm.icu.text.DateIntervalFormat$BestMatchInfo.bestMatchDistanceInfo, com.ibm.icu.text.DateIntervalFormat.fDatePattern, com.ibm.icu.text.DateIntervalFormat.fTimePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.ibm.icu.text.DateIntervalFormat$SkeletonAndItsBestMatch genIntervalPattern(int arg0, java.lang.String arg1, java.lang.String arg2, int arg3, java.util.Map arg4) {
        // Байткод инструкций: 161
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.getIntervalPattern, com.ibm.icu.text.SimpleDateFormat.isFieldUnitIgnored, com.ibm.icu.text.SimpleDateFormat.toPattern, com.ibm.icu.text.DateIntervalInfo.getDefaultOrder, com.ibm.icu.text.DateIntervalInfo$PatternInfo.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fInfo, com.ibm.icu.text.DateIntervalFormat.fDateFormat, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER, com.ibm.icu.text.DateIntervalFormat$BestMatchInfo.bestMatchSkeleton, com.ibm.icu.text.DateIntervalFormat$BestMatchInfo.bestMatchDistanceInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String adjustFieldWidth(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 213
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.parseSkeleton, java.lang.String.replace, java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void concatSingleDate2TimeInterval(java.lang.String arg0, java.lang.String arg1, int arg2, java.util.Map arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, com.ibm.icu.text.DateIntervalInfo$PatternInfo.getFirstPart, java.lang.StringBuilder.append, com.ibm.icu.text.DateIntervalInfo$PatternInfo.getSecondPart
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean fieldExistsInSkeleton(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.indexOf
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.text.DateIntervalFormat.initializePattern
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.isDateIntervalInfoDefault, com.ibm.icu.text.DateIntervalFormat.LOCAL_PATTERN_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getRawPatterns() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateIntervalFormat.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
