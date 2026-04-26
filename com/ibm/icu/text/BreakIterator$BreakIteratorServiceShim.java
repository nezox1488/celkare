package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BreakIterator$BreakIteratorServiceShim.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class BreakIterator$BreakIteratorServiceShim {

    // ========== МЕТОДЫ ==========

    BreakIterator$BreakIteratorServiceShim() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object registerInstance(com.ibm.icu.text.BreakIterator arg0, com.ibm.icu.util.ULocale arg1, int arg2);

    public abstract boolean unregister(java.lang.Object arg0);

    public abstract java.util.Locale[] getAvailableLocales();

    public abstract com.ibm.icu.util.ULocale[] getAvailableULocales();

    public abstract com.ibm.icu.text.BreakIterator createBreakIterator(com.ibm.icu.util.ULocale arg0, int arg1);

}
