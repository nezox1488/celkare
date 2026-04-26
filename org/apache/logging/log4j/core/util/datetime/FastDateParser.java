package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FastDateParser implements org.apache.logging.log4j.core.util.datetime.DateParser, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3;
    static final java.util.Locale JAPANESE_IMPERIAL;
    private final java.lang.String pattern;
    private final java.util.TimeZone timeZone;
    private final java.util.Locale locale;
    private final int century;
    private final int startYear;
    private transient java.util.List patterns;
    private static final java.util.Comparator LONGER_FIRST_LOWERCASE;
    private static final java.util.concurrent.ConcurrentMap[] caches;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy ABBREVIATED_YEAR_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy NUMBER_MONTH_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy LITERAL_YEAR_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy WEEK_OF_YEAR_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy WEEK_OF_MONTH_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy DAY_OF_YEAR_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy DAY_OF_MONTH_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy DAY_OF_WEEK_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy DAY_OF_WEEK_IN_MONTH_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy HOUR_OF_DAY_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy HOUR24_OF_DAY_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy HOUR12_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy HOUR_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy MINUTE_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy SECOND_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy MILLISECOND_STRATEGY;

    // ========== МЕТОДЫ ==========

    protected FastDateParser(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FastDateParser(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2, java.util.Date arg3) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Object.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, java.util.Calendar.get, java.util.Locale.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern, org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser.JAPANESE_IMPERIAL, org.apache.logging.log4j.core.util.datetime.FastDateParser.century
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(java.util.Calendar arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser$StrategyParser.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser$StrategyParser.getNextStrategy, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.patterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isFormatLetter(char arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals, java.lang.Object.equals, java.util.Locale.equals
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern, org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.hashCode, java.util.Locale.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern, org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "FastDateParser[", ",", "," и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.TimeZone.getID, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.util.Calendar.getInstance, org.apache.logging.log4j.core.util.datetime.FastDateParser.init
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object parseObject(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 56
        // Строковые константы: "(The ", " locale does not support dates...", "Unparseable date: "" и еще 1
        // Вызовы методов: java.text.ParsePosition.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser.parse, java.util.Locale.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser.JAPANESE_IMPERIAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.clear, org.apache.logging.log4j.core.util.datetime.FastDateParser.parse, java.util.Calendar.getTime
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.timeZone, org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean parse(java.lang.String arg0, java.text.ParsePosition arg1, java.util.Calendar arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, org.apache.logging.log4j.core.util.datetime.FastDateParser$StrategyAndWidth.getMaxWidth, org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy.parse
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.patterns, org.apache.logging.log4j.core.util.datetime.FastDateParser$StrategyAndWidth.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.StringBuilder simpleQuote(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map appendDisplayNames(java.util.Calendar arg0, java.util.Locale arg1, int arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.HashMap.<init>, java.util.Calendar.getDisplayNames, java.util.TreeSet.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.LONGER_FIRST_LOWERCASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int adjustYear(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.century, org.apache.logging.log4j.core.util.datetime.FastDateParser.startYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy getStrategy(char arg0, int arg1, java.util.Calendar arg2) {
        // Байткод инструкций: 113
        // Строковые константы: "Format '", "' not supported"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser.getLocaleSpecificStrategy и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.DAY_OF_YEAR_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser.DAY_OF_WEEK_IN_MONTH_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser.HOUR_OF_DAY_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser.HOUR_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser.NUMBER_MONTH_STRATEGY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.concurrent.ConcurrentMap getCache(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.caches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy getLocaleSpecificStrategy(int arg0, java.util.Calendar arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.getCache, java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser$CaseInsensitiveTextStrategy.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.isFormatLetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy access$200(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, char arg1, int arg2, java.util.Calendar arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.getStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$600(java.util.Calendar arg0, java.util.Locale arg1, int arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.appendDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$700(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.adjustYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Comparator access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser.LONGER_FIRST_LOWERCASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder access$900(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.simpleQuote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
