package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Collator$ServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class Collator$ServiceShim {

    // ========== МЕТОДЫ ==========

    Collator$ServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.ibm.icu.text.Collator getInstance(com.ibm.icu.util.ULocale arg0);

    abstract java.lang.Object registerInstance(com.ibm.icu.text.Collator arg0, com.ibm.icu.util.ULocale arg1);

    abstract java.lang.Object registerFactory(com.ibm.icu.text.Collator$CollatorFactory arg0);

    abstract boolean unregister(java.lang.Object arg0);

    abstract java.util.Locale[] getAvailableLocales();

    abstract com.ibm.icu.util.ULocale[] getAvailableULocales();

    abstract java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1);

}
