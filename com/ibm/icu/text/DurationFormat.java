package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DurationFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class DurationFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2076961954727774282;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.DurationFormat getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DurationFormat() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DurationFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.DurationFormat.setLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String formatDurationFromNowTo(java.util.Date arg0);

    public abstract java.lang.String formatDurationFromNow(long arg0);

    public abstract java.lang.String formatDurationFrom(long arg0, long arg1);

}
