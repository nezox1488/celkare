package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TimeZoneFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeZoneFormat extends com.ibm.icu.text.UFormat implements com.ibm.icu.util.Freezable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2281246852693575022;
    private static final int ISO_Z_STYLE_FLAG = 128;
    private static final int ISO_LOCAL_STYLE_FLAG = 256;
    private com.ibm.icu.util.ULocale _locale;
    private com.ibm.icu.text.TimeZoneNames _tznames;
    private java.lang.String _gmtPattern;
    private java.lang.String[] _gmtOffsetPatterns;
    private java.lang.String[] _gmtOffsetDigits;
    private java.lang.String _gmtZeroFormat;
    private boolean _parseAllStyles;
    private boolean _parseTZDBNames;
    private volatile transient com.ibm.icu.impl.TimeZoneGenericNames _gnames;
    private transient java.lang.String _gmtPatternPrefix;
    private transient java.lang.String _gmtPatternSuffix;
    private transient java.lang.Object[][] _gmtOffsetPatternItems;
    private transient boolean _abuttingOffsetHoursAndMinutes;
    private transient java.lang.String _region;
    private volatile transient boolean _frozen;
    private volatile transient com.ibm.icu.text.TimeZoneNames _tzdbNames;
    private static final java.lang.String TZID_GMT = "Etc/GMT";
    private static final java.lang.String[] ALT_GMT_STRINGS;
    private static final java.lang.String DEFAULT_GMT_PATTERN = "GMT{0}";
    private static final java.lang.String DEFAULT_GMT_ZERO = "GMT";
    private static final java.lang.String[] DEFAULT_GMT_DIGITS;
    private static final char DEFAULT_GMT_OFFSET_SEP = 58;
    private static final java.lang.String ASCII_DIGITS = "0123456789";
    private static final java.lang.String ISO8601_UTC = "Z";
    private static final java.lang.String UNKNOWN_ZONE_ID = "Etc/Unknown";
    private static final java.lang.String UNKNOWN_SHORT_ZONE_ID = "unk";
    private static final java.lang.String UNKNOWN_LOCATION = "Unknown";
    private static final com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType[] PARSE_GMT_OFFSET_TYPES;
    private static final int MILLIS_PER_HOUR = 3600000;
    private static final int MILLIS_PER_MINUTE = 60000;
    private static final int MILLIS_PER_SECOND = 1000;
    private static final int MAX_OFFSET = 86400000;
    private static final int MAX_OFFSET_HOUR = 23;
    private static final int MAX_OFFSET_MINUTE = 59;
    private static final int MAX_OFFSET_SECOND = 59;
    private static final int UNKNOWN_OFFSET = 2147483647;
    private static com.ibm.icu.text.TimeZoneFormat$TimeZoneFormatCache _tzfCache;
    private static final java.util.EnumSet ALL_SIMPLE_NAME_TYPES;
    private static final java.util.EnumSet ALL_GENERIC_NAME_TYPES;
    private static volatile com.ibm.icu.impl.TextTrieMap ZONE_ID_TRIE;
    private static volatile com.ibm.icu.impl.TextTrieMap SHORT_ZONE_ID_TRIE;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected TimeZoneFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 165
        // Строковые константы: "GMT", "com/ibm/icu/impl/data/icudt66b...", "zoneStrings/gmtFormat" и еще 4
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.TimeZoneNames.getInstance, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback, com.ibm.icu.text.TimeZoneFormat.initGMTPattern и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._locale, com.ibm.icu.text.TimeZoneFormat._tznames, com.ibm.icu.text.TimeZoneFormat._gmtZeroFormat, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_H, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_HM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.TimeZoneFormat getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "locale is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.text.TimeZoneFormat$TimeZoneFormatCache.getInstance
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._tzfCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.TimeZoneFormat getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.TimeZoneFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneNames getTimeZoneNames() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._tznames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.TimeZoneGenericNames getTimeZoneGenericNames() {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.getInstance
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gnames, com.ibm.icu.text.TimeZoneFormat._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.TimeZoneNames getTZDBTimeZoneNames() {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.impl.TZDBTimeZoneNames.<init>
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._tzdbNames, com.ibm.icu.text.TimeZoneFormat._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setTimeZoneNames(com.ibm.icu.text.TimeZoneNames arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Attempt to modify frozen objec..."
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.TimeZoneGenericNames.<init>
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._tznames, com.ibm.icu.text.TimeZoneFormat._locale, com.ibm.icu.text.TimeZoneFormat._gnames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getGMTPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setGMTPattern(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify frozen objec..."
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.TimeZoneFormat.initGMTPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getGMTOffsetPattern(com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.ordinal
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setGMTOffsetPattern(com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Attempt to modify frozen objec...", "Null GMT offset pattern"
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, java.lang.UnsupportedOperationException.<init>, java.lang.NullPointerException.<init>, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.access$200, com.ibm.icu.text.TimeZoneFormat.parseOffsetPattern
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatterns, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatternItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getGMTOffsetDigits() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setGMTOffsetDigits(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Attempt to modify frozen objec...", "Null GMT offset digits", "Length of digits must be 10"
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, java.lang.UnsupportedOperationException.<init>, java.lang.NullPointerException.<init>, com.ibm.icu.text.TimeZoneFormat.toCodePoints, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getGMTZeroFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtZeroFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setGMTZeroFormat(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Attempt to modify frozen objec...", "Null GMT zero format", "Empty GMT zero format"
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.isFrozen, java.lang.UnsupportedOperationException.<init>, java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtZeroFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat setDefaultParseOptions(java.util.EnumSet arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.EnumSet.contains
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$ParseOption.ALL_STYLES, com.ibm.icu.text.TimeZoneFormat._parseAllStyles, com.ibm.icu.text.TimeZoneFormat$ParseOption.TZ_DATABASE_ABBREVIATIONS, com.ibm.icu.text.TimeZoneFormat._parseTZDBNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.EnumSet getDefaultParseOptions() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.EnumSet.of, java.util.EnumSet.noneOf
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._parseAllStyles, com.ibm.icu.text.TimeZoneFormat._parseTZDBNames, com.ibm.icu.text.TimeZoneFormat$ParseOption.ALL_STYLES, com.ibm.icu.text.TimeZoneFormat$ParseOption.TZ_DATABASE_ABBREVIATIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String formatOffsetISO8601Basic(int arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.formatOffsetISO8601
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String formatOffsetISO8601Extended(int arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.formatOffsetISO8601
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatOffsetLocalizedGMT(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.formatOffsetLocalizedGMT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatOffsetShortLocalizedGMT(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.formatOffsetLocalizedGMT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String format(com.ibm.icu.text.TimeZoneFormat$Style arg0, com.ibm.icu.util.TimeZone arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(com.ibm.icu.text.TimeZoneFormat$Style arg0, com.ibm.icu.util.TimeZone arg1, long arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 257
        // Строковые константы: "unk"
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat$Style.ordinal, com.ibm.icu.text.TimeZoneFormat.getTimeZoneGenericNames, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.impl.TimeZoneGenericNames.getGenericLocationName, com.ibm.icu.impl.TimeZoneGenericNames.getDisplayName и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN, com.ibm.icu.util.Output.value, com.ibm.icu.text.TimeZoneFormat$1.$SwitchMap$com$ibm$icu$text$TimeZoneFormat$Style, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LONG, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int parseOffsetISO8601(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parseOffsetISO8601
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseOffsetLocalizedGMT(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parseOffsetLocalizedGMT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseOffsetShortLocalizedGMT(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parseOffsetLocalizedGMT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.TimeZone parse(com.ibm.icu.text.TimeZoneFormat$Style arg0, java.lang.String arg1, java.text.ParsePosition arg2, java.util.EnumSet arg3, com.ibm.icu.util.Output arg4) {
        // Байткод инструкций: 1104
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 4
        // Вызовы методов: com.ibm.icu.util.Output.<init>, java.text.ParsePosition.getIndex, java.lang.String.length, java.text.ParsePosition.<init>, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN, com.ibm.icu.util.Output.value, com.ibm.icu.text.TimeZoneFormat$Style.SPECIFIC_LONG, com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_LONG, com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_LOCATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone parse(com.ibm.icu.text.TimeZoneFormat$Style arg0, java.lang.String arg1, java.text.ParsePosition arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.TimeZone parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.EnumSet.of, com.ibm.icu.text.TimeZoneFormat.parse
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_LOCATION, com.ibm.icu.text.TimeZoneFormat$ParseOption.ALL_STYLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.TimeZone parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 40
        // Строковые константы: "Unparseable time zone: "", """
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.TimeZoneFormat.parse, java.text.ParsePosition.getErrorIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "Cannot format given Object (", ") as a time zone"
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.Calendar.getTimeZone, com.ibm.icu.util.Calendar.getTimeInMillis, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled, com.ibm.icu.text.DateFormat$Field.TIME_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.AttributedCharacterIterator formatToCharacterIterator(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuffer.<init>, java.text.FieldPosition.<init>, com.ibm.icu.text.TimeZoneFormat.format, java.lang.StringBuffer.toString, java.text.AttributedString.<init>
        // Доступ к полям: com.ibm.icu.text.DateFormat$Field.TIME_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatOffsetLocalizedGMT(int arg0, boolean arg1) {
        // Байткод инструкций: 203
        // Строковые константы: "Offset out of range :"
        // Числовые константы: 3600000, 3600000, 60000, 60000
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.ordinal и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtZeroFormat, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatternItems, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_HMS, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_HM, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatOffsetISO8601(int arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 227
        // Строковые константы: "Z", "Offset out of range :"
        // Числовые константы: 60000, 86400000, 3600000, 3600000, 60000 и еще 1
        // Вызовы методов: java.lang.Character.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$OffsetFields.H, com.ibm.icu.text.TimeZoneFormat$OffsetFields.HM, com.ibm.icu.text.TimeZoneFormat$OffsetFields.HMS, com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatSpecific(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1, com.ibm.icu.text.TimeZoneNames$NameType arg2, long arg3, com.ibm.icu.util.Output arg4) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.Date.<init>, com.ibm.icu.util.TimeZone.inDaylightTime, com.ibm.icu.text.TimeZoneFormat.getTimeZoneNames, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled, com.ibm.icu.text.TimeZoneNames$NameType.LONG_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.LONG_DAYLIGHT, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_DAYLIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatExemplarLocation(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Etc/Unknown", "Unknown"
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.getTimeZoneNames, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.text.TimeZoneNames.getExemplarLocationName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getTimeZoneID(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Invalid mzID: "
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.TimeZoneFormat.getTargetRegion, com.ibm.icu.text.TimeZoneNames.getReferenceZoneID, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled, com.ibm.icu.text.TimeZoneFormat._tznames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.lang.String getTargetRegion() {
        // Байткод инструкций: 31
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.util.ULocale.getCountry, java.lang.String.length, com.ibm.icu.util.ULocale.addLikelySubtags
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._region, com.ibm.icu.text.TimeZoneFormat._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.TimeZoneFormat$TimeType getTimeType(com.ibm.icu.text.TimeZoneNames$NameType arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames$NameType.ordinal
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$1.$SwitchMap$com$ibm$icu$text$TimeZoneNames$NameType, com.ibm.icu.text.TimeZoneFormat$TimeType.STANDARD, com.ibm.icu.text.TimeZoneFormat$TimeType.DAYLIGHT, com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initGMTPattern(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "{0}", "Bad localized GMT pattern: "
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtPattern, com.ibm.icu.text.TimeZoneFormat._gmtPatternPrefix, com.ibm.icu.text.TimeZoneFormat._gmtPatternSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String unquote(java.lang.String arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initGMTOffsetPatterns(java.lang.String[] arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "Insufficient number of element..."
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.values, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.ordinal, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.access$200, com.ibm.icu.text.TimeZoneFormat.parseOffsetPattern и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatterns, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatternItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkAbuttingHoursAndMinutes() {
        // Байткод инструкций: 69
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat$GMTOffsetField.getType и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._abuttingOffsetHoursAndMinutes, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatternItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object[] parseOffsetPattern(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 239
        // Строковые константы: "Bad localized GMT offset patte..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.ArrayList.<init>, java.lang.String.length, java.util.BitSet.<init>, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String expandOffsetPattern(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "mm", "Bad time zone hour pattern dat...", ":" и еще 2
        // Вызовы методов: java.lang.String.indexOf, java.lang.RuntimeException.<init>, java.lang.String.substring, java.lang.String.lastIndexOf, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String truncateOffsetPattern(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "mm", "Bad time zone hour pattern dat...", "HH" и еще 2
        // Вызовы методов: java.lang.String.indexOf, java.lang.RuntimeException.<init>, java.lang.String.substring, java.lang.String.lastIndexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendOffsetDigits(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled, com.ibm.icu.text.TimeZoneFormat._gmtOffsetDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.util.TimeZone getTimeZoneForOffset(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Etc/GMT"
        // Вызовы методов: com.ibm.icu.util.TimeZone.getTimeZone, com.ibm.icu.impl.ZoneMeta.getCustomTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int parseOffsetLocalizedGMT(java.lang.String arg0, java.text.ParsePosition arg1, boolean arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 136
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.Boolean.valueOf, com.ibm.icu.text.TimeZoneFormat.parseOffsetLocalizedGMTPattern, java.text.ParsePosition.setIndex, com.ibm.icu.text.TimeZoneFormat.parseOffsetDefaultLocalizedGMT и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.text.TimeZoneFormat._gmtZeroFormat, com.ibm.icu.text.TimeZoneFormat.ALT_GMT_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseOffsetLocalizedGMTPattern(java.lang.String arg0, int arg1, boolean arg2, int[] arg3) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches, com.ibm.icu.text.TimeZoneFormat.parseOffsetFields и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtPatternPrefix, com.ibm.icu.text.TimeZoneFormat._gmtPatternSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseOffsetFields(java.lang.String arg0, int arg1, boolean arg2, int[] arg3) {
        // Байткод инструкций: 217
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.ordinal, java.lang.AssertionError.<init>, com.ibm.icu.text.TimeZoneFormat.parseOffsetFieldsWithPattern, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.access$300 и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.PARSE_GMT_OFFSET_TYPES, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatternItems, com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled, com.ibm.icu.text.TimeZoneFormat._abuttingOffsetHoursAndMinutes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseOffsetFieldsWithPattern(java.lang.String arg0, int arg1, java.lang.Object[] arg2, boolean arg3, int[] arg4) {
        // Байткод инструкций: 228
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, java.lang.Character.charCount и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseOffsetDefaultLocalizedGMT(java.lang.String arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 165
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches, java.lang.String.charAt, com.ibm.icu.text.TimeZoneFormat.parseDefaultOffsetFields, com.ibm.icu.text.TimeZoneFormat.parseAbuttingOffsetFields и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.ALT_GMT_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseDefaultOffsetFields(java.lang.String arg0, int arg1, char arg2, int[] arg3) {
        // Байткод инструкций: 141
        // Числовые константы: 3600000, 60000
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.TimeZoneFormat.parseOffsetFieldWithLocalizedDigits, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseAbuttingOffsetFields(java.lang.String arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 240
        // Числовые константы: 3600000, 60000
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.parseSingleLocalizedDigit, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseOffsetFieldWithLocalizedDigits(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.TimeZoneFormat.parseSingleLocalizedDigit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseSingleLocalizedDigit(java.lang.String arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.String.length, java.lang.Character.codePointAt, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.digit, java.lang.Character.charCount и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._gmtOffsetDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String[] toCodePoints(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointCount, java.lang.String.codePointAt, java.lang.Character.charCount, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int parseOffsetISO8601(java.lang.String arg0, java.text.ParsePosition arg1, boolean arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 139
        // Строковые константы: "Z"
        // Вызовы методов: java.lang.Boolean.valueOf, java.text.ParsePosition.getIndex, java.lang.String.length, java.text.ParsePosition.setErrorIndex, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.text.TimeZoneFormat$OffsetFields.H, com.ibm.icu.text.TimeZoneFormat$OffsetFields.HMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseAbuttingAsciiOffsetFields(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.text.TimeZoneFormat$OffsetFields arg2, com.ibm.icu.text.TimeZoneFormat$OffsetFields arg3, boolean arg4) {
        // Байткод инструкций: 260
        // Строковые константы: "0123456789"
        // Вызовы методов: java.text.ParsePosition.getIndex, com.ibm.icu.text.TimeZoneFormat$OffsetFields.ordinal, java.lang.String.length, java.lang.String.charAt, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseAsciiOffsetFields(java.lang.String arg0, java.text.ParsePosition arg1, char arg2, com.ibm.icu.text.TimeZoneFormat$OffsetFields arg3, com.ibm.icu.text.TimeZoneFormat$OffsetFields arg4) {
        // Байткод инструкций: 244
        // Строковые константы: "0123456789"
        // Числовые константы: 3600000, 3600000, 60000
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.length, com.ibm.icu.text.TimeZoneFormat$OffsetFields.ordinal, java.lang.String.charAt, java.lang.String.indexOf и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$OffsetFields.H, com.ibm.icu.text.TimeZoneFormat$OffsetFields.HM, com.ibm.icu.text.TimeZoneFormat$OffsetFields.HMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String parseZoneID(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.<init>, com.ibm.icu.util.TimeZone.getAvailableIDs, com.ibm.icu.impl.TextTrieMap.put, com.ibm.icu.impl.TextTrieMap$Output.<init>, java.text.ParsePosition.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.ZONE_ID_TRIE, com.ibm.icu.impl.TextTrieMap$Output.matchLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String parseShortZoneID(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 98
        // Строковые константы: "unk", "Etc/Unknown"
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.<init>, com.ibm.icu.util.TimeZone.getAvailableIDs, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat.SHORT_ZONE_ID_TRIE, com.ibm.icu.util.TimeZone$SystemTimeZoneType.CANONICAL, com.ibm.icu.impl.TextTrieMap$Output.matchLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String parseExemplarLocation(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.text.ParsePosition.getIndex, java.util.EnumSet.of, com.ibm.icu.text.TimeZoneNames.find, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneNames$NameType.EXEMPLAR_LOCATION, com.ibm.icu.text.TimeZoneFormat._tznames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "_locale", "_tznames", "_gmtPattern" и еще 4
        // Вызовы методов: java.io.ObjectOutputStream.putFields, java.io.ObjectOutputStream$PutField.put, java.io.ObjectOutputStream.writeFields
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._locale, com.ibm.icu.text.TimeZoneFormat._tznames, com.ibm.icu.text.TimeZoneFormat._gmtPattern, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatterns, com.ibm.icu.text.TimeZoneFormat._gmtOffsetDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.lang.ClassNotFoundException, java.io.IOException {
        // Байткод инструкций: 221
        // Строковые константы: "_locale", "Missing field: locale", "_tznames" и еще 14
        // Вызовы методов: java.io.ObjectInputStream.readFields, java.io.ObjectInputStream$GetField.get, java.io.InvalidObjectException.<init>, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.ordinal, com.ibm.icu.text.TimeZoneFormat.truncateOffsetPattern и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._locale, com.ibm.icu.text.TimeZoneFormat._tznames, com.ibm.icu.text.TimeZoneFormat._gmtPattern, com.ibm.icu.text.TimeZoneFormat._gmtOffsetPatterns, com.ibm.icu.text.TimeZoneFormat$GMTOffsetPatternType.POSITIVE_H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.TimeZoneFormat freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.TimeZoneFormat cloneAsThawed() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UFormat.clone
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.TimeZoneFormat.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
