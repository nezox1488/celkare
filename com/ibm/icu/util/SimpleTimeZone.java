package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/SimpleTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleTimeZone extends com.ibm.icu.util.BasicTimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7034676239311322769;
    public static final int WALL_TIME = 0;
    public static final int STANDARD_TIME = 1;
    public static final int UTC_TIME = 2;
    private static final byte[] staticMonthLength;
    private static final int DOM_MODE = 1;
    private static final int DOW_IN_MONTH_MODE = 2;
    private static final int DOW_GE_DOM_MODE = 3;
    private static final int DOW_LE_DOM_MODE = 4;
    private int raw;
    private int dst;
    private com.ibm.icu.util.STZInfo xinfo;
    private int startMonth;
    private int startDay;
    private int startDayOfWeek;
    private int startTime;
    private int startTimeMode;
    private int endTimeMode;
    private int endMonth;
    private int endDay;
    private int endDayOfWeek;
    private int endTime;
    private int startYear;
    private boolean useDaylight;
    private int startMode;
    private int endMode;
    private transient boolean transitionRulesInitialized;
    private transient com.ibm.icu.util.InitialTimeZoneRule initialRule;
    private transient com.ibm.icu.util.TimeZoneTransition firstTransition;
    private transient com.ibm.icu.util.AnnualTimeZoneRule stdRule;
    private transient com.ibm.icu.util.AnnualTimeZoneRule dstRule;
    private volatile transient boolean isFrozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SimpleTimeZone(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Числовые константы: 3600000, 3600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.util.SimpleTimeZone.construct
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.xinfo, com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleTimeZone(int arg0, java.lang.String arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 27
        // Числовые константы: 3600000, 3600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.util.SimpleTimeZone.construct
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.xinfo, com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleTimeZone(int arg0, java.lang.String arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12) {
        // Байткод инструкций: 27
        // Числовые константы: 3600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.util.SimpleTimeZone.construct
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.xinfo, com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleTimeZone(int arg0, java.lang.String arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) {
        // Байткод инструкций: 27
        // Числовые константы: 3600000
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.util.SimpleTimeZone.construct
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.xinfo, com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setID(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.BasicTimeZone.setID
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setStartYear(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo
        // Доступ к полям: com.ibm.icu.util.STZInfo.sy, com.ibm.icu.util.SimpleTimeZone.startYear, com.ibm.icu.util.SimpleTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStartRule(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 26
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setStart, com.ibm.icu.util.SimpleTimeZone.setStartRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setStartRule(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.AssertionError.<init>, com.ibm.icu.util.SimpleTimeZone.decodeStartRule
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.$assertionsDisabled, com.ibm.icu.util.SimpleTimeZone.startMonth, com.ibm.icu.util.SimpleTimeZone.startDay, com.ibm.icu.util.SimpleTimeZone.startDayOfWeek, com.ibm.icu.util.SimpleTimeZone.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStartRule(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setStart, com.ibm.icu.util.SimpleTimeZone.setStartRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStartRule(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 34
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setStart, com.ibm.icu.util.SimpleTimeZone.setStartRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEndRule(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 26
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setEnd, com.ibm.icu.util.SimpleTimeZone.setEndRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEndRule(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setEnd, com.ibm.icu.util.SimpleTimeZone.setEndRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEndRule(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.SimpleTimeZone.getSTZInfo, com.ibm.icu.util.STZInfo.setEnd, com.ibm.icu.util.SimpleTimeZone.setEndRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setEndRule(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.AssertionError.<init>, com.ibm.icu.util.SimpleTimeZone.setEndRule
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setEndRule(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.AssertionError.<init>, com.ibm.icu.util.SimpleTimeZone.decodeEndRule
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.$assertionsDisabled, com.ibm.icu.util.SimpleTimeZone.endMonth, com.ibm.icu.util.SimpleTimeZone.endDay, com.ibm.icu.util.SimpleTimeZone.endDayOfWeek, com.ibm.icu.util.SimpleTimeZone.endTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDSTSavings(int arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Attempt to modify a frozen Sim..."
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDSTSavings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.dst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.util.STZInfo.applyTo
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.xinfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "SimpleTimeZone: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.SimpleTimeZone.getID, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.STZInfo getSTZInfo() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.STZInfo.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.xinfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Grego.monthLength, com.ibm.icu.util.SimpleTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Grego.monthLength, com.ibm.icu.impl.Grego.previousMonthLength, com.ibm.icu.util.SimpleTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 175
        // Числовые константы: 86400000
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.SimpleTimeZone.compareToRule и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.startYear, com.ibm.icu.util.SimpleTimeZone.startMonth, com.ibm.icu.util.SimpleTimeZone.endMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getOffsetFromLocal(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 127
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.getRawOffset, com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.util.SimpleTimeZone.getOffset, com.ibm.icu.util.SimpleTimeZone.getDSTSavings и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int compareToRule(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        // Байткод инструкций: 181
        // Числовые константы: 86400000, 86400000, 86400000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.useDaylight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean observesDaylightTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.useDaylight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.GregorianCalendar.setTime, com.ibm.icu.util.GregorianCalendar.inDaylightTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void construct(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.decodeRules, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.startMonth, com.ibm.icu.util.SimpleTimeZone.startDay, com.ibm.icu.util.SimpleTimeZone.startDayOfWeek, com.ibm.icu.util.SimpleTimeZone.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeRules() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.decodeStartRule, com.ibm.icu.util.SimpleTimeZone.decodeEndRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeStartRule() {
        // Байткод инструкций: 142
        // Числовые константы: 86400000, 86400000
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.startDay, com.ibm.icu.util.SimpleTimeZone.endDay, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.startMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeEndRule() {
        // Байткод инструкций: 142
        // Числовые константы: 86400000, 86400000
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.startDay, com.ibm.icu.util.SimpleTimeZone.endDay, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.endMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 117
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.SimpleTimeZone.getID, com.ibm.icu.util.SimpleTimeZone.idEquals и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.startMode, com.ibm.icu.util.SimpleTimeZone.startMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean idEquals(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 140
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.hashCode и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.startMode, com.ibm.icu.util.SimpleTimeZone.startMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.isFrozen, com.ibm.icu.util.SimpleTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasSameRules(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 107
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.raw, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.dst, com.ibm.icu.util.SimpleTimeZone.startMode, com.ibm.icu.util.SimpleTimeZone.startMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZoneTransition getNextTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 93
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.initTransitionRules, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset, com.ibm.icu.util.AnnualTimeZoneRule.getDSTSavings, com.ibm.icu.util.AnnualTimeZoneRule.getNextStart и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.firstTransition, com.ibm.icu.util.SimpleTimeZone.stdRule, com.ibm.icu.util.SimpleTimeZone.dstRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneTransition getPreviousTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.initTransitionRules, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset, com.ibm.icu.util.AnnualTimeZoneRule.getDSTSavings, com.ibm.icu.util.AnnualTimeZoneRule.getPreviousStart и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.firstTransition, com.ibm.icu.util.SimpleTimeZone.stdRule, com.ibm.icu.util.SimpleTimeZone.dstRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules() {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.initTransitionRules
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.initialRule, com.ibm.icu.util.SimpleTimeZone.stdRule, com.ibm.icu.util.SimpleTimeZone.dstRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void initTransitionRules() {
        // Байткод инструкций: 311
        // Строковые константы: "(DST)", "(STD)", "(DST)" и еще 1
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.ibm.icu.util.DateTimeRule.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.util.SimpleTimeZone.getID, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.transitionRulesInitialized, com.ibm.icu.util.SimpleTimeZone.useDaylight, com.ibm.icu.util.SimpleTimeZone.startTimeMode, com.ibm.icu.util.SimpleTimeZone.startMode, com.ibm.icu.util.SimpleTimeZone.startMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.cloneAsThawed
        // Доступ к полям: com.ibm.icu.util.SimpleTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
