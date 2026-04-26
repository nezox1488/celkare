package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/GlobalizationPreferences.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class GlobalizationPreferences implements com.ibm.icu.util.Freezable {

    // ========== ПОЛЯ ==========
    public static final int NF_NUMBER = 0;
    public static final int NF_CURRENCY = 1;
    public static final int NF_PERCENT = 2;
    public static final int NF_SCIENTIFIC = 3;
    public static final int NF_INTEGER = 4;
    private static final int NF_LIMIT = 5;
    public static final int DF_FULL = 0;
    public static final int DF_LONG = 1;
    public static final int DF_MEDIUM = 2;
    public static final int DF_SHORT = 3;
    public static final int DF_NONE = 4;
    private static final int DF_LIMIT = 5;
    public static final int ID_LOCALE = 0;
    public static final int ID_LANGUAGE = 1;
    public static final int ID_SCRIPT = 2;
    public static final int ID_TERRITORY = 3;
    public static final int ID_VARIANT = 4;
    public static final int ID_KEYWORD = 5;
    public static final int ID_KEYWORD_VALUE = 6;
    public static final int ID_CURRENCY = 7;
    public static final int ID_CURRENCY_SYMBOL = 8;
    public static final int ID_TIMEZONE = 9;
    public static final int BI_CHARACTER = 0;
    public static final int BI_WORD = 1;
    public static final int BI_LINE = 2;
    public static final int BI_SENTENCE = 3;
    public static final int BI_TITLE = 4;
    private static final int BI_LIMIT = 5;
    private java.util.List locales;
    private java.lang.String territory;
    private com.ibm.icu.util.Currency currency;
    private com.ibm.icu.util.TimeZone timezone;
    private com.ibm.icu.util.Calendar calendar;
    private com.ibm.icu.text.Collator collator;
    private com.ibm.icu.text.BreakIterator[] breakIterators;
    private com.ibm.icu.text.DateFormat[][] dateFormats;
    private com.ibm.icu.text.NumberFormat[] numberFormats;
    private java.util.List implicitLocales;
    private static final java.util.HashMap available_locales;
    private static final int TYPE_GENERIC = 0;
    private static final int TYPE_CALENDAR = 1;
    private static final int TYPE_DATEFORMAT = 2;
    private static final int TYPE_NUMBERFORMAT = 3;
    private static final int TYPE_COLLATOR = 4;
    private static final int TYPE_BREAKITERATOR = 5;
    private static final int TYPE_LIMIT = 6;
    private static final java.util.Map language_territory_hack_map;
    private static final java.lang.String[][] language_territory_hack;
    static final java.util.Map territory_tzid_hack_map;
    static final java.lang.String[][] territory_tzid_hack;
    private volatile boolean frozen;

    // ========== МЕТОДЫ ==========

    public GlobalizationPreferences() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.GlobalizationPreferences.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.GlobalizationPreferences setLocales(java.util.List arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.GlobalizationPreferences.processLocales
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.locales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLocales() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessLocales, java.util.ArrayList.<init>, java.util.List.addAll
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.locales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getLocale(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessLocales, java.util.List.size, java.util.List.get
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.locales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setLocales(com.ibm.icu.util.ULocale[] arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, java.util.Arrays.asList, com.ibm.icu.util.GlobalizationPreferences.setLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.GlobalizationPreferences.setLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setLocales(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Attempt to modify immutable ob...", "Invalid Accept-Language string"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.ULocale.parseAcceptLanguage, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.GlobalizationPreferences.setLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ResourceBundle getResourceBundle(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getResourceBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ResourceBundle getResourceBundle(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "Can't find bundle for base nam...", ""
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getLocales, java.util.List.size, java.util.List.get, com.ibm.icu.util.ULocale.toString, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setTerritory(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.territory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTerritory() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessTerritory
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.territory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setCurrency(com.ibm.icu.util.Currency arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Currency getCurrency() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessCurrency
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.currency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setCalendar(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.Calendar.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Calendar getCalendar() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessCalendar, com.ibm.icu.util.Calendar.clone, com.ibm.icu.util.GlobalizationPreferences.getTimeZone, com.ibm.icu.util.Calendar.setTimeZone, java.lang.System.currentTimeMillis
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setTimeZone(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.TimeZone.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.timezone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone getTimeZone() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessTimeZone, com.ibm.icu.util.TimeZone.cloneAsThawed
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.timezone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Collator getCollator() {
        // Байткод инструкций: 21
        // Строковые константы: "Error in cloning collator"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.guessCollator, com.ibm.icu.text.Collator.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.collator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setCollator(com.ibm.icu.text.Collator arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Attempt to modify immutable ob...", "Error in cloning collator"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.Collator.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.collator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.BreakIterator getBreakIterator(int arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Illegal break iterator type"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.GlobalizationPreferences.guessBreakIterator, com.ibm.icu.text.BreakIterator.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.breakIterators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setBreakIterator(int arg0, com.ibm.icu.text.BreakIterator arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Illegal break iterator type", "Attempt to modify immutable ob..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.BreakIterator.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.breakIterators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 235
        // Строковые константы: "und-", "und-", "und-QQ-" и еще 3
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getLocales, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.util.GlobalizationPreferences.isAvailableLocale и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setDateFormat(int arg0, int arg1, com.ibm.icu.text.DateFormat arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.DateFormat.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DateFormat getDateFormat(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Illegal date format style argu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormat.clone, com.ibm.icu.util.GlobalizationPreferences.getTimeZone, com.ibm.icu.text.DateFormat.setTimeZone, com.ibm.icu.util.GlobalizationPreferences.guessDateFormat и другие...
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.dateFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Illegal number format type"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.NumberFormat.clone, com.ibm.icu.util.GlobalizationPreferences.guessNumberFormat
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.numberFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences setNumberFormat(int arg0, com.ibm.icu.text.NumberFormat arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.numberFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences reset() {
        // Байткод инструкций: 42
        // Строковые константы: "Attempt to modify immutable ob..."
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.locales, com.ibm.icu.util.GlobalizationPreferences.territory, com.ibm.icu.util.GlobalizationPreferences.calendar, com.ibm.icu.util.GlobalizationPreferences.collator, com.ibm.icu.util.GlobalizationPreferences.breakIterators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List processLocales(java.util.List arg0) {
        // Байткод инструкций: 241
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.util.ULocale.getScript и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.DateFormat guessDateFormat(int arg0, int arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getAvailableLocale, com.ibm.icu.util.GlobalizationPreferences.getCalendar, com.ibm.icu.text.DateFormat.getDateInstance, com.ibm.icu.text.DateFormat.getTimeInstance, com.ibm.icu.text.DateFormat.getDateTimeInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.NumberFormat guessNumberFormat(int arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Unknown number format style"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getAvailableLocale, com.ibm.icu.text.NumberFormat.getInstance, com.ibm.icu.text.NumberFormat.getScientificInstance, com.ibm.icu.text.NumberFormat.getIntegerInstance, com.ibm.icu.text.NumberFormat.getPercentInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String guessTerritory() {
        // Байткод инструкций: 68
        // Строковые константы: "_", "US"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getLocales, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.util.ULocale.getCountry и другие...
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.language_territory_hack_map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.util.Currency guessCurrency() {
        // Байткод инструкций: 14
        // Строковые константы: "und-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.GlobalizationPreferences.getTerritory, java.lang.StringBuilder.toString, com.ibm.icu.util.ULocale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List guessLocales() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.util.ULocale.getDefault, java.util.List.add, com.ibm.icu.util.GlobalizationPreferences.processLocales
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.implicitLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.Collator guessCollator() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getAvailableLocale, com.ibm.icu.text.Collator.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.BreakIterator guessBreakIterator(int arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "Unknown break iterator type"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getAvailableLocale, com.ibm.icu.text.BreakIterator.getCharacterInstance, com.ibm.icu.text.BreakIterator.getTitleInstance, com.ibm.icu.text.BreakIterator.getWordInstance, com.ibm.icu.text.BreakIterator.getLineInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.util.TimeZone guessTimeZone() {
        // Байткод инструкций: 52
        // Строковые константы: "Etc/GMT", "/"
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getTerritory, java.util.Map.get, com.ibm.icu.util.TimeZone.getAvailableIDs, java.lang.String.indexOf, com.ibm.icu.util.TimeZone.getTimeZone и другие...
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.territory_tzid_hack_map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.util.Calendar guessCalendar() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getAvailableLocale, com.ibm.icu.util.GlobalizationPreferences.getTimeZone, com.ibm.icu.util.Calendar.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.ULocale getAvailableLocale(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.getLocales, java.util.List.size, java.util.List.get, com.ibm.icu.util.GlobalizationPreferences.isAvailableLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isAvailableLocale(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.get, java.util.BitSet.get
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.available_locales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.GlobalizationPreferences freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.GlobalizationPreferences cloneAsThawed() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.clone
        // Доступ к полям: com.ibm.icu.util.GlobalizationPreferences.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.GlobalizationPreferences.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
