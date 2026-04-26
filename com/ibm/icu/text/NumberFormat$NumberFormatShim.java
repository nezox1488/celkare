package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumberFormat$NumberFormatShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class NumberFormat$NumberFormatShim {

    // ========== МЕТОДЫ ==========

    NumberFormat$NumberFormatShim() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.Locale[] getAvailableLocales();

    abstract com.ibm.icu.util.ULocale[] getAvailableULocales();

    abstract java.lang.Object registerFactory(com.ibm.icu.text.NumberFormat$NumberFormatFactory arg0);

    abstract boolean unregister(java.lang.Object arg0);

    abstract com.ibm.icu.text.NumberFormat createInstance(com.ibm.icu.util.ULocale arg0, int arg1);

}
