package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMap$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmutableMap$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] keys;
    private final java.lang.Object[] values;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ImmutableMap$SerializedForm(com.google.common.collect.ImmutableMap arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.ImmutableMap.size, com.google.common.collect.ImmutableMap.entrySet, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.ImmutableMap$SerializedForm.keys, com.google.common.collect.ImmutableMap$SerializedForm.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableMap$Builder.<init>, com.google.common.collect.ImmutableMap$SerializedForm.createMap
        // Доступ к полям: com.google.common.collect.ImmutableMap$SerializedForm.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object createMap(com.google.common.collect.ImmutableMap$Builder arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableMap$Builder.put, com.google.common.collect.ImmutableMap$Builder.build
        // Доступ к полям: com.google.common.collect.ImmutableMap$SerializedForm.keys, com.google.common.collect.ImmutableMap$SerializedForm.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
