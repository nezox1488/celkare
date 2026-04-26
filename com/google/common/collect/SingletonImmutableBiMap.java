package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/SingletonImmutableBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SingletonImmutableBiMap extends com.google.common.collect.ImmutableBiMap {

    // ========== ПОЛЯ ==========
    final transient java.lang.Object singleKey;
    final transient java.lang.Object singleValue;
    transient com.google.common.collect.ImmutableBiMap inverse;

    // ========== МЕТОДЫ ==========

    SingletonImmutableBiMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableBiMap.<init>, com.google.common.collect.CollectPreconditions.checkEntryNotNull
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey, com.google.common.collect.SingletonImmutableBiMap.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private SingletonImmutableBiMap(java.lang.Object arg0, java.lang.Object arg1, com.google.common.collect.ImmutableBiMap arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableBiMap.<init>
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey, com.google.common.collect.SingletonImmutableBiMap.singleValue, com.google.common.collect.SingletonImmutableBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey, com.google.common.collect.SingletonImmutableBiMap.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey, com.google.common.collect.SingletonImmutableBiMap.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.ImmutableSet createEntrySet() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps.immutableEntry, com.google.common.collect.ImmutableSet.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey, com.google.common.collect.SingletonImmutableBiMap.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSet createKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSet.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.singleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableBiMap inverse() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.SingletonImmutableBiMap.<init>
        // Доступ к полям: com.google.common.collect.SingletonImmutableBiMap.inverse, com.google.common.collect.SingletonImmutableBiMap.singleValue, com.google.common.collect.SingletonImmutableBiMap.singleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
