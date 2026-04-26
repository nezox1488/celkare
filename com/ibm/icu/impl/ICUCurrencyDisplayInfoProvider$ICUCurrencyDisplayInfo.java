package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo extends com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.util.ULocale locale;
    final boolean fallback;
    private final com.ibm.icu.impl.ICUResourceBundle field55;
    private volatile com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData formattingDataCache;
    private volatile com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol narrowSymbolCache;
    private volatile java.lang.String[] pluralsDataCache;
    private volatile java.lang.ref.SoftReference parsingDataCache;
    private volatile java.util.Map unitPatternsCache;
    private volatile com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo spacingInfoCache;

    // ========== МЕТОДЫ ==========

    public ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.ICUResourceBundle arg1, boolean arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo.<init>, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.formattingDataCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.narrowSymbolCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.pluralsDataCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.parsingDataCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.unitPatternsCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale getULocale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getULocale
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.rb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchFormattingData
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.displayName, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSymbol(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchFormattingData
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.symbol, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getNarrowSymbol(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchNarrowSymbol, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.getSymbol
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol.narrowSymbol, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPluralName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchPluralsData, com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchFormattingData и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.StandardPlural.OTHER, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.displayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map symbolMap() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchParsingData
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.symbolToIsoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map nameMap() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchParsingData
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.nameToIsoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getUnitPatterns() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchUnitPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.CurrencyData$CurrencyFormatInfo getFormatInfo(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchFormattingData
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.formatInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo getSpacingInfo() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fetchSpacingInfo
        // Доступ к полям: com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.hasBeforeCurrency, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.hasAfterCurrency, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData fetchFormattingData(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Currencies/"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.<init>, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.formattingDataCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.isoCode, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.CURRENCIES, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.formattingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol fetchNarrowSymbol(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Currencies%narrow/"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol.<init>, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.narrowSymbolCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol.isoCode, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.CURRENCY_NARROW, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.narrowSymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String[] fetchPluralsData(java.lang.String arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "CurrencyPlurals/"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.pluralsDataCache, com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.CURRENCY_PLURALS, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.pluralsData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData fetchParsingData() {
        // Байткод инструкций: 41
        // Строковые константы: ""
        // Вызовы методов: java.lang.ref.SoftReference.get, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.<init>, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.parsingDataCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.TOP, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.parsingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.rb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map fetchUnitPatterns() {
        // Байткод инструкций: 36
        // Строковые константы: "CurrencyUnitPatterns"
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.unitPatternsCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.CURRENCY_UNIT_PATTERNS, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.unitPatterns, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.rb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo fetchSpacingInfo() {
        // Байткод инструкций: 36
        // Строковые константы: "currencySpacing"
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.<init>, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.spacingInfoCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.CURRENCY_SPACING, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.spacingInfo, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.rb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
