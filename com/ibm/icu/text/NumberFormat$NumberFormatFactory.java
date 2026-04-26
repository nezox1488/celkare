package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumberFormat$NumberFormatFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class NumberFormat$NumberFormatFactory {

    // ========== ПОЛЯ ==========
    public static final int FORMAT_NUMBER = 0;
    public static final int FORMAT_CURRENCY = 1;
    public static final int FORMAT_PERCENT = 2;
    public static final int FORMAT_SCIENTIFIC = 3;
    public static final int FORMAT_INTEGER = 4;

    // ========== МЕТОДЫ ==========

    public boolean visible() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.util.Set getSupportedLocaleNames();

    public com.ibm.icu.text.NumberFormat createFormat(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale, com.ibm.icu.text.NumberFormat$NumberFormatFactory.createFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.NumberFormat createFormat(java.util.Locale arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberFormat$NumberFormatFactory.createFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected NumberFormat$NumberFormatFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
