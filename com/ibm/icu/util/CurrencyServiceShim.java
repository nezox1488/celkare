package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CurrencyServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CurrencyServiceShim extends com.ibm.icu.util.Currency$ServiceShim {

    // ========== ПОЛЯ ==========
    static final com.ibm.icu.impl.ICULocaleService service;

    // ========== МЕТОДЫ ==========

    CurrencyServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.Currency$ServiceShim.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.impl.ICULocaleService.getAvailableLocales
        // Доступ к полям: com.ibm.icu.util.CurrencyServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.impl.ICULocaleService.getAvailableULocales
        // Доступ к полям: com.ibm.icu.util.CurrencyServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.util.Currency createInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.util.Currency.createCurrency, com.ibm.icu.impl.ICULocaleService.get
        // Доступ к полям: com.ibm.icu.util.CurrencyServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object registerInstance(com.ibm.icu.util.Currency arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.registerObject
        // Доступ к полям: com.ibm.icu.util.CurrencyServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.unregisterFactory
        // Доступ к полям: com.ibm.icu.util.CurrencyServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
