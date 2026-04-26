package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/LocaleDisplayNamesImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocaleDisplayNamesImpl extends com.ibm.icu.text.LocaleDisplayNames {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.util.ULocale locale;
    private final com.ibm.icu.text.LocaleDisplayNames$DialectHandling dialectHandling;
    private final com.ibm.icu.text.DisplayContext capitalization;
    private final com.ibm.icu.text.DisplayContext nameLength;
    private final com.ibm.icu.text.DisplayContext substituteHandling;
    private final com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable langData;
    private final com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable regionData;
    private final java.lang.String separatorFormat;
    private final java.lang.String format;
    private final java.lang.String keyTypeFormat;
    private final char formatOpenParen;
    private final char formatReplaceOpenParen;
    private final char formatCloseParen;
    private final char formatReplaceCloseParen;
    private final com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo currencyDisplayInfo;
    private static final com.ibm.icu.impl.LocaleDisplayNamesImpl$Cache cache;
    private boolean[] capitalizationUsage;
    private static final java.util.Map contextUsageTypeMap;
    private transient com.ibm.icu.text.BreakIterator capitalizationBrkIter;
    private static final com.ibm.icu.text.CaseMap$Title TO_TITLE_WHOLE_STRING_NO_LOWERCASE;

    // ========== МЕТОДЫ ==========

    private static java.lang.String toTitleWholeStringNoLowercase(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale, com.ibm.icu.text.CaseMap$Title.apply
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.TO_TITLE_WHOLE_STRING_NO_LOWERCASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.LocaleDisplayNames$DialectHandling arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$Cache.get
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.DisplayContext[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$Cache.get
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public LocaleDisplayNamesImpl(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.LocaleDisplayNames$DialectHandling arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.<init>
        // Доступ к полям: com.ibm.icu.text.LocaleDisplayNames$DialectHandling.STANDARD_NAMES, com.ibm.icu.text.DisplayContext.STANDARD_NAMES, com.ibm.icu.text.DisplayContext.DIALECT_NAMES, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocaleDisplayNamesImpl(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.DisplayContext[] arg1) {
        // Байткод инструкций: 282
        // Строковые константы: "localeDisplayPattern", "separator", "separator" и еще 12
        // Числовые константы: 65288, 65289, 65339, 65341
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.<init>, com.ibm.icu.text.DisplayContext.type, com.ibm.icu.text.DisplayContext$Type.ordinal, com.ibm.icu.text.DisplayContext.value, com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTables.get и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalizationUsage, com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalizationBrkIter, com.ibm.icu.text.LocaleDisplayNames$DialectHandling.STANDARD_NAMES, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE, com.ibm.icu.text.DisplayContext.LENGTH_FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.LocaleDisplayNames$DialectHandling getDialectHandling() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.dialectHandling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DisplayContext getContext(com.ibm.icu.text.DisplayContext$Type arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.DisplayContext$Type.ordinal
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl$1.$SwitchMap$com$ibm$icu$text$DisplayContext$Type, com.ibm.icu.impl.LocaleDisplayNamesImpl.dialectHandling, com.ibm.icu.text.LocaleDisplayNames$DialectHandling.STANDARD_NAMES, com.ibm.icu.text.DisplayContext.STANDARD_NAMES, com.ibm.icu.text.DisplayContext.DIALECT_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String adjustForUsageAndContext(com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage arg0, java.lang.String arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.isLowerCase, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.ordinal, com.ibm.icu.text.BreakIterator.getSentenceInstance и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalization, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE, com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalizationUsage, com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalizationBrkIter, com.ibm.icu.impl.LocaleDisplayNamesImpl.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String localeDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.localeDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String localeDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.impl.LocaleDisplayNamesImpl.localeDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String localeDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.impl.LocaleDisplayNamesImpl.localeDisplayNameInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String localeDisplayNameInternal(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 398
        // Строковые константы: "und", "="
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, java.lang.String.isEmpty, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.util.ULocale.getVariant и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.dialectHandling, com.ibm.icu.text.LocaleDisplayNames$DialectHandling.DIALECT_NAMES, com.ibm.icu.impl.LocaleDisplayNamesImpl.formatOpenParen, com.ibm.icu.impl.LocaleDisplayNamesImpl.formatReplaceOpenParen, com.ibm.icu.impl.LocaleDisplayNamesImpl.formatCloseParen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String localeIdName(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Languages%short", "Languages"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl.langData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String languageDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "root", "Languages%short", "Languages"
        // Вызовы методов: java.lang.String.equals, java.lang.String.indexOf, com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.substituteHandling, com.ibm.icu.text.DisplayContext.SUBSTITUTE, com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl.langData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String scriptDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "Scripts%stand-alone", "Scripts%short", "Scripts"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, java.lang.String.equals, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.langData, com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scriptDisplayNameInContext(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "Scripts%short", "Scripts"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, java.lang.String.equals, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl.langData, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String scriptDisplayNameInContext(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.scriptDisplayNameInContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String scriptDisplayName(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UScript.getShortName, com.ibm.icu.impl.LocaleDisplayNamesImpl.scriptDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String regionDisplayName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "Countries%short", "Countries"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, java.lang.String.equals, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl.regionData, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.TERRITORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String regionDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.regionDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String variantDisplayName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Variants"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.langData, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.VARIANT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String variantDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.variantDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String keyDisplayName(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Keys"
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.langData, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String keyDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.keyDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String keyValueDisplayName(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "currency", "Types%short", "Types"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.locale.AsciiUtil.toUpperString, com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo.getName, com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTable.get, com.ibm.icu.impl.LocaleDisplayNamesImpl.adjustForUsageAndContext и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.currencyDisplayInfo, com.ibm.icu.impl.LocaleDisplayNamesImpl.nameLength, com.ibm.icu.text.DisplayContext.LENGTH_SHORT, com.ibm.icu.impl.LocaleDisplayNamesImpl.langData, com.ibm.icu.impl.LocaleDisplayNamesImpl$CapitalizationContextUsage.KEYVALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String keyValueDisplayName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.keyValueDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getUiListCompareWholeItems(java.util.Set arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 213
        // Строковые константы: "", ""
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl.getContext, java.util.ArrayList.<init>, java.util.HashMap.<init>, com.ibm.icu.util.ULocale$Builder.<init>, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.util.ULocale$Minimize.FAVOR_SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.LocaleDisplayNames$UiListItem newRow(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.DisplayContext arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.ibm.icu.util.ULocale.minimizeSubtags, com.ibm.icu.util.ULocale.getDisplayName, com.ibm.icu.impl.LocaleDisplayNamesImpl.toTitleWholeStringNoLowercase, com.ibm.icu.text.LocaleDisplayNames$UiListItem.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale$Minimize.FAVOR_SCRIPT, com.ibm.icu.impl.LocaleDisplayNamesImpl.locale, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_UI_LIST_OR_MENU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean haveData(com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTableType arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unknown type: "
        // Вызовы методов: com.ibm.icu.impl.LocaleDisplayNamesImpl$DataTableType.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl$1.$SwitchMap$com$ibm$icu$impl$LocaleDisplayNamesImpl$DataTableType, com.ibm.icu.impl.LocaleDisplayNamesImpl$LangDataTables.impl, com.ibm.icu.impl.LocaleDisplayNamesImpl$RegionDataTables.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.StringBuilder appendWithSep(java.lang.String arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, com.ibm.icu.impl.SimpleFormatterImpl.formatAndReplace
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.separatorFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.contextUsageTypeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.DisplayContext access$200(com.ibm.icu.impl.LocaleDisplayNamesImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalization
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean[] access$300(com.ibm.icu.impl.LocaleDisplayNamesImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.LocaleDisplayNamesImpl.capitalizationUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
