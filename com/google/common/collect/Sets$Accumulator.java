package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$Accumulator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Sets$Accumulator {

    // ========== ПОЛЯ ==========
    static final java.util.stream.Collector TO_IMMUTABLE_ENUM_SET;
    private java.util.EnumSet set;

    // ========== МЕТОДЫ ==========

    private Sets$Accumulator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(java.lang.Enum arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.EnumSet.of, java.util.EnumSet.add
        // Доступ к полям: com.google.common.collect.Sets$Accumulator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.Sets$Accumulator combine(com.google.common.collect.Sets$Accumulator arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.EnumSet.addAll
        // Доступ к полям: com.google.common.collect.Sets$Accumulator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSet toImmutableSet() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableEnumSet.asImmutable
        // Доступ к полям: com.google.common.collect.Sets$Accumulator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
