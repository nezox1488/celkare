package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/MutableTypeToInstanceMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MutableTypeToInstanceMap extends com.google.common.collect.ForwardingMap implements com.google.common.reflect.TypeToInstanceMap {

    // ========== ПОЛЯ ==========
    private final java.util.Map backingMap;

    // ========== МЕТОДЫ ==========

    public MutableTypeToInstanceMap() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>, com.google.common.collect.Maps.newHashMap
        // Доступ к полям: com.google.common.reflect.MutableTypeToInstanceMap.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getInstance(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.MutableTypeToInstanceMap.trustedGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putInstance(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.MutableTypeToInstanceMap.trustedPut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getInstance(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken.rejectTypeVariables, com.google.common.reflect.MutableTypeToInstanceMap.trustedGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putInstance(com.google.common.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken.rejectTypeVariables, com.google.common.reflect.MutableTypeToInstanceMap.trustedPut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(com.google.common.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "Please use putInstance() inste..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Please use putInstance() inste..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.entrySet, com.google.common.reflect.MutableTypeToInstanceMap$UnmodifiableEntry.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.MutableTypeToInstanceMap.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object trustedPut(com.google.common.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.google.common.reflect.MutableTypeToInstanceMap.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object trustedGet(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.reflect.MutableTypeToInstanceMap.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.MutableTypeToInstanceMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.MutableTypeToInstanceMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
