package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Currency.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Currency extends com.ibm.icu.util.MeasureUnit {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5839973855554750484;
    private static final boolean DEBUG;
    private static com.ibm.icu.impl.ICUCache CURRENCY_NAME_CACHE;
    public static final int SYMBOL_NAME = 0;
    public static final int LONG_NAME = 1;
    public static final int PLURAL_LONG_NAME = 2;
    public static final int NARROW_SYMBOL_NAME = 3;
    private static com.ibm.icu.util.Currency$ServiceShim shim;
    private static final com.ibm.icu.impl.CacheBase regionCurrencyCache;
    private static final com.ibm.icu.util.ULocale UND;
    private static final java.lang.String[] EMPTY_STRING_ARRAY;
    private static final int[] POW10;
    private static java.lang.ref.SoftReference ALL_TENDER_CODES;
    private static java.lang.ref.SoftReference ALL_CODES_AS_SET;
    private final java.lang.String isoCode;

    // ========== МЕТОДЫ ==========

    private static com.ibm.icu.util.Currency$ServiceShim getShim() {
        // Байткод инструкций: 28
        // Строковые константы: "com.ibm.icu.util.CurrencyServi..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.newInstance, java.lang.Exception.printStackTrace, java.lang.Exception.getMessage, java.lang.RuntimeException.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.shim, com.ibm.icu.util.Currency.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Currency getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Currency.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Currency getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "currency"
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, com.ibm.icu.util.Currency.getInstance, com.ibm.icu.util.Currency.createCurrency, com.ibm.icu.util.Currency$ServiceShim.createInstance
        // Доступ к полям: com.ibm.icu.util.Currency.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableCurrencyCodes(com.ibm.icu.util.ULocale arg0, java.util.Date arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.ULocale.getRegionForSupplementalData, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.onDate, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.withRegion, com.ibm.icu.util.Currency.getTenderCurrencies, java.util.List.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableCurrencyCodes(java.util.Locale arg0, java.util.Date arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Currency.getAvailableCurrencyCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getAvailableCurrencies() {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.all, com.ibm.icu.text.CurrencyMetaInfo.currencies, java.util.List.size, java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.Currency createCurrency(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ULocale.getRegionForSupplementalData, com.ibm.icu.impl.CacheBase.getInstance
        // Доступ к полям: com.ibm.icu.util.Currency.regionCurrencyCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.Currency loadCurrency(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.onRegion, com.ibm.icu.text.CurrencyMetaInfo.currencies, java.util.List.isEmpty, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Currency getInstance(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "The input currency code is nul...", "The input currency code is not...", "currency"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.util.Currency.isAlpha3Code, java.lang.IllegalArgumentException.<init>, java.lang.String.toUpperCase, com.ibm.icu.util.MeasureUnit.internalGetInstance
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAlpha3Code(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.util.Currency fromJavaCurrency(java.util.Currency arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Currency.getCurrencyCode, com.ibm.icu.util.Currency.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Currency toJavaCurrency() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Currency.getCurrencyCode, java.util.Currency.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object registerInstance(com.ibm.icu.util.Currency arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Currency.getShim, com.ibm.icu.util.Currency$ServiceShim.registerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "registryKey must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.Currency$ServiceShim.unregister
        // Доступ к полям: com.ibm.icu.util.Currency.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.util.Currency$ServiceShim.getAvailableLocales
        // Доступ к полям: com.ibm.icu.util.Currency.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.util.Currency$ServiceShim.getAvailableULocales
        // Доступ к полям: com.ibm.icu.util.Currency.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String[] getKeywordValuesForLocale(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, boolean arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "currency"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.util.Currency.getAllTenderCurrencies, java.util.List.toArray, com.ibm.icu.util.ULocale.equals, com.ibm.icu.util.ULocale.getRegionForSupplementalData
        // Доступ к полям: com.ibm.icu.util.Currency.EMPTY_STRING_ARRAY, com.ibm.icu.util.Currency.UND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCurrencyCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumericCode() {
        // Байткод инструкций: 27
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "currencyNumericCodes", "codeMap"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getInt
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSymbol() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Currency.getSymbol
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSymbol(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Currency.getSymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSymbol(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Currency.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(java.util.Locale arg0, int arg1, boolean[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Currency.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(com.ibm.icu.util.ULocale arg0, int arg1, boolean[] arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "bad name style: "
        // Вызовы методов: com.ibm.icu.text.CurrencyDisplayNames.getInstance, com.ibm.icu.text.CurrencyDisplayNames.getSymbol, com.ibm.icu.text.CurrencyDisplayNames.getNarrowSymbol, com.ibm.icu.text.CurrencyDisplayNames.getName, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(java.util.Locale arg0, int arg1, java.lang.String arg2, boolean[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Currency.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(com.ibm.icu.util.ULocale arg0, int arg1, java.lang.String arg2, boolean[] arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.Currency.getName, com.ibm.icu.text.CurrencyDisplayNames.getInstance, com.ibm.icu.text.CurrencyDisplayNames.getPluralName
        // Доступ к полям: com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.util.Currency.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Currency.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String parse(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, int arg2, java.text.ParsePosition arg3) {
        // Байткод инструкций: 69
        // Вызовы методов: com.ibm.icu.util.Currency.getCurrencyTrieVec, java.util.List.get, com.ibm.icu.util.Currency$CurrencyNameResultHandler.<init>, java.text.ParsePosition.getIndex, com.ibm.icu.impl.TextTrieMap.find и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.TextTrieMap getParsingTrie(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.Currency.getCurrencyTrieVec, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List getCurrencyTrieVec(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.impl.ICUCache.get, com.ibm.icu.impl.TextTrieMap.<init>, java.util.ArrayList.<init>, java.util.List.add, com.ibm.icu.util.Currency.setupCurrencyTrieVec
        // Доступ к полям: com.ibm.icu.util.Currency.CURRENCY_NAME_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void setupCurrencyTrieVec(com.ibm.icu.util.ULocale arg0, java.util.List arg1) {
        // Байткод инструкций: 109
        // Вызовы методов: java.util.List.get, com.ibm.icu.text.CurrencyDisplayNames.getInstance, com.ibm.icu.text.CurrencyDisplayNames.symbolMap, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultFractionDigits() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Currency.getDefaultFractionDigits
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyUsage.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDefaultFractionDigits(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo.currencyDigits
        // Доступ к полям: com.ibm.icu.util.Currency.subType, com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits.fractionDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getRoundingIncrement() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Currency.getRoundingIncrement
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyUsage.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getRoundingIncrement(com.ibm.icu.util.Currency$CurrencyUsage arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo.currencyDigits
        // Доступ к полям: com.ibm.icu.util.Currency.subType, com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits.roundingIncrement, com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits.fractionDigits, com.ibm.icu.util.Currency.POW10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Currency(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "currency"
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.isoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized java.util.List getAllTenderCurrencies() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.ref.SoftReference.get, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.all, com.ibm.icu.util.Currency.getTenderCurrencies, java.util.Collections.unmodifiableList, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.ALL_TENDER_CODES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized java.util.Set getAllCurrenciesAsSet() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.ref.SoftReference.get, com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.all, com.ibm.icu.text.CurrencyMetaInfo.currencies, java.util.HashSet.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.ALL_CODES_AS_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAvailable(java.lang.String arg0, java.util.Date arg1, java.util.Date arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "To is before from"
        // Вызовы методов: com.ibm.icu.util.Currency.isAlpha3Code, java.util.Date.after, java.lang.IllegalArgumentException.<init>, java.lang.String.toUpperCase, com.ibm.icu.util.Currency.getAllCurrenciesAsSet и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.List getTenderCurrencies(com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.getInstance, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.withTender, com.ibm.icu.text.CurrencyMetaInfo.currencies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.MeasureUnit$MeasureUnitProxy.<init>
        // Доступ к полям: com.ibm.icu.util.Currency.type, com.ibm.icu.util.Currency.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Currency.getInstance
        // Доступ к полям: com.ibm.icu.util.Currency.isoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.Currency access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.Currency.loadCurrency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
