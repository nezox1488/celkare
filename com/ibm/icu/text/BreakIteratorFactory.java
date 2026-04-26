package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BreakIteratorFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class BreakIteratorFactory extends com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim {

    // ========== ПОЛЯ ==========
    static final com.ibm.icu.impl.ICULocaleService service;
    private static final java.lang.String[] KIND_NAMES;

    // ========== МЕТОДЫ ==========

    BreakIteratorFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BreakIterator$BreakIteratorServiceShim.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object registerInstance(com.ibm.icu.text.BreakIterator arg0, com.ibm.icu.util.ULocale arg1, int arg2) {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: java.text.StringCharacterIterator.<init>, com.ibm.icu.text.BreakIterator.setText, com.ibm.icu.impl.ICULocaleService.registerObject
        // Доступ к полям: com.ibm.icu.text.BreakIteratorFactory.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.impl.ICULocaleService.unregisterFactory
        // Доступ к полям: com.ibm.icu.text.BreakIteratorFactory.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.impl.ICULocaleService.getAvailableLocales
        // Доступ к полям: com.ibm.icu.text.BreakIteratorFactory.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.impl.ICULocaleService.getAvailableULocales
        // Доступ к полям: com.ibm.icu.text.BreakIteratorFactory.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.BreakIterator createBreakIterator(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService.isDefault, com.ibm.icu.text.BreakIteratorFactory.createBreakInstance, com.ibm.icu.impl.ICULocaleService.get, com.ibm.icu.text.BreakIterator.setLocale
        // Доступ к полям: com.ibm.icu.text.BreakIteratorFactory.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.BreakIterator createBreakInstance(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 143
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "lb", "strict" и еще 9
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.util.ULocale.getKeywordValue, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_ROOT, com.ibm.icu.text.BreakIteratorFactory.KIND_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.BreakIterator access$000(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIteratorFactory.createBreakInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
