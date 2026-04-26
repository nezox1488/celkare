package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUResourceBundle.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICUResourceBundle extends com.ibm.icu.util.UResourceBundle {

    // ========== ПОЛЯ ==========
    public static final java.lang.String NO_INHERITANCE_MARKER = "???";
    public static final java.lang.ClassLoader ICU_DATA_CLASS_LOADER;
    protected static final java.lang.String INSTALLED_LOCALES = "InstalledLocales";
    com.ibm.icu.impl.ICUResourceBundle$WholeBundle wholeBundle;
    private com.ibm.icu.impl.ICUResourceBundle container;
    private static com.ibm.icu.impl.CacheBase BUNDLE_CACHE;
    private static final java.lang.String ICU_RESOURCE_INDEX = "res_index";
    private static final java.lang.String DEFAULT_TAG = "default";
    private static final java.lang.String FULL_LOCALE_NAMES_LIST = "fullLocaleNames.lst";
    private static final boolean DEBUG;
    private static com.ibm.icu.impl.CacheBase GET_AVAILABLE_CACHE;
    protected java.lang.String key;
    public static final int RES_BOGUS = -1;
    public static final int ALIAS = 3;
    public static final int TABLE32 = 4;
    public static final int TABLE16 = 5;
    public static final int STRING_V2 = 6;
    public static final int ARRAY16 = 9;
    private static final char RES_PATH_SEP_CHAR = 47;
    private static final java.lang.String RES_PATH_SEP_STR = "/";
    private static final java.lang.String ICUDATA = "ICUDATA";
    private static final char HYPHEN = 45;
    private static final java.lang.String LOCALE = "LOCALE";
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static final com.ibm.icu.util.ULocale getFunctionalEquivalent(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.String arg2, java.lang.String arg3, com.ibm.icu.util.ULocale arg4, boolean[] arg5, boolean arg6) {
        // Байткод инструкций: 298
        // Строковые константы: "default", "", "default" и еще 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.<init>, java.lang.String.length, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String[] getKeywordValues(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "default", "private-"
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.impl.ICUResourceBundle.getAvailEntry, com.ibm.icu.impl.ICUResourceBundle$AvailEntry.getULocaleList, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.getObject и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle getWithFallback(java.lang.String arg0) throws java.util.MissingResourceException {
        // Байткод инструкций: 51
        // Строковые константы: "Can't find resource for bundle...", ", key ", "???" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findResourceWithFallback, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle method9(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.handleGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle method9(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.handleGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle findTopLevel(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.findTopLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle findTopLevel(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.findTopLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUResourceBundle findWithFallback(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findResourceWithFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String findStringWithFallback(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findStringWithFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringWithFallback(java.lang.String arg0) throws java.util.MissingResourceException {
        // Байткод инструкций: 47
        // Строковые константы: "Can't find resource for bundle...", ", key ", "???" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findStringWithFallback, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.UResource$Value getValueWithFallback(java.lang.String arg0) throws java.util.MissingResourceException {
        // Байткод инструкций: 55
        // Строковые константы: "Can't find resource for bundle...", ", key "
        // Вызовы методов: java.lang.String.isEmpty, com.ibm.icu.impl.ICUResourceBundle.findResourceWithFallback, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleImpl.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.reader, com.ibm.icu.impl.ICUResourceBundleReader$ReaderValue.reader, com.ibm.icu.impl.ICUResourceBundleReader$ReaderValue.res
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getAllItemsWithFallbackNoFail(java.lang.String arg0, com.ibm.icu.impl.UResource$Sink arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getAllItemsWithFallback(java.lang.String arg0, com.ibm.icu.impl.UResource$Sink arg1) throws java.util.MissingResourceException {
        // Байткод инструкций: 67
        // Строковые константы: "Can't find resource for bundle...", ", key "
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.countPathKeys, com.ibm.icu.impl.ICUResourceBundle.getResDepth, com.ibm.icu.impl.ICUResourceBundle.getResPathKeys, com.ibm.icu.impl.ICUResourceBundle.findResourceWithFallback, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getAllItemsWithFallback(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.ICUResourceBundleReader$ReaderValue arg1, com.ibm.icu.impl.UResource$Sink arg2) {
        // Байткод инструкций: 75
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleImpl.getResource, com.ibm.icu.impl.UResource$Key.setString, com.ibm.icu.impl.UResource$Sink.put, com.ibm.icu.impl.ICUResourceBundle.getResDepth, com.ibm.icu.impl.ICUResourceBundle.getResPathKeys и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleImpl.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.reader, com.ibm.icu.impl.ICUResourceBundleReader$ReaderValue.reader, com.ibm.icu.impl.ICUResourceBundleReader$ReaderValue.res, com.ibm.icu.impl.ICUResourceBundle.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Set getAvailableLocaleNameSet(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailEntry, com.ibm.icu.impl.ICUResourceBundle$AvailEntry.getLocaleNameSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getFullLocaleNameSet() {
        // Байткод инструкций: 4
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getFullLocaleNameSet
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getFullLocaleNameSet(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailEntry, com.ibm.icu.impl.ICUResourceBundle$AvailEntry.getFullLocaleNameSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getAvailableLocaleNameSet() {
        // Байткод инструкций: 4
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocaleNameSet
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale[] getAvailableULocales(java.lang.String arg0, java.lang.ClassLoader arg1, com.ibm.icu.util.ULocale$AvailableType arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailEntry, com.ibm.icu.impl.ICUResourceBundle$AvailEntry.getULocaleList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 5
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale[] getAvailableULocales(com.ibm.icu.util.ULocale$AvailableType arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale[] getAvailableULocales(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales
        // Доступ к полям: com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Locale[] getAvailableLocales(java.lang.String arg0, java.lang.ClassLoader arg1, com.ibm.icu.util.ULocale$AvailableType arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailEntry, com.ibm.icu.impl.ICUResourceBundle$AvailEntry.getLocaleList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 5
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Locale[] getAvailableLocales(com.ibm.icu.util.ULocale$AvailableType arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Locale[] getAvailableLocales(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales
        // Доступ к полям: com.ibm.icu.util.ULocale$AvailableType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Locale[] getLocaleList(com.ibm.icu.util.ULocale[] arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.ArrayList.<init>, java.util.HashSet.<init>, com.ibm.icu.util.ULocale.toLocale, java.util.HashSet.contains, java.util.ArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getULocale, com.ibm.icu.util.ULocale.toLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final java.util.EnumMap createULocaleList(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "res_index", ""
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.instantiateBundle, java.util.EnumMap.<init>, com.ibm.icu.impl.ICUResourceBundle$AvailableLocalesSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final void addLocaleIDsFromIndexBundle(java.lang.String arg0, java.lang.ClassLoader arg1, java.util.Set arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "res_index", "InstalledLocales", "couldn't find " и еще 2
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.instantiateBundle, com.ibm.icu.impl.ICUResourceBundle.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.DEBUG, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void addBundleBaseNamesFromClassLoader(java.lang.String arg0, java.lang.ClassLoader arg1, java.util.Set arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addLocaleIDsFromListFile(java.lang.String arg0, java.lang.ClassLoader arg1, java.util.Set arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "fullLocaleNames.lst", "ASCII", "#"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ClassLoader.getResourceAsStream, java.io.InputStreamReader.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Set createFullLocaleNameSet(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 145
        // Строковые константы: "/", "/", "com.ibm.icu.impl.ICUResourceBu..." и еще 11
        // Вызовы методов: java.lang.String.endsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.HashSet.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.DEBUG, java.lang.System.out, com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set createLocaleNameSet(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.impl.ICUResourceBundle.addLocaleIDsFromIndexBundle, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.ICUResourceBundle$AvailEntry getAvailEntry(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CacheBase.getInstance
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.GET_AVAILABLE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.impl.ICUResourceBundle findResourceWithFallback(java.lang.String arg0, com.ibm.icu.util.UResourceBundle arg1, com.ibm.icu.util.UResourceBundle arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.ICUResourceBundle.getResDepth, com.ibm.icu.impl.ICUResourceBundle.countPathKeys, java.lang.AssertionError.<init>, com.ibm.icu.impl.ICUResourceBundle.getResPathKeys
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.impl.ICUResourceBundle findResourceWithFallback(java.lang.String[] arg0, int arg1, com.ibm.icu.impl.ICUResourceBundle arg2, com.ibm.icu.util.UResourceBundle arg3) {
        // Байткод инструкций: 76
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.handleGet, com.ibm.icu.impl.ICUResourceBundle.getParent, com.ibm.icu.impl.ICUResourceBundle.getResDepth, java.lang.System.arraycopy, com.ibm.icu.impl.ICUResourceBundle.getResPathKeys и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final java.lang.String findStringWithFallback(java.lang.String arg0, com.ibm.icu.util.UResourceBundle arg1, com.ibm.icu.util.UResourceBundle arg2) {
        // Байткод инструкций: 224
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.ICUResourceBundle.getResDepth, com.ibm.icu.impl.ICUResourceBundle.countPathKeys, java.lang.AssertionError.<init>, com.ibm.icu.impl.ICUResourceBundle.getResPathKeys и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.reader, com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled, com.ibm.icu.impl.ICUResourceBundleImpl$ResourceContainer.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getResDepth() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getResDepth
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void getResPathKeys(java.lang.String[] arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.key, com.ibm.icu.impl.ICUResourceBundle.container, com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int countPathKeys(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void getResPathKeys(java.lang.String arg0, int arg1, java.lang.String[] arg2, int arg3) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.String.indexOf, java.lang.AssertionError.<init>, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBaseName, java.lang.String.equals, com.ibm.icu.impl.ICUResourceBundle.getLocaleID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.ibm.icu.impl.ICUResourceBundle getBundleInstance(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle$OpenType.DIRECT, com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_DEFAULT_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ICUResourceBundle getBundleInstance(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, com.ibm.icu.impl.ICUResourceBundle$OpenType arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ICUResourceBundle getBundleInstance(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2, com.ibm.icu.impl.ICUResourceBundle$OpenType arg3) {
        // Байткод инструкций: 54
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "Could not find the bundle ", "/" и еще 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.impl.ICUResourceBundle.instantiateBundle, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_DEFAULT_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean localeIDStartsWithLangSubtag(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.ibm.icu.impl.ICUResourceBundle instantiateBundle(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3, com.ibm.icu.impl.ICUResourceBundle$OpenType arg4) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.String.indexOf, java.lang.AssertionError.<init>, com.ibm.icu.impl.ICUResourceBundleReader.getFullName, com.ibm.icu.impl.ICUResourceBundle$OpenType.ordinal, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.$assertionsDisabled, com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_DEFAULT_ROOT, com.ibm.icu.impl.ICUResourceBundle.BUNDLE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUResourceBundle get(java.lang.String arg0, java.util.HashMap arg1, com.ibm.icu.util.UResourceBundle arg2) {
        // Байткод инструкций: 52
        // Строковые константы: "Can't find resource for bundle...", ", key "
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.handleGet, com.ibm.icu.impl.ICUResourceBundle.getParent, com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.getBaseName, com.ibm.icu.impl.ICUResourceBundle.getLocaleID и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ICUResourceBundle createBundle(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getReader, com.ibm.icu.impl.ICUResourceBundle.getBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getLocaleID() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getBaseName() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getULocale() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRoot() {
        // Байткод инструкций: 18
        // Строковые константы: "root"
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.ICUResourceBundle getParent() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setParent(java.util.ResourceBundle arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean getNoFallback() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getNoFallback
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.ibm.icu.impl.ICUResourceBundle getBundle(com.ibm.icu.impl.ICUResourceBundleReader arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "Invalid format error", "%%ALIAS"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getRootResource, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.URES_IS_TABLE, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.<init>, com.ibm.icu.impl.ICUResourceBundleImpl$ResourceTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected ICUResourceBundle(com.ibm.icu.impl.ICUResourceBundle$WholeBundle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ICUResourceBundle(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.key, com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle.container, com.ibm.icu.impl.ICUResourceBundle.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static com.ibm.icu.impl.ICUResourceBundle getAliasedResource(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String[] arg1, int arg2, java.lang.String arg3, int arg4, java.util.HashMap arg5, com.ibm.icu.util.UResourceBundle arg6) {
        // Байткод инструкций: 275
        // Строковые константы: "Circular references in the res...", "", "ICUDATA" и еще 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getAlias, java.util.HashMap.<init>, java.util.HashMap.get, java.lang.IllegalArgumentException.<init>, java.util.HashMap.put и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.loader, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.reader, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Set getTopLevelKeySet() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.topLevelKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTopLevelKeySet(java.util.Set arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.wholeBundle, com.ibm.icu.impl.ICUResourceBundle$WholeBundle.topLevelKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Enumeration handleGetKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.handleKeySet, java.util.Collections.enumeration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isTopLevelResource() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.UResourceBundle findTopLevel(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findTopLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.UResourceBundle findTopLevel(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findTopLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.UResourceBundle getParent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.EnumMap access$100(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.createULocaleList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$200(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.createLocaleNameSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$300(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.createFullLocaleNameSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$500(com.ibm.icu.impl.ICUResourceBundle arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getNoFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.ibm.icu.impl.ICUResourceBundle access$600(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3, com.ibm.icu.impl.ICUResourceBundle$OpenType arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.instantiateBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.localeIDStartsWithLangSubtag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
