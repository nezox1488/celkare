package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Currency$ServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class Currency$ServiceShim {

    // ========== МЕТОДЫ ==========

    Currency$ServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.ibm.icu.util.ULocale[] getAvailableULocales();

    abstract java.util.Locale[] getAvailableLocales();

    abstract com.ibm.icu.util.Currency createInstance(com.ibm.icu.util.ULocale arg0);

    abstract java.lang.Object registerInstance(com.ibm.icu.util.Currency arg0, com.ibm.icu.util.ULocale arg1);

    abstract boolean unregister(java.lang.Object arg0);

}
