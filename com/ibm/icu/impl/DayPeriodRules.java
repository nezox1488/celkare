package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/DayPeriodRules.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DayPeriodRules {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData DATA;
    private boolean hasMidnight;
    private boolean hasNoon;
    private com.ibm.icu.impl.DayPeriodRules$DayPeriod[] dayPeriodForHour;

    // ========== МЕТОДЫ ==========

    private DayPeriodRules() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.hasMidnight, com.ibm.icu.impl.DayPeriodRules.hasNoon, com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.DayPeriodRules getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "root"
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, java.lang.String.isEmpty, java.util.Map.get, com.ibm.icu.util.ULocale.getFallback, java.lang.Integer.intValue
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.DATA, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.localesToRuleSetNumMap, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getMidPointForDayPeriod(com.ibm.icu.impl.DayPeriodRules$DayPeriod arg0) {
        // Байткод инструкций: 33
        // Числовые константы: 2.0, 12.0, 24.0, 24.0
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules.getStartHourForDayPeriod, com.ibm.icu.impl.DayPeriodRules.getEndHourForDayPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData loadData() {
        // Байткод инструкций: 40
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "dayPeriods", "rules" и еще 1
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.<init>, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesCountSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.maxRuleSetNum, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getStartHourForDayPeriod(com.ibm.icu.impl.DayPeriodRules$DayPeriod arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriod.MIDNIGHT, com.ibm.icu.impl.DayPeriodRules$DayPeriod.NOON, com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getEndHourForDayPeriod(com.ibm.icu.impl.DayPeriodRules$DayPeriod arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriod.MIDNIGHT, com.ibm.icu.impl.DayPeriodRules$DayPeriod.NOON, com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasMidnight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.hasMidnight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNoon() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.hasNoon
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.DayPeriodRules$DayPeriod getDayPeriodForHour(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void add(int arg0, int arg1, com.ibm.icu.impl.DayPeriodRules$DayPeriod arg2) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int parseSetNum(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "set", "Set number should start with "..."
        // Вызовы методов: java.lang.String.startsWith, com.ibm.icu.util.ICUException.<init>, java.lang.String.substring, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules.parseSetNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    DayPeriodRules(com.ibm.icu.impl.DayPeriodRules$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.impl.DayPeriodRules$DayPeriod[] access$400(com.ibm.icu.impl.DayPeriodRules arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.dayPeriodForHour
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$502(com.ibm.icu.impl.DayPeriodRules arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.hasMidnight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$602(com.ibm.icu.impl.DayPeriodRules arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules.hasNoon
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$700(com.ibm.icu.impl.DayPeriodRules arg0, int arg1, int arg2, com.ibm.icu.impl.DayPeriodRules$DayPeriod arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
