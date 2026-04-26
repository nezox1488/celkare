package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMapKeySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableMapKeySet extends com.google.common.collect.ImmutableSet$Indexed {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableMap map;

    // ========== МЕТОДЫ ==========

    ImmutableMapKeySet(com.google.common.collect.ImmutableMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed.<init>
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.size
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.keyIterator
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySpliterator
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableMap.containsKey
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object get(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableMap.entrySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get, java.util.Map$Entry.getKey
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap.forEach
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMapKeySet$KeySetSerializedForm.<init>
        // Доступ к полям: com.google.common.collect.ImmutableMapKeySet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableMapKeySet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$forEach$0(java.util.function.Consumer arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
