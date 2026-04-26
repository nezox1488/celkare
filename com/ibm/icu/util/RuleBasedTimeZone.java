package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/RuleBasedTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RuleBasedTimeZone extends com.ibm.icu.util.BasicTimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7580833058949327935;
    private final com.ibm.icu.util.InitialTimeZoneRule initialRule;
    private java.util.List historicRules;
    private com.ibm.icu.util.AnnualTimeZoneRule[] finalRules;
    private transient java.util.List historicTransitions;
    private transient boolean upToDate;
    private volatile transient boolean isFrozen;

    // ========== МЕТОДЫ ==========

    public RuleBasedTimeZone(java.lang.String arg0, com.ibm.icu.util.InitialTimeZoneRule arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.isFrozen, com.ibm.icu.util.RuleBasedTimeZone.initialRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTransitionRule(com.ibm.icu.util.TimeZoneRule arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "Attempt to modify a frozen Rul...", "Rule must be a transition rule", "Too many final rules"
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.util.TimeZoneRule.isTransitionRule, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.AnnualTimeZoneRule.getEndYear и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.finalRules, com.ibm.icu.util.RuleBasedTimeZone.historicRules, com.ibm.icu.util.RuleBasedTimeZone.upToDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 35
        // Числовые константы: 86400000
        // Вызовы методов: com.ibm.icu.impl.Grego.fieldsToDay, com.ibm.icu.util.RuleBasedTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getOffset(long arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getOffsetFromLocal(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.RuleBasedTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.util.RuleBasedTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "setRawOffset in RuleBasedTimeZ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.RuleBasedTimeZone.getOffset, com.ibm.icu.util.RuleBasedTimeZone.getNextTransition, com.ibm.icu.util.TimeZoneTransition.getTo, com.ibm.icu.util.TimeZoneRule.getDSTSavings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean observesDaylightTime() {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.RuleBasedTimeZone.getOffset, java.util.BitSet.<init>, com.ibm.icu.util.RuleBasedTimeZone.getNextTransition, com.ibm.icu.util.TimeZoneTransition.getTo и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.finalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasSameRules(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 163
        // Вызовы методов: com.ibm.icu.util.InitialTimeZoneRule.isEquivalentTo, com.ibm.icu.util.AnnualTimeZoneRule.isEquivalentTo, java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.initialRule, com.ibm.icu.util.RuleBasedTimeZone.finalRules, com.ibm.icu.util.RuleBasedTimeZone.historicRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules() {
        // Байткод инструкций: 85
        // Вызовы методов: java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.historicRules, com.ibm.icu.util.RuleBasedTimeZone.finalRules, com.ibm.icu.util.RuleBasedTimeZone.initialRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneTransition getNextTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 211
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.complete, java.util.List.get, com.ibm.icu.util.TimeZoneTransition.getTime, java.util.List.size, com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.historicTransitions, com.ibm.icu.util.RuleBasedTimeZone.finalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneTransition getPreviousTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 197
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.complete, java.util.List.get, com.ibm.icu.util.TimeZoneTransition.getTime, java.util.List.size, com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.historicTransitions, com.ibm.icu.util.RuleBasedTimeZone.finalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.isFrozen, com.ibm.icu.util.RuleBasedTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void complete() {
        // Байткод инструкций: 372
        // Строковые константы: "Incomplete final rules"
        // Числовые константы: -184303902528000000, 183882168921600000
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.List.size, java.util.BitSet.<init>, com.ibm.icu.util.TimeZoneRule.getRawOffset, com.ibm.icu.util.TimeZoneRule.getDSTSavings и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.upToDate, com.ibm.icu.util.RuleBasedTimeZone.finalRules, com.ibm.icu.util.RuleBasedTimeZone.historicRules, com.ibm.icu.util.RuleBasedTimeZone.initialRule, com.ibm.icu.util.RuleBasedTimeZone.historicTransitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getOffset(long arg0, boolean arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 111
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.complete, java.util.List.get, com.ibm.icu.util.RuleBasedTimeZone.getTransitionTime, java.util.List.size, com.ibm.icu.util.RuleBasedTimeZone.findRuleInFinal и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.historicTransitions, com.ibm.icu.util.RuleBasedTimeZone.initialRule, com.ibm.icu.util.RuleBasedTimeZone.finalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.util.TimeZoneRule findRuleInFinal(long arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 166
        // Вызовы методов: com.ibm.icu.util.AnnualTimeZoneRule.getRawOffset, com.ibm.icu.util.AnnualTimeZoneRule.getDSTSavings, com.ibm.icu.util.RuleBasedTimeZone.getLocalDelta, com.ibm.icu.util.AnnualTimeZoneRule.getPreviousStart, java.util.Date.after и другие...
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.finalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long getTransitionTime(com.ibm.icu.util.TimeZoneTransition arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.TimeZoneTransition.getFrom, com.ibm.icu.util.TimeZoneRule.getRawOffset, com.ibm.icu.util.TimeZoneRule.getDSTSavings, com.ibm.icu.util.TimeZoneTransition.getTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int getLocalDelta(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 141
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.complete
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.cloneAsThawed, java.util.ArrayList.<init>, [Lcom.ibm.icu.util.AnnualTimeZoneRule;.clone
        // Доступ к полям: com.ibm.icu.util.RuleBasedTimeZone.historicRules, com.ibm.icu.util.RuleBasedTimeZone.finalRules, com.ibm.icu.util.RuleBasedTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.RuleBasedTimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
