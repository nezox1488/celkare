package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$ViewCachingAbstractMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Maps$ViewCachingAbstractMap extends java.util.AbstractMap {

    // ========== ПОЛЯ ==========
    private transient java.util.Set entrySet;
    private transient java.util.Set keySet;
    private transient java.util.Collection values;

    // ========== МЕТОДЫ ==========

    Maps$ViewCachingAbstractMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.Set createEntrySet();

    public java.util.Set entrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.createEntrySet
        // Доступ к полям: com.google.common.collect.Maps$ViewCachingAbstractMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.createKeySet
        // Доступ к полям: com.google.common.collect.Maps$ViewCachingAbstractMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$KeySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.createValues
        // Доступ к полям: com.google.common.collect.Maps$ViewCachingAbstractMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
