package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeToken$TypeCollector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class TypeToken$TypeCollector {

    // ========== ПОЛЯ ==========
    static final com.google.common.reflect.TypeToken$TypeCollector FOR_GENERIC_TYPE;
    static final com.google.common.reflect.TypeToken$TypeCollector FOR_RAW_TYPE;

    // ========== МЕТОДЫ ==========

    private TypeToken$TypeCollector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.google.common.reflect.TypeToken$TypeCollector classesOnly() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeToken$TypeCollector$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.google.common.collect.ImmutableList collectTypes(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.reflect.TypeToken$TypeCollector.collectTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableList collectTypes(java.lang.Iterable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Maps.newHashMap, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.reflect.TypeToken$TypeCollector.collectTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int collectTypes(java.lang.Object arg0, java.util.Map arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Map.get, java.lang.Integer.intValue, com.google.common.reflect.TypeToken$TypeCollector.getRawType, java.lang.Class.isInterface, com.google.common.reflect.TypeToken$TypeCollector.getInterfaces и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.google.common.collect.ImmutableList sortKeysByValue(java.util.Map arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.reflect.TypeToken$TypeCollector$4.<init>, java.util.Map.keySet, com.google.common.collect.Ordering.immutableSortedCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Class getRawType(java.lang.Object arg0);

    abstract java.lang.Iterable getInterfaces(java.lang.Object arg0);

    abstract java.lang.Object getSuperclass(java.lang.Object arg0);

    TypeToken$TypeCollector(com.google.common.reflect.TypeToken$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.TypeToken$TypeCollector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
