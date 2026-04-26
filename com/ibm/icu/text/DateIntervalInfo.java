package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateIntervalInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateIntervalInfo implements java.lang.Cloneable, com.ibm.icu.util.Freezable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    static final int currentSerialVersion = 1;
    static final java.lang.String[] CALENDAR_FIELD_TO_PATTERN_LETTER;
    private static final long serialVersionUID = 1;
    private static final int MINIMUM_SUPPORTED_CALENDAR_FIELD = 13;
    private static java.lang.String CALENDAR_KEY;
    private static java.lang.String INTERVAL_FORMATS_KEY;
    private static java.lang.String FALLBACK_STRING;
    private static java.lang.String LATEST_FIRST_PREFIX;
    private static java.lang.String EARLIEST_FIRST_PREFIX;
    private static final com.ibm.icu.impl.ICUCache DIICACHE;
    private java.lang.String fFallbackIntervalPattern;
    private boolean fFirstDateInPtnIsLaterDate;
    private java.util.Map fIntervalPatterns;
    private volatile transient boolean frozen;
    private transient boolean fIntervalPatternsReadOnly;

    // ========== МЕТОДЫ ==========

    public DateIntervalInfo() {
        // Байткод инструкций: 23
        // Строковые константы: "{0} – {1}"
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.frozen, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly, com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateIntervalInfo(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DateIntervalInfo.initializeData
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.frozen, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateIntervalInfo(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.DateIntervalInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initializeData(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.ULocale.toString, com.ibm.icu.impl.ICUCache.get, com.ibm.icu.text.DateIntervalInfo.setup, com.ibm.icu.text.DateIntervalInfo.clone, com.ibm.icu.text.DateIntervalInfo.freeze
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.DIICACHE, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initializeFromReadOnlyPatterns(com.ibm.icu.text.DateIntervalInfo arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern, com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setup(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 120
        // Строковые константы: "{0} – {1}", "calendar", "calendar" и еще 7
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.util.ULocale.getKeywordValue, com.ibm.icu.util.Calendar.getKeywordValuesForLocale, com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern, com.ibm.icu.text.DateIntervalInfo.CALENDAR_KEY, com.ibm.icu.text.DateIntervalInfo.INTERVAL_FORMATS_KEY, com.ibm.icu.text.DateIntervalInfo.FALLBACK_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int splitPatternInto2Part(java.lang.String arg0) {
        // Байткод инструкций: 121
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIntervalPattern(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "no modification is allowed aft...", "calendar field is larger than ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateIntervalInfo.cloneIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.setIntervalPatternInternally, com.ibm.icu.text.DateIntervalInfo.setIntervalPattern и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.frozen, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly, com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.DateIntervalInfo$PatternInfo setIntervalPatternInternally(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: java.util.Map.get, java.util.HashMap.<init>, java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.LATEST_FIRST_PREFIX, com.ibm.icu.text.DateIntervalInfo.EARLIEST_FIRST_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setIntervalPattern(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.text.DateIntervalInfo$PatternInfo arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.get, java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.DateIntervalInfo$PatternInfo genPatternInfo(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.splitPatternInto2Part, java.lang.String.substring, java.lang.String.length, com.ibm.icu.text.DateIntervalInfo$PatternInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateIntervalInfo$PatternInfo getIntervalPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "no support for field less than..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFallbackIntervalPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFallbackIntervalPattern(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "no modification is allowed aft...", "{0}", "{1}" и еще 1
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.lang.String.indexOf, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.frozen, com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getDefaultOrder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.cloneUnfrozenDII
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object cloneUnfrozenDII() {
        // Байткод инструкций: 48
        // Строковые константы: "clone is not supported"
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.text.DateIntervalInfo.cloneIntervalPatterns, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fFallbackIntervalPattern, com.ibm.icu.text.DateIntervalInfo.fFirstDateInPtnIsLaterDate, com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly, com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns, com.ibm.icu.text.DateIntervalInfo.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map cloneIntervalPatterns(java.util.Map arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.DateIntervalInfo freeze() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatternsReadOnly, com.ibm.icu.text.DateIntervalInfo.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateIntervalInfo cloneAsThawed() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.cloneUnfrozenDII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void parseSkeleton(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean stringNumeric(int arg0, int arg1, char arg2) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.ibm.icu.text.DateIntervalFormat$BestMatchInfo getBestSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 158
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.replace, com.ibm.icu.text.DateIntervalInfo.parseSkeleton, java.util.Map.keySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.equals
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.hashCode
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getPatterns() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getRawPatterns() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.INTERVAL_FORMATS_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.CALENDAR_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$200(com.ibm.icu.text.DateIntervalInfo arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.fIntervalPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.DateIntervalInfo$PatternInfo access$300(com.ibm.icu.text.DateIntervalInfo arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.setIntervalPatternInternally
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
