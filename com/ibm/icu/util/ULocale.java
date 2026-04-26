package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/ULocale.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ULocale implements java.io.Serializable, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3715177670352309217;
    private static final java.util.regex.Pattern UND_PATTERN;
    private static com.ibm.icu.impl.CacheBase nameCache;
    public static final com.ibm.icu.util.ULocale ENGLISH;
    public static final com.ibm.icu.util.ULocale FRENCH;
    public static final com.ibm.icu.util.ULocale GERMAN;
    public static final com.ibm.icu.util.ULocale ITALIAN;
    public static final com.ibm.icu.util.ULocale JAPANESE;
    public static final com.ibm.icu.util.ULocale KOREAN;
    public static final com.ibm.icu.util.ULocale CHINESE;
    public static final com.ibm.icu.util.ULocale SIMPLIFIED_CHINESE;
    public static final com.ibm.icu.util.ULocale TRADITIONAL_CHINESE;
    public static final com.ibm.icu.util.ULocale FRANCE;
    public static final com.ibm.icu.util.ULocale GERMANY;
    public static final com.ibm.icu.util.ULocale ITALY;
    public static final com.ibm.icu.util.ULocale JAPAN;
    public static final com.ibm.icu.util.ULocale KOREA;
    public static final com.ibm.icu.util.ULocale CHINA;
    public static final com.ibm.icu.util.ULocale PRC;
    public static final com.ibm.icu.util.ULocale TAIWAN;
    public static final com.ibm.icu.util.ULocale UK;
    public static final com.ibm.icu.util.ULocale US;
    public static final com.ibm.icu.util.ULocale CANADA;
    public static final com.ibm.icu.util.ULocale CANADA_FRENCH;
    private static final java.lang.String EMPTY_STRING = "";
    private static final char UNDERSCORE = 95;
    private static final java.util.Locale EMPTY_LOCALE;
    private static final java.lang.String LOCALE_ATTRIBUTE_KEY = "attribute";
    public static final com.ibm.icu.util.ULocale ROOT;
    private static final com.ibm.icu.impl.SoftCache CACHE;
    private volatile transient java.util.Locale locale;
    private java.lang.String localeID;
    private volatile transient com.ibm.icu.impl.locale.BaseLocale baseLocale;
    private volatile transient com.ibm.icu.impl.locale.LocaleExtensions extensions;
    private static java.lang.String[][] CANONICALIZE_MAP;
    private static java.util.Locale defaultLocale;
    private static com.ibm.icu.util.ULocale defaultULocale;
    private static java.util.Locale[] defaultCategoryLocales;
    private static com.ibm.icu.util.ULocale[] defaultCategoryULocales;
    private static final java.lang.String LANG_DIR_STRING = "root-en-es-pt-zh-ja-ko-de-fr-it-ar+he+fa+ru-nl-pl-th-tr-";
    public static com.ibm.icu.util.ULocale$Type ACTUAL_LOCALE;
    public static com.ibm.icu.util.ULocale$Type VALID_LOCALE;
    private static final java.lang.String UNDEFINED_LANGUAGE = "und";
    private static final java.lang.String UNDEFINED_SCRIPT = "Zzzz";
    private static final java.lang.String UNDEFINED_REGION = "ZZ";
    public static final char PRIVATE_USE_EXTENSION = 120;
    public static final char UNICODE_LOCALE_EXTENSION = 117;

    // ========== МЕТОДЫ ==========

    private ULocale(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID, com.ibm.icu.util.ULocale.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ULocale(java.util.Locale arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.ULocale.toString, com.ibm.icu.util.ULocale.getName
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID, com.ibm.icu.util.ULocale.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.ULocale forLocale(java.util.Locale arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.SoftCache.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale.CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ULocale(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.getName
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ULocale(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ULocale(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 11
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.ULocale.lscvToID, com.ibm.icu.util.ULocale.getName
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.ULocale createCanonical(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.canonicalize, com.ibm.icu.util.ULocale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lscvToID(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale toLocale() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale$JDKLocaleHelper.toLocale
        // Доступ к полям: com.ibm.icu.util.ULocale.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale getDefault() {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Locale.getDefault, java.util.Locale.equals, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.ULocale$JDKLocaleHelper.hasLocaleCategories, com.ibm.icu.util.ULocale$Category.values и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.defaultULocale, com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.util.ULocale.defaultLocale, com.ibm.icu.util.ULocale.defaultCategoryLocales, com.ibm.icu.util.ULocale.defaultCategoryULocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void setDefault(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale, java.util.Locale.setDefault, com.ibm.icu.util.ULocale$Category.values, com.ibm.icu.util.ULocale.setDefault
        // Доступ к полям: com.ibm.icu.util.ULocale.defaultLocale, com.ibm.icu.util.ULocale.defaultULocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.ULocale getDefault(com.ibm.icu.util.ULocale$Category arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: com.ibm.icu.util.ULocale$Category.ordinal, com.ibm.icu.util.ULocale$JDKLocaleHelper.hasLocaleCategories, com.ibm.icu.util.ULocale$JDKLocaleHelper.getDefault, java.util.Locale.equals, com.ibm.icu.util.ULocale.forLocale и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.defaultCategoryULocales, com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.util.ULocale.defaultCategoryLocales, com.ibm.icu.util.ULocale.defaultLocale, com.ibm.icu.util.ULocale.defaultULocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void setDefault(com.ibm.icu.util.ULocale$Category arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale, com.ibm.icu.util.ULocale$Category.ordinal, com.ibm.icu.util.ULocale$JDKLocaleHelper.setDefault
        // Доступ к полям: com.ibm.icu.util.ULocale.defaultCategoryULocales, com.ibm.icu.util.ULocale.defaultCategoryLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 144
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, java.lang.String.compareTo, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.util.ULocale.getVariant и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.ibm.icu.util.ULocale[] getAvailableLocales() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, [Lcom.ibm.icu.util.ULocale;.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection getAvailableLocalesByType(com.ibm.icu.util.ULocale$AvailableType arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, java.util.Collections.addAll, java.util.Arrays.asList
        // Доступ к полям: com.ibm.icu.util.ULocale$AvailableType.WITH_LEGACY_ALIASES, com.ibm.icu.util.ULocale$AvailableType.DEFAULT, com.ibm.icu.util.ULocale$AvailableType.ONLY_LEGACY_ALIASES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getISOCountries() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.LocaleIDs.getISOCountries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getISOLanguages() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.LocaleIDs.getISOLanguages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLanguage() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.base, com.ibm.icu.impl.locale.BaseLocale.getLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getLanguage(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getScript() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.base, com.ibm.icu.impl.locale.BaseLocale.getScript
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getScript(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getScript
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCountry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.base, com.ibm.icu.impl.locale.BaseLocale.getRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCountry(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getCountry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getRegionForSupplementalData(com.ibm.icu.util.ULocale arg0, boolean arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "rg", "ZZZZ"
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.toUpperString, java.lang.String.endsWith, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getVariant() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.base, com.ibm.icu.impl.locale.BaseLocale.getVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getVariant(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getFallback(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, com.ibm.icu.util.ULocale.getFallbackString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getFallback() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.util.ULocale.getFallbackString, com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getFallbackString(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.String.lastIndexOf, java.lang.String.charAt, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBaseName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getBaseName(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.indexOf, com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getBaseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getShortestSubtagLength(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getName(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "@", "root", "" и еще 1
        // Вызовы методов: java.lang.String.contains, com.ibm.icu.util.ULocale.getShortestSubtagLength, com.ibm.icu.util.ULocale.forLanguageTag, com.ibm.icu.util.ULocale.getName, java.lang.String.length
        // Доступ к полям: com.ibm.icu.util.ULocale.UND_PATTERN, com.ibm.icu.util.ULocale.nameCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator getKeywords() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywords
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator getKeywords(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getKeywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getKeywordValue(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getKeywordValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getKeywordValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalize(java.lang.String arg0) {
        // Байткод инструкций: 72
        // Строковые константы: "", "", "nb" и еще 2
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getBaseName, java.lang.String.equals, com.ibm.icu.impl.LocaleIDParser.setBaseName, com.ibm.icu.impl.LocaleIDParser.getLanguage и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.CANONICALIZE_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale setKeywordValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.setKeywordValue, com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String setKeywordValue(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.setKeywordValue, com.ibm.icu.impl.LocaleIDParser.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getISO3Language() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getISO3Language
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getISO3Language(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.impl.LocaleIDs.getISO3Language
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getISO3Country() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getISO3Country
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getISO3Country(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.impl.LocaleIDs.getISO3Country
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRightToLeft() {
        // Байткод инструкций: 50
        // Строковые константы: "root-en-es-pt-zh-ja-ko-de-fr-i...", "root-en-es-pt-zh-ja-ko-de-fr-i..."
        // Вызовы методов: com.ibm.icu.util.ULocale.getScript, java.lang.String.length, com.ibm.icu.util.ULocale.getLanguage, java.lang.String.isEmpty, java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getDisplayLanguage() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayLanguage(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayLanguage(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayLanguage(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayLanguageWithDialect() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayLanguageWithDialect(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayLanguageWithDialect(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayLanguageWithDialect(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayLanguageInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayLanguageInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1, boolean arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.text.LocaleDisplayNames.languageDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayScript() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayScriptInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayScriptInContext() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayScriptInContextInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayScript(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayScriptInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayScriptInContext(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayScriptInContextInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayScript(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayScriptInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayScriptInContext(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayScriptInContextInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayScript(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayScriptInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayScriptInContext(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayScriptInContextInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayScriptInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.text.LocaleDisplayNames.scriptDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayScriptInContextInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.text.LocaleDisplayNames.scriptDisplayNameInContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayCountry() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayCountryInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayCountry(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayCountryInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayCountry(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayCountryInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayCountry(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayCountryInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayCountryInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.text.LocaleDisplayNames.regionDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayVariant() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayVariantInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayVariant(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayVariantInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayVariant(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayVariantInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayVariant(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayVariantInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayVariantInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.util.ULocale.getVariant, com.ibm.icu.text.LocaleDisplayNames.variantDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayKeyword(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayKeywordInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayKeyword(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayKeywordInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayKeyword(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayKeywordInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayKeywordInternal(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.text.LocaleDisplayNames.keyDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayKeywordValue(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayKeywordValueInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayKeywordValue(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayKeywordValueInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayKeywordValue(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayKeywordValueInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayKeywordValue(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayKeywordValueInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayKeywordValueInternal(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.trim, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, com.ibm.icu.util.ULocale.getKeywordValue, com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.text.LocaleDisplayNames.keyValueDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayNameInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayNameInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.text.LocaleDisplayNames.localeDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayNameWithDialect() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getDisplayNameWithDialectInternal
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayNameWithDialect(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDisplayNameWithDialectInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayNameWithDialect(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayNameWithDialectInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayNameWithDialect(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.util.ULocale.getDisplayNameWithDialectInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDisplayNameWithDialectInternal(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance, com.ibm.icu.text.LocaleDisplayNames.localeDisplayName
        // Доступ к полям: com.ibm.icu.text.LocaleDisplayNames$DialectHandling.DIALECT_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCharacterOrientation() {
        // Байткод инструкций: 7
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "layout", "characters" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUResourceTableAccess.getTableString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLineOrientation() {
        // Байткод инструкций: 7
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "layout", "lines" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUResourceTableAccess.getTableString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale acceptLanguage(java.lang.String arg0, com.ibm.icu.util.ULocale[] arg1, boolean[] arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.util.ULocale.parseAcceptLanguage, com.ibm.icu.util.ULocale.acceptLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale acceptLanguage(com.ibm.icu.util.ULocale[] arg0, com.ibm.icu.util.ULocale[] arg1, boolean[] arg2) {
        // Байткод инструкций: 129
        // Вызовы методов: com.ibm.icu.util.ULocale.equals, com.ibm.icu.util.ULocale.getScript, java.lang.String.length, com.ibm.icu.util.ULocale.getLanguage, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale acceptLanguage(java.lang.String arg0, boolean[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getAvailableLocales, com.ibm.icu.util.ULocale.acceptLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale acceptLanguage(com.ibm.icu.util.ULocale[] arg0, boolean[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getAvailableLocales, com.ibm.icu.util.ULocale.acceptLanguage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.ULocale[] parseAcceptLanguage(java.lang.String arg0, boolean arg1) throws java.text.ParseException {
        // Байткод инструкций: 534
        // Строковые константы: ",", "Invalid Accept-Language", "Invalid AcceptlLanguage"
        // Вызовы методов: java.util.TreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale addLikelySubtags(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.util.ULocale.parseTagString, java.lang.String.length, java.lang.String.substring, com.ibm.icu.util.ULocale.createLikelySubtagsString, com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale minimizeSubtags(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.minimizeSubtags
        // Доступ к полям: com.ibm.icu.util.ULocale$Minimize.FAVOR_REGION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale minimizeSubtags(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale$Minimize arg1) {
        // Байткод инструкций: 174
        // Вызовы методов: com.ibm.icu.util.ULocale.parseTagString, java.lang.String.length, java.lang.String.substring, com.ibm.icu.util.ULocale.createLikelySubtagsString, com.ibm.icu.util.ULocale.isEmptyString и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.localeID, com.ibm.icu.util.ULocale$Minimize.FAVOR_REGION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isEmptyString(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void appendTag(java.lang.String arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String createTagString(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 165
        // Строковые константы: "und", "und"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.ULocale.isEmptyString, com.ibm.icu.util.ULocale.appendTag, com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getLanguage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String createTagString(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.createTagString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int parseTagString(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 93
        // Строковые константы: "und", "Zzzz", "" и еще 2
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getLanguage, com.ibm.icu.impl.LocaleIDParser.getScript, com.ibm.icu.impl.LocaleIDParser.getCountry, com.ibm.icu.util.ULocale.isEmptyString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String lookupLikelySubtags(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "likelySubtags"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String createLikelySubtagsString(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 90
        // Вызовы методов: com.ibm.icu.util.ULocale.isEmptyString, com.ibm.icu.util.ULocale.createTagString, com.ibm.icu.util.ULocale.lookupLikelySubtags и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtension(char arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Invalid extension key: "
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleExtensions.isValidKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getExtensionKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.extensions, com.ibm.icu.impl.locale.LocaleExtensions.getKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getUnicodeLocaleAttributes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.extensions, com.ibm.icu.impl.locale.LocaleExtensions.getUnicodeLocaleAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUnicodeLocaleType(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Invalid Unicode locale key: "
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleExtensions.isValidUnicodeLocaleKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getUnicodeLocaleKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.extensions, com.ibm.icu.impl.locale.LocaleExtensions.getUnicodeLocaleKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toLanguageTag() {
        // Байткод инструкций: 183
        // Строковые константы: "POSIX", "", "va" и еще 9
        // Вызовы методов: com.ibm.icu.util.ULocale.base, com.ibm.icu.util.ULocale.extensions, com.ibm.icu.impl.locale.BaseLocale.getVariant, java.lang.String.equalsIgnoreCase, com.ibm.icu.impl.locale.BaseLocale.getLanguage и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale forLanguageTag(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.locale.LanguageTag.parse, com.ibm.icu.impl.locale.InternalLocaleBuilder.<init>, com.ibm.icu.impl.locale.InternalLocaleBuilder.setLanguageTag, com.ibm.icu.impl.locale.InternalLocaleBuilder.getBaseLocale, com.ibm.icu.impl.locale.InternalLocaleBuilder.getLocaleExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUnicodeLocaleKey(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.locale.KeyTypeData.toBcpKey, com.ibm.icu.impl.locale.UnicodeLocaleExtension.isKey, com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUnicodeLocaleType(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.locale.KeyTypeData.toBcpType, com.ibm.icu.impl.locale.UnicodeLocaleExtension.isType, com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLegacyKey(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "[0-9a-zA-Z]+"
        // Вызовы методов: com.ibm.icu.impl.locale.KeyTypeData.toLegacyKey, java.lang.String.matches, com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLegacyType(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "[0-9a-zA-Z]+([_/\-][0-9a-zA-Z]..."
        // Вызовы методов: com.ibm.icu.impl.locale.KeyTypeData.toLegacyType, java.lang.String.matches, com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.ULocale getInstance(com.ibm.icu.impl.locale.BaseLocale arg0, com.ibm.icu.impl.locale.LocaleExtensions arg1) {
        // Байткод инструкций: 224
        // Строковые константы: "yes", "va", "posix" и еще 5
        // Вызовы методов: com.ibm.icu.impl.locale.BaseLocale.getLanguage, com.ibm.icu.impl.locale.BaseLocale.getScript, com.ibm.icu.impl.locale.BaseLocale.getRegion, com.ibm.icu.impl.locale.BaseLocale.getVariant, com.ibm.icu.util.ULocale.lscvToID и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.locale.BaseLocale base() {
        // Байткод инструкций: 45
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.util.ULocale.equals, com.ibm.icu.impl.LocaleIDParser.<init>, com.ibm.icu.impl.LocaleIDParser.getLanguage, com.ibm.icu.impl.LocaleIDParser.getScript, com.ibm.icu.impl.LocaleIDParser.getCountry
        // Доступ к полям: com.ibm.icu.util.ULocale.baseLocale, com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.util.ULocale.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.locale.LocaleExtensions extensions() {
        // Байткод инструкций: 132
        // Строковые константы: "attribute", "[-_]", "_" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywords, com.ibm.icu.impl.locale.InternalLocaleBuilder.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.extensions, com.ibm.icu.impl.locale.LocaleExtensions.EMPTY_EXTENSIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.ibm.icu.impl.locale.BaseLocale access$100(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.locale.LocaleExtensions access$200(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.ULocale access$300(com.ibm.icu.impl.locale.BaseLocale arg0, com.ibm.icu.impl.locale.LocaleExtensions arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ULocale(java.lang.String arg0, java.util.Locale arg1, com.ibm.icu.util.ULocale$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
