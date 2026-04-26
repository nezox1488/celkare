package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MultimapBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class MultimapBuilder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_EXPECTED_KEYS = 8;

    // ========== МЕТОДЫ ==========

    private MultimapBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys hashKeys() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MultimapBuilder.hashKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys hashKeys(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "expectedKeys"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.MultimapBuilder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys linkedHashKeys() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MultimapBuilder.linkedHashKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys linkedHashKeys(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "expectedKeys"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.MultimapBuilder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys treeKeys() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MultimapBuilder.treeKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys treeKeys(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MultimapBuilder$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys enumKeys(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MultimapBuilder$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.Multimap build();

    public com.google.common.collect.Multimap build(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MultimapBuilder.build, com.google.common.collect.Multimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MultimapBuilder(com.google.common.collect.MultimapBuilder$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MultimapBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
