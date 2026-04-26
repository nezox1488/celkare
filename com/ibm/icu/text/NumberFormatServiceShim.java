package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumberFormatServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NumberFormatServiceShim extends com.ibm.icu.text.NumberFormat$NumberFormatShim {

    // ========== ПОЛЯ ==========
    private static com.ibm.icu.impl.ICULocaleService service;

    // ========== МЕТОДЫ ==========

    NumberFormatServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.NumberFormat$NumberFormatShim.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.impl.ICULocaleService.getAvailableLocales
        // Доступ к полям: com.ibm.icu.text.NumberFormatServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.impl.ICULocaleService.getAvailableULocales
        // Доступ к полям: com.ibm.icu.text.NumberFormatServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object registerFactory(com.ibm.icu.text.NumberFormat$NumberFormatFactory arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.NumberFormatServiceShim$NFFactory.<init>, com.ibm.icu.impl.ICULocaleService.registerFactory
        // Доступ к полям: com.ibm.icu.text.NumberFormatServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.unregisterFactory
        // Доступ к полям: com.ibm.icu.text.NumberFormatServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.ibm.icu.text.NumberFormat createInstance(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "Unable to construct NumberForm...", "", ""
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.get, java.util.MissingResourceException.<init>, com.ibm.icu.text.NumberFormat.clone, com.ibm.icu.util.Currency.getInstance, com.ibm.icu.text.NumberFormat.setCurrency и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormatServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
