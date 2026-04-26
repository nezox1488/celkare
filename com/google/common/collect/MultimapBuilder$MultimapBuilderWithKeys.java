package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MultimapBuilder$MultimapBuilderWithKeys.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class MultimapBuilder$MultimapBuilderWithKeys {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_EXPECTED_VALUES_PER_KEY = 2;

    // ========== МЕТОДЫ ==========

    MultimapBuilder$MultimapBuilderWithKeys() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.Map createMap();

    public com.google.common.collect.MultimapBuilder$ListMultimapBuilder arrayListValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.arrayListValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$ListMultimapBuilder arrayListValues(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "expectedValuesPerKey"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$ListMultimapBuilder linkedListValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SetMultimapBuilder hashSetValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.hashSetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SetMultimapBuilder hashSetValues(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "expectedValuesPerKey"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SetMultimapBuilder linkedHashSetValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SetMultimapBuilder linkedHashSetValues(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "expectedValuesPerKey"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SortedSetMultimapBuilder treeSetValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.treeSetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SortedSetMultimapBuilder treeSetValues(java.util.Comparator arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "comparator"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MultimapBuilder$SetMultimapBuilder enumSetValues(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "valueClass"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
