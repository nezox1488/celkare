package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/PluralRulesLoader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralRulesLoader extends com.ibm.icu.text.PluralRules$Factory {

    // ========== ПОЛЯ ==========
    private final java.util.Map rulesIdToRules;
    private java.util.Map localeIdToCardinalRulesId;
    private java.util.Map localeIdToOrdinalRulesId;
    private java.util.Map rulesIdToEquivalentULocale;
    private static java.util.Map localeIdToPluralRanges;
    public static final com.ibm.icu.impl.PluralRulesLoader loader;
    private static final com.ibm.icu.text.PluralRanges UNKNOWN_RANGE;

    // ========== МЕТОДЫ ==========

    private PluralRulesLoader() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.rulesIdToRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.getLocaleIdToRulesIdMap, java.util.Map.keySet, java.util.Set.size, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.ibm.icu.text.PluralRules$PluralType.CARDINAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getFunctionalEquivalent(com.ibm.icu.util.ULocale arg0, boolean[] arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.canonicalize, com.ibm.icu.impl.PluralRulesLoader.getLocaleIdToRulesIdMap, java.util.Map.containsKey, com.ibm.icu.impl.PluralRulesLoader.getRulesIdForLocale
        // Доступ к полям: com.ibm.icu.text.PluralRules$PluralType.CARDINAL, com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getLocaleIdToRulesIdMap(com.ibm.icu.text.PluralRules$PluralType arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.checkBuildRulesIdMaps
        // Доступ к полям: com.ibm.icu.text.PluralRules$PluralType.CARDINAL, com.ibm.icu.impl.PluralRulesLoader.localeIdToCardinalRulesId, com.ibm.icu.impl.PluralRulesLoader.localeIdToOrdinalRulesId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getRulesIdToEquivalentULocaleMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.checkBuildRulesIdMaps
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.rulesIdToEquivalentULocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkBuildRulesIdMaps() {
        // Байткод инструкций: 158
        // Строковые константы: "locales", "locales_ordinals"
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.getPluralBundle, com.ibm.icu.util.UResourceBundle.get, java.util.TreeMap.<init>, java.util.HashMap.<init>, com.ibm.icu.util.UResourceBundle.getSize и другие...
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.localeIdToCardinalRulesId, com.ibm.icu.impl.PluralRulesLoader.localeIdToOrdinalRulesId, com.ibm.icu.impl.PluralRulesLoader.rulesIdToEquivalentULocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getRulesIdForLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "_"
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.getLocaleIdToRulesIdMap, com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.canonicalize, java.util.Map.get, java.lang.String.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules getRulesForRulesId(java.lang.String arg0) {
        // Байткод инструкций: 139
        // Строковые константы: "rules", "; ", ": "
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, com.ibm.icu.impl.PluralRulesLoader.getPluralBundle, com.ibm.icu.util.UResourceBundle.get, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.rulesIdToRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.UResourceBundle getPluralBundle() throws java.util.MissingResourceException {
        // Байткод инструкций: 6
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "plurals"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules forLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.getRulesIdForLocale, java.lang.String.trim, java.lang.String.length, com.ibm.icu.impl.PluralRulesLoader.getRulesForRulesId
        // Доступ к полям: com.ibm.icu.text.PluralRules.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasOverride(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRanges getPluralRanges(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "_"
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.canonicalize, java.util.Map.get, java.lang.String.lastIndexOf, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.localeIdToPluralRanges, com.ibm.icu.impl.PluralRulesLoader.UNKNOWN_RANGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPluralRangesAvailable(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.PluralRulesLoader.getPluralRanges
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.UNKNOWN_RANGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
