package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/VTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class VTimeZone extends com.ibm.icu.util.BasicTimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6851467294127795902;
    private com.ibm.icu.util.BasicTimeZone field89;
    private java.util.List vtzlines;
    private java.lang.String olsonzid;
    private java.lang.String tzurl;
    private java.util.Date lastmod;
    private static java.lang.String ICU_TZVERSION;
    private static final java.lang.String ICU_TZINFO_PROP = "X-TZINFO";
    private static final int DEF_DSTSAVINGS = 3600000;
    private static final long DEF_TZSTARTTIME = 0;
    private static final long MIN_TIME = -9223372036854775808;
    private static final long MAX_TIME = 9223372036854775807;
    private static final java.lang.String COLON = ":";
    private static final java.lang.String SEMICOLON = ";";
    private static final java.lang.String EQUALS_SIGN = "=";
    private static final java.lang.String COMMA = ",";
    private static final java.lang.String NEWLINE = "
";
    private static final java.lang.String ICAL_BEGIN_VTIMEZONE = "BEGIN:VTIMEZONE";
    private static final java.lang.String ICAL_END_VTIMEZONE = "END:VTIMEZONE";
    private static final java.lang.String ICAL_BEGIN = "BEGIN";
    private static final java.lang.String ICAL_END = "END";
    private static final java.lang.String ICAL_VTIMEZONE = "VTIMEZONE";
    private static final java.lang.String ICAL_TZID = "TZID";
    private static final java.lang.String ICAL_STANDARD = "STANDARD";
    private static final java.lang.String ICAL_DAYLIGHT = "DAYLIGHT";
    private static final java.lang.String ICAL_DTSTART = "DTSTART";
    private static final java.lang.String ICAL_TZOFFSETFROM = "TZOFFSETFROM";
    private static final java.lang.String ICAL_TZOFFSETTO = "TZOFFSETTO";
    private static final java.lang.String ICAL_RDATE = "RDATE";
    private static final java.lang.String ICAL_RRULE = "RRULE";
    private static final java.lang.String ICAL_TZNAME = "TZNAME";
    private static final java.lang.String ICAL_TZURL = "TZURL";
    private static final java.lang.String ICAL_LASTMOD = "LAST-MODIFIED";
    private static final java.lang.String ICAL_FREQ = "FREQ";
    private static final java.lang.String ICAL_UNTIL = "UNTIL";
    private static final java.lang.String ICAL_YEARLY = "YEARLY";
    private static final java.lang.String ICAL_BYMONTH = "BYMONTH";
    private static final java.lang.String ICAL_BYDAY = "BYDAY";
    private static final java.lang.String ICAL_BYMONTHDAY = "BYMONTHDAY";
    private static final java.lang.String[] ICAL_DOW_NAMES;
    private static final int[] MONTHLENGTH;
    private static final int INI = 0;
    private static final int VTZ = 1;
    private static final int TZI = 2;
    private static final int ERR = 3;
    private volatile transient boolean isFrozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.util.VTimeZone create(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.TimeZone.getFrozenICUTimeZone, com.ibm.icu.util.VTimeZone.<init>, com.ibm.icu.util.BasicTimeZone.cloneAsThawed, com.ibm.icu.util.BasicTimeZone.getID
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz, com.ibm.icu.util.VTimeZone.olsonzid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.VTimeZone create(java.io.Reader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.VTimeZone.<init>, com.ibm.icu.util.VTimeZone.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffset
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getOffset(long arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffset
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getOffsetFromLocal(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffsetFromLocal
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getRawOffset
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.inDaylightTime
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify a frozen VTi..."
        // Вызовы методов: com.ibm.icu.util.VTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.BasicTimeZone.setRawOffset
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.useDaylightTime
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean observesDaylightTime() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.observesDaylightTime
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasSameRules(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.hasSameRules
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getTZURL() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tzurl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTZURL(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Attempt to modify a frozen VTi..."
        // Вызовы методов: com.ibm.icu.util.VTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tzurl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date getLastModified() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.VTimeZone.lastmod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLastModified(java.util.Date arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Attempt to modify a frozen VTi..."
        // Вызовы методов: com.ibm.icu.util.VTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.VTimeZone.lastmod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 116
        // Строковые константы: "TZURL:", "TZURL", ":" и еще 9
        // Вызовы методов: java.io.BufferedWriter.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.startsWith и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.vtzlines, com.ibm.icu.util.VTimeZone.tzurl, com.ibm.icu.util.VTimeZone.lastmod, com.ibm.icu.util.VTimeZone.olsonzid, com.ibm.icu.util.VTimeZone.ICU_TZVERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.Writer arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "X-TZINFO:", "[", "/Partial@" и еще 1
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getTimeZoneRules, com.ibm.icu.util.BasicTimeZone.getID, com.ibm.icu.util.RuleBasedTimeZone.<init>, com.ibm.icu.util.RuleBasedTimeZone.addTransitionRule, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz, com.ibm.icu.util.VTimeZone.olsonzid, com.ibm.icu.util.VTimeZone.ICU_TZVERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeSimple(java.io.Writer arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "X-TZINFO:", "[", "/Simple@" и еще 1
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getSimpleTimeZoneRulesNear, com.ibm.icu.util.BasicTimeZone.getID, com.ibm.icu.util.RuleBasedTimeZone.<init>, com.ibm.icu.util.RuleBasedTimeZone.addTransitionRule, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz, com.ibm.icu.util.VTimeZone.olsonzid, com.ibm.icu.util.VTimeZone.ICU_TZVERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.TimeZoneTransition getNextTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getNextTransition
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneTransition getPreviousTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getPreviousTransition
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasEquivalentTransitions(com.ibm.icu.util.TimeZone arg0, long arg1, long arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.hasEquivalentTransitions
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getTimeZoneRules
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getTimeZoneRules
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.VTimeZone.isFrozen, com.ibm.icu.util.VTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private VTimeZone() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>
        // Доступ к полям: com.ibm.icu.util.VTimeZone.olsonzid, com.ibm.icu.util.VTimeZone.tzurl, com.ibm.icu.util.VTimeZone.lastmod, com.ibm.icu.util.VTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private VTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>
        // Доступ к полям: com.ibm.icu.util.VTimeZone.olsonzid, com.ibm.icu.util.VTimeZone.tzurl, com.ibm.icu.util.VTimeZone.lastmod, com.ibm.icu.util.VTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean load(java.io.Reader arg0) {
        // Байткод инструкций: 146
        // Строковые константы: "END:VTIMEZONE", "END:VTIMEZONE", "BEGIN:VTIMEZONE"
        // Вызовы методов: java.util.LinkedList.<init>, java.lang.StringBuilder.<init>, java.io.Reader.read, java.lang.StringBuilder.toString, java.lang.String.startsWith и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.vtzlines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parse() {
        // Байткод инструкций: 629
        // Строковые константы: ":", "BEGIN", "VTIMEZONE" и еще 15
        // Числовые константы: 9223372036854775807, 3600000, 3600000, 3600000, 3600000 и еще 2
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.vtzlines, com.ibm.icu.util.VTimeZone.tzurl, com.ibm.icu.util.VTimeZone.lastmod, com.ibm.icu.util.VTimeZone.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String getDefaultTZName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "(DST)", "(STD)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.TimeZoneRule createRuleByRRULE(java.lang.String arg0, int arg1, int arg2, long arg3, java.util.List arg4, int arg5) {
        // Байткод инструкций: 539
        // Числовые константы: 2147483647, -9223372036854775808
        // Вызовы методов: java.util.List.size, java.util.List.get, com.ibm.icu.util.VTimeZone.parseRRULE, com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.util.DateTimeRule.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int[] parseRRULE(java.lang.String arg0, long[] arg1) {
        // Байткод инструкций: 344
        // Строковые константы: ";", "=", "FREQ" и еще 6
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken, java.lang.String.indexOf, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.ICAL_DOW_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.TimeZoneRule createRuleByRDATE(java.lang.String arg0, int arg1, int arg2, long arg3, java.util.List arg4, int arg5) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.util.VTimeZone.parseDateTimeString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeZone(java.io.Writer arg0, com.ibm.icu.util.BasicTimeZone arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 663
        // Строковые константы: "\n"
        // Числовые константы: -9223372036854775808, 2147483647, 2147483647, 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.ibm.icu.util.VTimeZone.writeHeader, java.io.Writer.write, com.ibm.icu.util.BasicTimeZone.getNextTransition, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.TimeZoneTransition.getTo и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isEquivalentDateRule(int arg0, int arg1, int arg2, com.ibm.icu.util.DateTimeRule arg3) {
        // Байткод инструкций: 124
        // Вызовы методов: com.ibm.icu.util.DateTimeRule.getRuleMonth, com.ibm.icu.util.DateTimeRule.getRuleDayOfWeek, com.ibm.icu.util.DateTimeRule.getTimeRuleType, com.ibm.icu.util.DateTimeRule.getDateRuleType, com.ibm.icu.util.DateTimeRule.getRuleWeekInMonth и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void writeZonePropsByTime(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, long arg5, boolean arg6) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "RDATE", ":", "\n"
        // Вызовы методов: com.ibm.icu.util.VTimeZone.beginZoneProps, java.io.Writer.write, com.ibm.icu.util.VTimeZone.getDateTimeString, com.ibm.icu.util.VTimeZone.endZoneProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeZonePropsByDOM(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, int arg5, int arg6, long arg7, long arg8) throws java.io.IOException {
        // Байткод инструкций: 39
        // Строковые константы: "BYMONTHDAY", "=", "\n"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.ibm.icu.util.VTimeZone.beginZoneProps, com.ibm.icu.util.VTimeZone.beginRRULE, java.io.Writer.write, java.lang.Integer.toString, com.ibm.icu.util.VTimeZone.getDateTimeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeZonePropsByDOW(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8, long arg9) throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "BYDAY", "=", "\n"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.ibm.icu.util.VTimeZone.beginZoneProps, com.ibm.icu.util.VTimeZone.beginRRULE, java.io.Writer.write, java.lang.Integer.toString, com.ibm.icu.util.VTimeZone.getDateTimeString
        // Доступ к полям: com.ibm.icu.util.VTimeZone.ICAL_DOW_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeZonePropsByDOW_GEQ_DOM(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8, long arg9) throws java.io.IOException {
        // Байткод инструкций: 157
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.ibm.icu.util.VTimeZone.writeZonePropsByDOW, com.ibm.icu.util.VTimeZone.beginZoneProps, com.ibm.icu.util.VTimeZone.writeZonePropsByDOW_GEQ_DOM_sub, com.ibm.icu.util.VTimeZone.endZoneProps и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeZonePropsByDOW_GEQ_DOM_sub(java.io.Writer arg0, int arg1, int arg2, int arg3, int arg4, long arg5, int arg6) throws java.io.IOException {
        // Байткод инструкций: 87
        // Строковые константы: "BYDAY", "=", ";" и еще 4
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.ibm.icu.util.VTimeZone.beginRRULE, java.io.Writer.write, java.lang.Integer.toString, com.ibm.icu.util.VTimeZone.getDateTimeString, com.ibm.icu.util.VTimeZone.appendUNTIL и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH, com.ibm.icu.util.VTimeZone.ICAL_DOW_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeZonePropsByDOW_LEQ_DOM(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8, long arg9) throws java.io.IOException {
        // Байткод инструкций: 87
        // Вызовы методов: com.ibm.icu.util.VTimeZone.writeZonePropsByDOW, com.ibm.icu.util.VTimeZone.writeZonePropsByDOW_GEQ_DOM и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeFinalRule(java.io.Writer arg0, boolean arg1, com.ibm.icu.util.AnnualTimeZoneRule arg2, int arg3, int arg4, long arg5) throws java.io.IOException {
        // Байткод инструкций: 115
        // Числовые константы: 86400000, 86399999, 9223372036854775807, 9223372036854775807, 9223372036854775807 и еще 1
        // Вызовы методов: com.ibm.icu.util.AnnualTimeZoneRule.getRule, com.ibm.icu.util.VTimeZone.toWallTimeRule, com.ibm.icu.util.DateTimeRule.getRuleMillisInDay, com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset, com.ibm.icu.util.AnnualTimeZoneRule.getDSTSavings и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.util.DateTimeRule toWallTimeRule(com.ibm.icu.util.DateTimeRule arg0, int arg1, int arg2) {
        // Байткод инструкций: 197
        // Числовые константы: 86400000, 86400000, 86400000
        // Вызовы методов: com.ibm.icu.util.DateTimeRule.getTimeRuleType, com.ibm.icu.util.DateTimeRule.getRuleMillisInDay, com.ibm.icu.util.DateTimeRule.getRuleMonth, com.ibm.icu.util.DateTimeRule.getRuleDayOfMonth, com.ibm.icu.util.DateTimeRule.getRuleDayOfWeek и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.MONTHLENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void beginZoneProps(java.io.Writer arg0, boolean arg1, java.lang.String arg2, int arg3, int arg4, long arg5) throws java.io.IOException {
        // Байткод инструкций: 75
        // Строковые константы: "BEGIN", ":", "DAYLIGHT" и еще 14
        // Вызовы методов: java.io.Writer.write, com.ibm.icu.util.VTimeZone.millisToOffset, com.ibm.icu.util.VTimeZone.getDateTimeString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void endZoneProps(java.io.Writer arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "END", ":", "DAYLIGHT" и еще 2
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void beginRRULE(java.io.Writer arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "RRULE", ":", "FREQ" и еще 6
        // Вызовы методов: java.io.Writer.write, java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendUNTIL(java.io.Writer arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: ";", "UNTIL", "="
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeHeader(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Строковые константы: "BEGIN", ":", "VTIMEZONE" и еще 10
        // Вызовы методов: java.io.Writer.write, com.ibm.icu.util.BasicTimeZone.getID, java.util.Date.getTime, com.ibm.icu.util.VTimeZone.getUTCDateTimeString и другие...
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz, com.ibm.icu.util.VTimeZone.tzurl, com.ibm.icu.util.VTimeZone.lastmod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeFooter(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "END", ":", "VTIMEZONE" и еще 1
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getDateTimeString(long arg0) {
        // Байткод инструкций: 84
        // Числовые константы: 3600000, 3600000, 60000, 60000
        // Вызовы методов: com.ibm.icu.impl.Grego.timeToFields, java.lang.StringBuilder.<init>, com.ibm.icu.util.VTimeZone.numToString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getUTCDateTimeString(long arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Z"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.VTimeZone.getDateTimeString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long parseDateTimeString(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 172
        // Строковые константы: "Invalid date time string forma..."
        // Числовые константы: 86400000, 3600000, 60000
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, java.lang.Integer.parseInt, com.ibm.icu.impl.Grego.monthLength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int offsetStrToMillis(java.lang.String arg0) {
        // Байткод инструкций: 96
        // Строковые константы: "Bad offset string"
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, java.lang.Integer.parseInt, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String millisToOffset(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.VTimeZone.numToString, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String numToString(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Integer.toString, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.VTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.VTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.cloneAsThawed
        // Доступ к полям: com.ibm.icu.util.VTimeZone.tz, com.ibm.icu.util.VTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.VTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.VTimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
