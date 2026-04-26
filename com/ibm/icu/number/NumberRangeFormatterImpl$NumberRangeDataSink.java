package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberRangeFormatterImpl$NumberRangeDataSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class NumberRangeFormatterImpl$NumberRangeDataSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    java.lang.String rangePattern;
    java.lang.String approximatelyPattern;
    java.lang.StringBuilder field62;

    // ========== МЕТОДЫ ==========

    NumberRangeFormatterImpl$NumberRangeDataSink(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "range", "approximately"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.hasRangeData, com.ibm.icu.impl.UResource$Value.getString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.sb, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.rangePattern, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.approximatelyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean hasRangeData() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.rangePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean hasApproxData() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.approximatelyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isComplete() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.hasRangeData, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.hasApproxData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void fillInDefaults() {
        // Байткод инструкций: 25
        // Строковые константы: "{0}–{1}", "~{0}"
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.hasRangeData, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.hasApproxData
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.sb, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.rangePattern, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.approximatelyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
