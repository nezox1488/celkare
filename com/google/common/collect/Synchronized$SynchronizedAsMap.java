package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Synchronized$SynchronizedAsMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Synchronized$SynchronizedAsMap extends com.google.common.collect.Synchronized$SynchronizedMap {

    // ========== ПОЛЯ ==========
    transient java.util.Set asMapEntrySet;
    transient java.util.Collection asMapValues;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Synchronized$SynchronizedAsMap(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMap.get, com.google.common.collect.Synchronized.access$400
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedAsMap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedAsMap.delegate, java.util.Map.entrySet, com.google.common.collect.Synchronized$SynchronizedAsMapEntries.<init>
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedAsMap.mutex, com.google.common.collect.Synchronized$SynchronizedAsMap.asMapEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedAsMap.delegate, java.util.Map.values, com.google.common.collect.Synchronized$SynchronizedAsMapValues.<init>
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedAsMap.mutex, com.google.common.collect.Synchronized$SynchronizedAsMap.asMapValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedAsMap.values, java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedAsMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
