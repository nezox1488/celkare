package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    final boolean noRoot;
    final com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable entrypointTable;
    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData formattingData;
    java.lang.String[] pluralsData;
    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData parsingData;
    java.util.Map unitPatterns;
    com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo spacingInfo;
    com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol narrowSymbol;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink(boolean arg0, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.formattingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.pluralsData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.parsingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.unitPatterns, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.spacingInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable.ordinal, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeTopTable, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeCurrenciesEntry, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeCurrencyPluralsEntry, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeCurrenciesNarrowEntry
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.noRoot, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$1.$SwitchMap$com$ibm$icu$impl$ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink$EntrypointTable, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.entrypointTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void consumeTopTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "Currencies", "Currencies%variant", "CurrencyPlurals"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeCurrenciesTable, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.consumeCurrenciesVariantTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrenciesTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "Unexpected data type in Curren..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.UResource$Value.getType и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.parsingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.symbolToIsoCode, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.nameToIsoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrenciesEntry(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 115
        // Строковые константы: "Unexpected data type in Curren..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.UResource$Value.getType, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.formattingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.symbol, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.displayName, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$FormattingData.formatInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrenciesNarrowEntry(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getString
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.narrowSymbol, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$NarrowSymbol.narrowSymbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrenciesVariantTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.UResource$Value.getString
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.parsingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.symbolToIsoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrencyPluralsTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 71
        // Строковые константы: "Could not make StandardPlural ..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.StandardPlural.orNullFromString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.parsingData, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$ParsingData.nameToIsoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrencyPluralsEntry(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Could not make StandardPlural ..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.StandardPlural.orNullFromString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.pluralsData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrencySpacingTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "beforeCurrency", "afterCurrency", "currencyMatch" и еще 2
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.impl.UResource$Value.getString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.spacingInfo, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo$SpacingType.BEFORE, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo.hasBeforeCurrency, com.ibm.icu.impl.CurrencyData$CurrencySpacingInfo$SpacingType.AFTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void consumeCurrencyUnitPatternsTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.$assertionsDisabled, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo$CurrencySink.unitPatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
