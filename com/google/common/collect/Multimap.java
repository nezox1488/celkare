package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Multimap {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean containsKey(java.lang.Object arg0);

    public abstract boolean containsValue(java.lang.Object arg0);

    public abstract boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean put(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean remove(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract boolean putAll(com.google.common.collect.Multimap arg0);

    public abstract java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract java.util.Collection removeAll(java.lang.Object arg0);

    public abstract void clear();

    public abstract java.util.Collection get(java.lang.Object arg0);

    public abstract java.util.Set keySet();

    public abstract com.google.common.collect.Multiset keys();

    public abstract java.util.Collection values();

    public abstract java.util.Collection entries();

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.entries, java.util.Collection.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.Map asMap();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    private static void lambda$forEach$0(java.util.function.BiConsumer arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
