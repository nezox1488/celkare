package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMaker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MapMaker {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    static final int UNSET_INT = -1;
    boolean useCustomMap;
    int initialCapacity;
    int concurrencyLevel;
    com.google.common.collect.MapMakerInternalMap$Strength keyStrength;
    com.google.common.collect.MapMakerInternalMap$Strength valueStrength;
    com.google.common.base.Equivalence keyEquivalence;

    // ========== МЕТОДЫ ==========

    public MapMaker() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.MapMaker.initialCapacity, com.google.common.collect.MapMaker.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMaker keyEquivalence(com.google.common.base.Equivalence arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "key equivalence was already se..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.MapMaker.keyEquivalence, com.google.common.collect.MapMaker.useCustomMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Equivalence getKeyEquivalence() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.MapMaker.getKeyStrength, com.google.common.collect.MapMakerInternalMap$Strength.defaultEquivalence, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.MapMaker.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MapMaker initialCapacity(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "initial capacity was already s..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.MapMaker.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getInitialCapacity() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.collect.MapMaker.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.MapMaker concurrencyLevel(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "concurrency level was already ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.MapMaker.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getConcurrencyLevel() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.collect.MapMaker.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.MapMaker weakKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MapMaker.setKeyStrength
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Strength.WEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMaker setKeyStrength(com.google.common.collect.MapMakerInternalMap$Strength arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Key strength was already set t..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.MapMaker.keyStrength, com.google.common.collect.MapMakerInternalMap$Strength.STRONG, com.google.common.collect.MapMaker.useCustomMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Strength getKeyStrength() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.MapMaker.keyStrength, com.google.common.collect.MapMakerInternalMap$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.MapMaker weakValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MapMaker.setValueStrength
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Strength.WEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMaker setValueStrength(com.google.common.collect.MapMakerInternalMap$Strength arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Value strength was already set..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.MapMaker.valueStrength, com.google.common.collect.MapMakerInternalMap$Strength.STRONG, com.google.common.collect.MapMaker.useCustomMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Strength getValueStrength() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.collect.MapMaker.valueStrength, com.google.common.collect.MapMakerInternalMap$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ConcurrentMap makeMap() {
        // Байткод инструкций: 16
        // Числовые константы: 0.75
        // Вызовы методов: com.google.common.collect.MapMaker.getInitialCapacity, com.google.common.collect.MapMaker.getConcurrencyLevel, java.util.concurrent.ConcurrentHashMap.<init>, com.google.common.collect.MapMakerInternalMap.create
        // Доступ к полям: com.google.common.collect.MapMaker.useCustomMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap makeCustomMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "initialCapacity", "concurrencyLevel", "keyStrength" и еще 2
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.collect.MapMakerInternalMap$Strength.toString, com.google.common.base.Ascii.toLowerCase, com.google.common.base.MoreObjects$ToStringHelper.addValue и другие...
        // Доступ к полям: com.google.common.collect.MapMaker.initialCapacity, com.google.common.collect.MapMaker.concurrencyLevel, com.google.common.collect.MapMaker.keyStrength, com.google.common.collect.MapMaker.valueStrength, com.google.common.collect.MapMaker.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
