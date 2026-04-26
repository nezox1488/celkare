package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/JapaneseCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JapaneseCalendar extends com.ibm.icu.util.GregorianCalendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2977189902603704691;
    private static final int GREGORIAN_EPOCH = 1970;
    private static final com.ibm.icu.impl.EraRules ERA_RULES;
    public static final int CURRENT_ERA;
    public static final int MEIJI;
    public static final int TAISHO;
    public static final int SHOWA;
    public static final int HEISEI;
    public static final int REIWA;

    // ========== МЕТОДЫ ==========

    public JapaneseCalendar() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(java.util.Date arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.JapaneseCalendar.<init>, com.ibm.icu.util.JapaneseCalendar.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.JapaneseCalendar.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.JapaneseCalendar.set
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JapaneseCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.JapaneseCalendar.set
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean enableTentativeEra() {
        // Байткод инструкций: 35
        // Строковые константы: "ICU_ENABLE_TENTATIVE_ERA", "ICU_ENABLE_TENTATIVE_ERA", "ICU_ENABLE_TENTATIVE_ERA" и еще 2
        // Вызовы методов: java.lang.System.getProperty, java.lang.System.getenv, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.util.JapaneseCalendar.newerField, com.ibm.icu.util.JapaneseCalendar.internalGet, com.ibm.icu.impl.EraRules.getStartYear
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.ERA_RULES, com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDefaultMonthInYear(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.JapaneseCalendar.internalGet, com.ibm.icu.impl.EraRules.getStartDate, com.ibm.icu.util.GregorianCalendar.getDefaultMonthInYear
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA, com.ibm.icu.util.JapaneseCalendar.ERA_RULES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDefaultDayInMonth(int arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.util.JapaneseCalendar.internalGet, com.ibm.icu.impl.EraRules.getStartDate, com.ibm.icu.util.GregorianCalendar.getDefaultDayInMonth
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA, com.ibm.icu.util.JapaneseCalendar.ERA_RULES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.handleComputeFields, com.ibm.icu.util.JapaneseCalendar.internalGet, com.ibm.icu.impl.EraRules.getEraIndex, com.ibm.icu.util.JapaneseCalendar.internalSet, com.ibm.icu.impl.EraRules.getStartYear
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.ERA_RULES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.EraRules.getNumberOfEras, com.ibm.icu.util.GregorianCalendar.handleGetLimit, com.ibm.icu.impl.EraRules.getStartYear
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.ERA_RULES, com.ibm.icu.util.JapaneseCalendar.CURRENT_ERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "japanese"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean haveDefaultCentury() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getActualMaximum(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.util.JapaneseCalendar.get, com.ibm.icu.impl.EraRules.getNumberOfEras, com.ibm.icu.util.JapaneseCalendar.handleGetLimit, com.ibm.icu.impl.EraRules.getStartDate, com.ibm.icu.impl.EraRules.getStartYear и другие...
        // Доступ к полям: com.ibm.icu.util.JapaneseCalendar.ERA_RULES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
