package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/DateTimeRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateTimeRule implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2183055795738051443;
    public static final int DOM = 0;
    public static final int DOW = 1;
    public static final int DOW_GEQ_DOM = 2;
    public static final int DOW_LEQ_DOM = 3;
    public static final int WALL_TIME = 0;
    public static final int STANDARD_TIME = 1;
    public static final int UTC_TIME = 2;
    private final int dateRuleType;
    private final int month;
    private final int dayOfMonth;
    private final int dayOfWeek;
    private final int weekInMonth;
    private final int timeRuleType;
    private final int millisInDay;
    private static final java.lang.String[] DOWSTR;
    private static final java.lang.String[] MONSTR;

    // ========== МЕТОДЫ ==========

    public DateTimeRule(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dateRuleType, com.ibm.icu.util.DateTimeRule.month, com.ibm.icu.util.DateTimeRule.dayOfMonth, com.ibm.icu.util.DateTimeRule.millisInDay, com.ibm.icu.util.DateTimeRule.timeRuleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateTimeRule(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dateRuleType, com.ibm.icu.util.DateTimeRule.month, com.ibm.icu.util.DateTimeRule.weekInMonth, com.ibm.icu.util.DateTimeRule.dayOfWeek, com.ibm.icu.util.DateTimeRule.millisInDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DateTimeRule(int arg0, int arg1, int arg2, boolean arg3, int arg4, int arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dateRuleType, com.ibm.icu.util.DateTimeRule.month, com.ibm.icu.util.DateTimeRule.dayOfMonth, com.ibm.icu.util.DateTimeRule.dayOfWeek, com.ibm.icu.util.DateTimeRule.millisInDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDateRuleType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dateRuleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleMonth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.month
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleDayOfMonth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dayOfMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleDayOfWeek() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleWeekInMonth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.weekInMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getTimeRuleType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.timeRuleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRuleMillisInDay() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.millisInDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 209
        // Строковые константы: ">=", "<=", "WALL" и еще 10
        // Вызовы методов: java.lang.Integer.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.util.DateTimeRule.dateRuleType, com.ibm.icu.util.DateTimeRule.dayOfMonth, com.ibm.icu.util.DateTimeRule.weekInMonth, com.ibm.icu.util.DateTimeRule.DOWSTR, com.ibm.icu.util.DateTimeRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
