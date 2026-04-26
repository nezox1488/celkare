package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$EntrySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Maps$EntrySet extends com.google.common.collect.Sets$ImprovedAbstractSet {

    // ========== МЕТОДЫ ==========

    Maps$EntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$ImprovedAbstractSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.Map map();

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$EntrySet.map, java.util.Map.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$EntrySet.map, java.util.Map.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.common.collect.Maps$EntrySet.map, com.google.common.collect.Maps.safeGet, java.util.Map$Entry.getValue, com.google.common.base.Objects.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$EntrySet.map, java.util.Map.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Maps$EntrySet.contains, com.google.common.collect.Maps$EntrySet.map, java.util.Map.keySet, java.util.Map$Entry.getKey, java.util.Set.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Sets$ImprovedAbstractSet.removeAll, java.util.Collection.iterator, com.google.common.collect.Sets.removeAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Sets$ImprovedAbstractSet.retainAll, java.util.Collection.size, com.google.common.collect.Sets.newHashSetWithExpectedSize, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
