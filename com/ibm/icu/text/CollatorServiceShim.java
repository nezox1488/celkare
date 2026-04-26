package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CollatorServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollatorServiceShim extends com.ibm.icu.text.Collator$ServiceShim {

    // ========== ПОЛЯ ==========
    private static com.ibm.icu.impl.ICULocaleService service;

    // ========== МЕТОДЫ ==========

    CollatorServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Collator$ServiceShim.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.Collator getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Could not locate Collator data", "", ""
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.get, java.util.MissingResourceException.<init>, com.ibm.icu.text.Collator.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object registerInstance(com.ibm.icu.text.Collator arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.Collator.setLocale, com.ibm.icu.impl.ICULocaleService.registerObject
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object registerFactory(com.ibm.icu.text.Collator$CollatorFactory arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.CollatorServiceShim$1CFactory.<init>, com.ibm.icu.impl.ICULocaleService.registerFactory
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.unregisterFactory
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 15
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.impl.ICULocaleService.getAvailableLocales
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 15
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.impl.ICULocaleService.getAvailableULocales
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, com.ibm.icu.impl.ICULocaleService.getDisplayName
        // Доступ к полям: com.ibm.icu.text.CollatorServiceShim.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.text.Collator makeInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.Output.<init>, com.ibm.icu.impl.coll.CollationLoader.loadTailoring, com.ibm.icu.text.RuleBasedCollator.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.util.Output.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.Collator access$000(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.CollatorServiceShim.makeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
