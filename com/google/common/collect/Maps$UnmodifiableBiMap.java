package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$UnmodifiableBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$UnmodifiableBiMap extends com.google.common.collect.ForwardingMap implements com.google.common.collect.BiMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Map unmodifiableMap;
    final com.google.common.collect.BiMap delegate;
    com.google.common.collect.BiMap inverse;
    transient java.util.Set values;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Maps$UnmodifiableBiMap(com.google.common.collect.BiMap arg0, com.google.common.collect.BiMap arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>, java.util.Collections.unmodifiableMap
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableBiMap.unmodifiableMap, com.google.common.collect.Maps$UnmodifiableBiMap.delegate, com.google.common.collect.Maps$UnmodifiableBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableBiMap.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object forcePut(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.BiMap.inverse, com.google.common.collect.Maps$UnmodifiableBiMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableBiMap.inverse, com.google.common.collect.Maps$UnmodifiableBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set values() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.BiMap.values, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableBiMap.values, com.google.common.collect.Maps$UnmodifiableBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableBiMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
