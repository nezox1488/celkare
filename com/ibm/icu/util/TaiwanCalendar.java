package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TaiwanCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TaiwanCalendar extends com.ibm.icu.util.GregorianCalendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2583005278132380631;
    public static final int BEFORE_MINGUO = 0;
    public static final int MINGUO = 1;
    private static final int Taiwan_ERA_START = 1911;
    private static final int GREGORIAN_EPOCH = 1970;

    // ========== МЕТОДЫ ==========

    public TaiwanCalendar() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(java.util.Date arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TaiwanCalendar.<init>, com.ibm.icu.util.TaiwanCalendar.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaiwanCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.util.TaiwanCalendar.newerField, com.ibm.icu.util.TaiwanCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.handleComputeFields, com.ibm.icu.util.TaiwanCalendar.internalGet, com.ibm.icu.util.TaiwanCalendar.internalSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.handleGetLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "roc"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
