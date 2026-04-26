package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/DayPeriodRules$DayPeriodRulesDataSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DayPeriodRules$DayPeriodRulesDataSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData data;
    private int[] cutoffs;
    private int ruleSetNum;
    private com.ibm.icu.impl.DayPeriodRules$DayPeriod period;
    private com.ibm.icu.impl.DayPeriodRules$CutoffType cutoffType;

    // ========== МЕТОДЫ ==========

    private DayPeriodRules$DayPeriodRulesDataSink(com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.cutoffs, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "locales", "rules"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.impl.UResource$Value.getString, com.ibm.icu.impl.DayPeriodRules.access$000 и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.data, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.localesToRuleSetNumMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processRules(com.ibm.icu.impl.UResource$Table arg0, com.ibm.icu.impl.UResource$Key arg1, com.ibm.icu.impl.UResource$Value arg2) {
        // Байткод инструкций: 164
        // Строковые константы: "Unknown day period in data.", "Rules in data don't cover all ..."
        // Вызовы методов: com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.DayPeriodRules.access$000, com.ibm.icu.impl.DayPeriodRules.<init>, com.ibm.icu.impl.UResource$Value.getTable и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.ruleSetNum, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.data, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.rules, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.period, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.cutoffType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addCutoff(com.ibm.icu.impl.DayPeriodRules$CutoffType arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Cutoff type not recognized."
        // Вызовы методов: com.ibm.icu.util.ICUException.<init>, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.parseHour, com.ibm.icu.impl.DayPeriodRules$CutoffType.ordinal
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.cutoffs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDayPeriodForHoursFromCutoffs() {
        // Байткод инструкций: 120
        // Строковые константы: "AT cutoff must only be set for...", "FROM/AFTER cutoffs must have a..."
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules$CutoffType.ordinal, com.ibm.icu.impl.DayPeriodRules.access$502, com.ibm.icu.impl.DayPeriodRules.access$602, com.ibm.icu.util.ICUException.<init>, com.ibm.icu.impl.DayPeriodRules.access$700 и другие...
        // Доступ к полям: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.data, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData.rules, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.ruleSetNum, com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.cutoffs, com.ibm.icu.impl.DayPeriodRules$CutoffType.AT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int parseHour(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: ":00", "Cutoff time must end in ":00".", "Cutoff time must begin with h:..." и еще 1
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.equals, com.ibm.icu.util.ICUException.<init>, java.lang.Integer.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    DayPeriodRules$DayPeriodRulesDataSink(com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesData arg0, com.ibm.icu.impl.DayPeriodRules$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.DayPeriodRules$DayPeriodRulesDataSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
