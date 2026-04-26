package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RelativeDateTimeFormatter$RelDateTimeDataSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class RelativeDateTimeFormatter$RelDateTimeDataSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    java.util.EnumMap qualitativeUnitMap;
    java.util.EnumMap styleRelUnitPatterns;
    java.lang.StringBuilder field62;
    int pastFutureIndex;
    com.ibm.icu.text.RelativeDateTimeFormatter$Style style;
    com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit unit;

    // ========== МЕТОДЫ ==========

    private com.ibm.icu.text.RelativeDateTimeFormatter$Style styleFromKey(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "-short", "-narrow"
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.endsWith
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Style.SHORT, com.ibm.icu.text.RelativeDateTimeFormatter$Style.NARROW, com.ibm.icu.text.RelativeDateTimeFormatter$Style.LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.RelativeDateTimeFormatter$Style styleFromAlias(com.ibm.icu.impl.UResource$Value arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "-short", "-narrow"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getAliasString, java.lang.String.endsWith
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Style.SHORT, com.ibm.icu.text.RelativeDateTimeFormatter$Style.NARROW, com.ibm.icu.text.RelativeDateTimeFormatter$Style.LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int styleSuffixLength(com.ibm.icu.text.RelativeDateTimeFormatter$Style arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter$Style.ordinal
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$1.$SwitchMap$com$ibm$icu$text$RelativeDateTimeFormatter$Style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void consumeTableRelative(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 126
        // Строковые константы: "0"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Value.getType, com.ibm.icu.impl.UResource$Value.getString, java.util.EnumMap.get и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.style, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.unit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit.relUnit, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void consumeTableRelativeTime(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "past", "future"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.consumeTimeDetail
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.unit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit.relUnit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.pastFutureIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void consumeTimeDetail(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, java.util.EnumMap.get, java.util.EnumMap.<init>, java.util.EnumMap.put, com.ibm.icu.impl.UResource$Table.getKeyAndValue и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.styleRelUnitPatterns, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.style, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.unit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit.relUnit, com.ibm.icu.impl.StandardPlural.COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handlePlainDirection(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.EnumMap.get, java.util.EnumMap.<init>, java.util.EnumMap.put, com.ibm.icu.impl.UResource$Value.toString и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.unit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit.absUnit, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.style, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void consumeTimeUnit(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "dn", "relative", "relativeTime"
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.impl.UResource$Value.getType, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.handlePlainDirection и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleAlias(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 78
        // Строковые константы: "Invalid style fallback from ", " to itself", "Inconsistent style fallback fo..." и еще 1
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.styleFromKey, com.ibm.icu.impl.UResource$Key.length, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.styleSuffixLength, com.ibm.icu.impl.UResource$Key.substring, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink$DateTimeUnit.access$200 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getType, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.handleAlias, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.styleFromKey и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.style, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RelativeDateTimeFormatter$RelDateTimeDataSink() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>, java.util.EnumMap.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.styleRelUnitPatterns, com.ibm.icu.text.RelativeDateTimeFormatter$RelDateTimeDataSink.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
