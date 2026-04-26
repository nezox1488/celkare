package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/AnnualTimeZoneRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AnnualTimeZoneRule extends com.ibm.icu.util.TimeZoneRule {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8870666707791230688;
    public static final int MAX_YEAR = 2147483647;
    private final com.ibm.icu.util.DateTimeRule dateTimeRule;
    private final int startYear;
    private final int endYear;

    // ========== МЕТОДЫ ==========

    public AnnualTimeZoneRule(java.lang.String arg0, int arg1, int arg2, com.ibm.icu.util.DateTimeRule arg3, int arg4, int arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.TimeZoneRule.<init>
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.dateTimeRule, com.ibm.icu.util.AnnualTimeZoneRule.startYear, com.ibm.icu.util.AnnualTimeZoneRule.endYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.DateTimeRule getRule() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.dateTimeRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStartYear() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.startYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndYear() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.endYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Date getStartInYear(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 188
        // Числовые константы: 86400000
        // Вызовы методов: com.ibm.icu.util.DateTimeRule.getDateRuleType, com.ibm.icu.util.DateTimeRule.getRuleMonth, com.ibm.icu.util.DateTimeRule.getRuleDayOfMonth, com.ibm.icu.impl.Grego.fieldsToDay, com.ibm.icu.util.DateTimeRule.getRuleWeekInMonth и другие...
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.startYear, com.ibm.icu.util.AnnualTimeZoneRule.endYear, com.ibm.icu.util.AnnualTimeZoneRule.dateTimeRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getFirstStart(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.AnnualTimeZoneRule.getStartInYear
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.startYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getFinalStart(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.util.AnnualTimeZoneRule.getStartInYear
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.endYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNextStart(long arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.util.AnnualTimeZoneRule.getFirstStart, com.ibm.icu.util.AnnualTimeZoneRule.getStartInYear, java.util.Date.getTime
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.startYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getPreviousStart(long arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.util.AnnualTimeZoneRule.getFinalStart, com.ibm.icu.util.AnnualTimeZoneRule.getStartInYear, java.util.Date.getTime
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.endYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEquivalentTo(com.ibm.icu.util.TimeZoneRule arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.equals, com.ibm.icu.util.TimeZoneRule.isEquivalentTo
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.startYear, com.ibm.icu.util.AnnualTimeZoneRule.endYear, com.ibm.icu.util.AnnualTimeZoneRule.dateTimeRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTransitionRule() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 58
        // Строковые константы: ", rule={", "}", ", startYear=" и еще 2
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.TimeZoneRule.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.util.AnnualTimeZoneRule.dateTimeRule, com.ibm.icu.util.AnnualTimeZoneRule.startYear, com.ibm.icu.util.AnnualTimeZoneRule.endYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
