package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$Keys.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$Keys extends com.google.common.collect.AbstractMultiset {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multimap multimap;

    // ========== МЕТОДЫ ==========

    Multimaps$Keys(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMultiset.<init>
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Multimaps$Keys$1.<init>
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multimap.entries, java.util.Collection.spliterator, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.entries, java.util.Collection.forEach
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int distinctElements() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.size
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.util.Set createEntrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$Keys$KeysEntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimap.containsKey
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimap.entries, java.util.Collection.iterator, com.google.common.collect.Maps.keyIterator
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multimap.asMap, com.google.common.collect.Maps.safeGet, java.util.Collection.size
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "occurrences"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Multimaps$Keys.count, com.google.common.collect.Multimap.asMap, com.google.common.collect.Maps.safeGet, java.util.Collection.size и другие...
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.clear
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.keySet
        // Доступ к полям: com.google.common.collect.Multimaps$Keys.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$forEach$0(java.util.function.Consumer arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
