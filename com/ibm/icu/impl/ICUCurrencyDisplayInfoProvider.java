package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUCurrencyDisplayInfoProvider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICUCurrencyDisplayInfoProvider implements com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider {

    // ========== ПОЛЯ ==========
    private volatile com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo currencyDisplayInfoCache;

    // ========== МЕТОДЫ ==========

    public ICUCurrencyDisplayInfoProvider() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider.currencyDisplayInfoCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfo getInstance(com.ibm.icu.util.ULocale arg0, boolean arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.util.ULocale.equals, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider.currencyDisplayInfoCache, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.locale, com.ibm.icu.impl.ICUCurrencyDisplayInfoProvider$ICUCurrencyDisplayInfo.fallback, com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_DEFAULT_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasData() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
