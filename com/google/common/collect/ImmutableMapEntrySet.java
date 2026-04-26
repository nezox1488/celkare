package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMapEntrySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmutableMapEntrySet extends com.google.common.collect.ImmutableSet {

    // ========== МЕТОДЫ ==========

    ImmutableMapEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.ImmutableMap map();

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, com.google.common.collect.ImmutableMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, java.util.Map$Entry.getKey, com.google.common.collect.ImmutableMap.get, java.util.Map$Entry.getValue, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isPartialView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, com.google.common.collect.ImmutableMap.isPartialView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, com.google.common.collect.ImmutableMap.isHashCodeFast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, com.google.common.collect.ImmutableMap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet.map, com.google.common.collect.ImmutableMapEntrySet$EntrySetSerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
