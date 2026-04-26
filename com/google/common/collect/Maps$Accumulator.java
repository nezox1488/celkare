package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$Accumulator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$Accumulator {

    // ========== ПОЛЯ ==========
    private final java.util.function.BinaryOperator mergeFunction;
    private java.util.EnumMap map;

    // ========== МЕТОДЫ ==========

    Maps$Accumulator(java.util.function.BinaryOperator arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.Maps$Accumulator.map, com.google.common.collect.Maps$Accumulator.mergeFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void put(java.lang.Enum arg0, java.lang.Object arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Enum.getDeclaringClass, java.util.EnumMap.<init>, java.util.EnumMap.merge
        // Доступ к полям: com.google.common.collect.Maps$Accumulator.map, com.google.common.collect.Maps$Accumulator.mergeFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.Maps$Accumulator combine(com.google.common.collect.Maps$Accumulator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.EnumMap.forEach
        // Доступ к полям: com.google.common.collect.Maps$Accumulator.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMap toImmutableMap() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableMap.of, com.google.common.collect.ImmutableEnumMap.asImmutable
        // Доступ к полям: com.google.common.collect.Maps$Accumulator.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
