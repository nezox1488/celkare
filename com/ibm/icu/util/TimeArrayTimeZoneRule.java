package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TimeArrayTimeZoneRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeArrayTimeZoneRule extends com.ibm.icu.util.TimeZoneRule {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1117109130077415245;
    private final long[] startTimes;
    private final int timeType;

    // ========== МЕТОДЫ ==========

    public TimeArrayTimeZoneRule(java.lang.String arg0, int arg1, int arg2, long[] arg3, int arg4) {
        // Байткод инструкций: 29
        // Строковые константы: "No start times are specified."
        // Вызовы методов: com.ibm.icu.util.TimeZoneRule.<init>, java.lang.IllegalArgumentException.<init>, [J.clone, java.util.Arrays.sort
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes, com.ibm.icu.util.TimeArrayTimeZoneRule.timeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[] getStartTimes() {
        // Байткод инструкций: 5
        // Вызовы методов: [J.clone
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTimeType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.timeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Date getFirstStart(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.TimeArrayTimeZoneRule.getUTC, java.util.Date.<init>
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getFinalStart(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.TimeArrayTimeZoneRule.getUTC, java.util.Date.<init>
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNextStart(long arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.util.TimeArrayTimeZoneRule.getUTC, java.util.Date.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getPreviousStart(long arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.TimeArrayTimeZoneRule.getUTC, java.util.Date.<init>
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEquivalentTo(com.ibm.icu.util.TimeZoneRule arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Arrays.equals, com.ibm.icu.util.TimeZoneRule.isEquivalentTo
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.timeType, com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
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

    private long getUTC(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.timeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: ", timeType=", ", startTimes=[", ", " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.TimeZoneRule.toString, java.lang.StringBuilder.append, java.lang.Long.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.util.TimeArrayTimeZoneRule.timeType, com.ibm.icu.util.TimeArrayTimeZoneRule.startTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
