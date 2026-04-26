package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/BasicTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class BasicTimeZone extends com.ibm.icu.util.TimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -3204278532246180932;
    private static final long MILLIS_PER_YEAR = 31536000000;
    public static final int LOCAL_STD = 1;
    public static final int LOCAL_DST = 3;
    public static final int LOCAL_FORMER = 4;
    public static final int LOCAL_LATTER = 12;
    protected static final int STD_DST_MASK = 3;
    protected static final int FORMER_LATTER_MASK = 12;

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.util.TimeZoneTransition getNextTransition(long arg0, boolean arg1);

    public abstract com.ibm.icu.util.TimeZoneTransition getPreviousTransition(long arg0, boolean arg1);

    public boolean hasEquivalentTransitions(com.ibm.icu.util.TimeZone arg0, long arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.hasEquivalentTransitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasEquivalentTransitions(com.ibm.icu.util.TimeZone arg0, long arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 288
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getOffset, com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.util.BasicTimeZone.getNextTransition, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.TimeZoneTransition.getFrom и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules();

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules(long arg0) {
        // Байткод инструкций: 351
        // Строковые константы: "The rule was not found"
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getTimeZoneRules, com.ibm.icu.util.BasicTimeZone.getPreviousTransition, java.util.BitSet.<init>, java.util.LinkedList.<init>, com.ibm.icu.util.TimeZoneTransition.getTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneRule[] getSimpleTimeZoneRulesNear(long arg0) {
        // Байткод инструкций: 463
        // Числовые константы: 31536000000, 2147483647, 31536000000, 2147483647, 2147483647
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.getNextTransition, com.ibm.icu.util.TimeZoneTransition.getFrom, com.ibm.icu.util.TimeZoneRule.getName, com.ibm.icu.util.TimeZoneRule.getRawOffset, com.ibm.icu.util.TimeZoneRule.getDSTSavings и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getOffsetFromLocal(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 5
        // Строковые константы: "Not implemented"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BasicTimeZone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.TimeZone.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BasicTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.TimeZone.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
